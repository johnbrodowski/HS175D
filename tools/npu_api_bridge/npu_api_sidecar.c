/*
 * npu_api_sidecar.c — Lightweight RAM-only HTTP sidecar for HS175D (RV1109).
 *
 * Watches /tmp/npu/yolov5/live_out.txt (mtime poll) produced by rknn_yolov5_loop
 * (or standalone test frames), optionally re-encodes the JPEG on-device at a
 * lower quality (keeping original width x height) using stb_image/stb_image_write,
 * and POSTs plain HTTP JSON to the local PC relay.
 *
 * Also reads "next_quality":<5..100> from the relay's JSON reply so you can
 * tune JPEG quality live from the browser dashboard without restarting.
 *
 * Safety invariants:
 *   - Lives strictly in /tmp/npu/ (RAM tmpfs); never touches flash or Wi-Fi.
 *   - Never touches /dev/ttyS1 or flight UDP.
 *   - Hard 3s connect / 8s IO timeouts; capped buffers; atomic reply overwrite.
 *   - Runs at nice -n 19 and oom_score_adj = +1000.
 */

#define _POSIX_C_SOURCE 200809L

#include <arpa/inet.h>
#include <errno.h>
#include <fcntl.h>
#include <netinet/in.h>
#include <signal.h>
#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/select.h>
#include <sys/socket.h>
#include <sys/stat.h>
#include <sys/time.h>
#include <time.h>
#include <unistd.h>

#define STB_IMAGE_IMPLEMENTATION
#define STBI_ONLY_JPEG
#define STBI_NO_STDIO
#include "../../npu_poc/3rdparty/stb_image.h"

#define STB_IMAGE_RESIZE_IMPLEMENTATION
#include "../../npu_poc/3rdparty/stb_image_resize.h"

#define STB_IMAGE_WRITE_IMPLEMENTATION
#define STBI_WRITE_NO_STDIO
#include "../../npu_poc/3rdparty/stb_image_write.h"

#define POLL_INTERVAL_US   250000
#define CONNECT_TIMEOUT_S  3
#define IO_TIMEOUT_S       8
#define MAX_TXT_BYTES      16384
#define MAX_ORIG_IMG_BYTES 512000
#define MAX_SENT_IMG_BYTES 220000
#define MAX_RESP_BYTES     8192
#define MAX_DETECTIONS     32

typedef struct {
    char label[48];
    int x1, y1, x2, y2;
    float conf;
} Detection;

typedef struct {
    unsigned char *buf;
    size_t len;
    size_t cap;
    bool overflow;
} MemBuf;

static volatile sig_atomic_t g_stop = 0;

static void on_signal(int sig) {
    (void)sig;
    g_stop = 1;
}

static void jpg_mem_write(void *ctx, void *data, int size) {
    MemBuf *m = (MemBuf *)ctx;
    if (size <= 0 || m->overflow) return;
    if (m->len + (size_t)size > m->cap) {
        m->overflow = true;
        return;
    }
    memcpy(m->buf + m->len, data, (size_t)size);
    m->len += (size_t)size;
}

static size_t base64_encode(const unsigned char *in, size_t len, char *out) {
    static const char tbl[] =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    size_t i = 0, j = 0;
    while (i + 2 < len) {
        unsigned int v = ((unsigned int)in[i] << 16) |
                         ((unsigned int)in[i + 1] << 8) |
                         ((unsigned int)in[i + 2]);
        out[j++] = tbl[(v >> 18) & 0x3F];
        out[j++] = tbl[(v >> 12) & 0x3F];
        out[j++] = tbl[(v >> 6) & 0x3F];
        out[j++] = tbl[v & 0x3F];
        i += 3;
    }
    if (i < len) {
        unsigned int v = (unsigned int)in[i] << 16;
        if (i + 1 < len) v |= (unsigned int)in[i + 1] << 8;
        out[j++] = tbl[(v >> 18) & 0x3F];
        out[j++] = tbl[(v >> 12) & 0x3F];
        out[j++] = (i + 1 < len) ? tbl[(v >> 6) & 0x3F] : '=';
        out[j++] = '=';
    }
    out[j] = '\0';
    return j;
}

static void sanitize_label(const char *src, char *dst, size_t dst_sz) {
    size_t j = 0;
    for (size_t i = 0; src[i] && j + 1 < dst_sz; i++) {
        unsigned char c = (unsigned char)src[i];
        if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') ||
            (c >= '0' && c <= '9') || c == '_' || c == '-' || c == ' ') {
            dst[j++] = (char)c;
        }
    }
    dst[j] = '\0';
}

static int parse_detections(const char *txt_path, float min_conf,
                            Detection *out, int max_out) {
    FILE *f = fopen(txt_path, "rb");
    if (!f) return -1;

    char buf[MAX_TXT_BYTES + 1];
    size_t n = fread(buf, 1, MAX_TXT_BYTES, f);
    fclose(f);
    buf[n] = '\0';

    int count = 0;
    char *saveptr = NULL;
    for (char *line = strtok_r(buf, "\r\n", &saveptr);
         line && count < max_out;
         line = strtok_r(NULL, "\r\n", &saveptr)) {
        char raw_label[64];
        int x1, y1, x2, y2;
        float conf;
        if (sscanf(line, "%63s %d %d %d %d %f",
                   raw_label, &x1, &y1, &x2, &y2, &conf) == 6) {
            if (conf >= min_conf) {
                sanitize_label(raw_label, out[count].label, sizeof(out[count].label));
                out[count].x1 = x1;
                out[count].y1 = y1;
                out[count].x2 = x2;
                out[count].y2 = y2;
                out[count].conf = conf;
                count++;
            }
        }
    }
    return count;
}

static int connect_with_timeout(const char *ip, int port, int timeout_sec) {
    int fd = socket(AF_INET, SOCK_STREAM, 0);
    if (fd < 0) return -1;

    int flags = fcntl(fd, F_GETFL, 0);
    if (flags < 0 || fcntl(fd, F_SETFL, flags | O_NONBLOCK) < 0) {
        close(fd);
        return -1;
    }

    struct sockaddr_in addr;
    memset(&addr, 0, sizeof(addr));
    addr.sin_family = AF_INET;
    addr.sin_port = htons((uint16_t)port);
    if (inet_pton(AF_INET, ip, &addr.sin_addr) != 1) {
        close(fd);
        return -1;
    }

    int rc = connect(fd, (struct sockaddr *)&addr, sizeof(addr));
    if (rc < 0 && errno != EINPROGRESS) {
        close(fd);
        return -1;
    }

    if (rc != 0) {
        fd_set wfds;
        FD_ZERO(&wfds);
        FD_SET(fd, &wfds);
        struct timeval tv;
        tv.tv_sec = timeout_sec;
        tv.tv_usec = 0;
        rc = select(fd + 1, NULL, &wfds, NULL, &tv);
        if (rc <= 0) {
            close(fd);
            return -1;
        }
        int so_err = 0;
        socklen_t len = sizeof(so_err);
        if (getsockopt(fd, SOL_SOCKET, SO_ERROR, &so_err, &len) < 0 || so_err != 0) {
            close(fd);
            return -1;
        }
    }

    fcntl(fd, F_SETFL, flags);
    struct timeval tv;
    tv.tv_sec = IO_TIMEOUT_S;
    tv.tv_usec = 0;
    setsockopt(fd, SOL_SOCKET, SO_RCVTIMEO, &tv, sizeof(tv));
    setsockopt(fd, SOL_SOCKET, SO_SNDTIMEO, &tv, sizeof(tv));
    return fd;
}

static bool send_all(int fd, const char *data, size_t len) {
    size_t sent = 0;
    while (sent < len) {
        ssize_t n = send(fd, data + sent, len - sent, 0);
        if (n <= 0) return false;
        sent += (size_t)n;
    }
    return true;
}

static void write_atomic(const char *path, const char *data, size_t len) {
    char tmp_path[256];
    snprintf(tmp_path, sizeof(tmp_path), "%s.tmp", path);
    FILE *f = fopen(tmp_path, "wb");
    if (!f) return;
    fwrite(data, 1, len, f);
    fclose(f);
    rename(tmp_path, path);
}

static int parse_int_key(const char *json, const char *key, int current_v, int min_v, int max_v) {
    char pat[64];
    snprintf(pat, sizeof(pat), "\"%s\"", key);
    const char *p = strstr(json, pat);
    if (!p) return current_v;
    p = strchr(p, ':');
    if (!p) return current_v;
    int v = atoi(p + 1);
    if (v >= min_v && v <= max_v) return v;
    return current_v;
}

static int post_detections(const char *relay_ip, int relay_port,
                           const Detection *dets, int det_count,
                           const char *img_path, const char *reply_path,
                           int *jpeg_quality, int *scale_pct,
                           char *body_buf, size_t body_cap) {
    unsigned char *send_img = NULL;
    size_t send_img_len = 0;
    size_t orig_img_len = 0;
    int img_w = 0, img_h = 0;
    int out_w = 0, out_h = 0;
    int q = *jpeg_quality;
    int sp = *scale_pct;

    if (img_path && strcmp(img_path, "none") != 0) {
        struct stat st;
        if (stat(img_path, &st) == 0 && st.st_size > 0 && st.st_size <= MAX_ORIG_IMG_BYTES) {
            unsigned char *raw = (unsigned char *)malloc((size_t)st.st_size);
            if (raw) {
                FILE *f = fopen(img_path, "rb");
                if (f) {
                    orig_img_len = fread(raw, 1, (size_t)st.st_size, f);
                    fclose(f);
                }
                if (orig_img_len > 0) {
                    if (q < 100 || sp < 100) {
                        int comp = 0;
                        unsigned char *rgb = stbi_load_from_memory(raw, (int)orig_img_len, &img_w, &img_h, &comp, 3);
                        if (rgb) {
                            unsigned char *enc_src = rgb;
                            unsigned char *resized = NULL;
                            out_w = img_w;
                            out_h = img_h;
                            if (sp < 100 && img_w > 64 && img_h > 64) {
                                out_w = (img_w * sp) / 100;
                                out_h = (img_h * sp) / 100;
                                if (out_w < 64) out_w = 64;
                                if (out_h < 64) out_h = 64;
                                resized = (unsigned char *)malloc((size_t)out_w * (size_t)out_h * 3);
                                if (resized && stbir_resize_uint8(rgb, img_w, img_h, 0,
                                                                  resized, out_w, out_h, 0, 3)) {
                                    enc_src = resized;
                                } else {
                                    free(resized);
                                    resized = NULL;
                                    out_w = img_w;
                                    out_h = img_h;
                                }
                            }
                            unsigned char *comp_buf = (unsigned char *)malloc(MAX_SENT_IMG_BYTES);
                            if (comp_buf) {
                                MemBuf mb = { comp_buf, 0, MAX_SENT_IMG_BYTES, false };
                                int enc_q = (q >= 5 && q <= 95) ? q : 85;
                                if (stbi_write_jpg_to_func(jpg_mem_write, &mb, out_w, out_h, 3, enc_src, enc_q) &&
                                    !mb.overflow && mb.len > 0) {
                                    send_img = comp_buf;
                                    send_img_len = mb.len;
                                } else {
                                    free(comp_buf);
                                }
                            }
                            free(resized);
                            stbi_image_free(rgb);
                        }
                    }
                    if (!send_img && orig_img_len <= MAX_SENT_IMG_BYTES) {
                        send_img = raw;
                        send_img_len = orig_img_len;
                        raw = NULL;
                    }
                }
                free(raw);
            }
        }
    }

    size_t pos = 0;
    int w = snprintf(body_buf + pos, body_cap - pos,
                     "{\"source\":\"hs175d_rv1109\",\"ts\":%ld,"
                     "\"jpeg_quality\":%d,\"scale_pct\":%d,\"orig_bytes\":%zu,\"sent_bytes\":%zu,"
                     "\"img_w\":%d,\"img_h\":%d,\"detections\":[",
                     (long)time(NULL), q, sp, orig_img_len, send_img_len,
                     out_w ? out_w : img_w, out_h ? out_h : img_h);
    if (w < 0 || (size_t)w >= body_cap - pos) { free(send_img); return -1; }
    pos += (size_t)w;

    for (int i = 0; i < det_count; i++) {
        w = snprintf(body_buf + pos, body_cap - pos,
                     "%s{\"label\":\"%s\",\"box\":[%d,%d,%d,%d],\"conf\":%.3f}",
                     (i > 0 ? "," : ""),
                     dets[i].label, dets[i].x1, dets[i].y1,
                     dets[i].x2, dets[i].y2, dets[i].conf);
        if (w < 0 || (size_t)w >= body_cap - pos) { free(send_img); return -1; }
        pos += (size_t)w;
    }

    w = snprintf(body_buf + pos, body_cap - pos, "]");
    if (w < 0 || (size_t)w >= body_cap - pos) { free(send_img); return -1; }
    pos += (size_t)w;

    if (send_img && send_img_len > 0) {
        size_t b64_need = ((send_img_len + 2) / 3) * 4 + 32;
        if (pos + b64_need < body_cap) {
            w = snprintf(body_buf + pos, body_cap - pos, ",\"image_jpeg_b64\":\"");
            pos += (size_t)w;
            pos += base64_encode(send_img, send_img_len, body_buf + pos);
            w = snprintf(body_buf + pos, body_cap - pos, "\"");
            pos += (size_t)w;
        }
    }
    free(send_img);

    w = snprintf(body_buf + pos, body_cap - pos, "}");
    if (w < 0 || (size_t)w >= body_cap - pos) return -1;
    pos += (size_t)w;

    int fd = connect_with_timeout(relay_ip, relay_port, CONNECT_TIMEOUT_S);
    if (fd < 0) return -2;

    char hdr[512];
    int hlen = snprintf(hdr, sizeof(hdr),
                        "POST /detect HTTP/1.1\r\n"
                        "Host: %s:%d\r\n"
                        "Content-Type: application/json\r\n"
                        "Content-Length: %zu\r\n"
                        "Connection: close\r\n\r\n",
                        relay_ip, relay_port, pos);

    bool ok = send_all(fd, hdr, (size_t)hlen) && send_all(fd, body_buf, pos);
    if (!ok) {
        close(fd);
        return -3;
    }

    char resp[MAX_RESP_BYTES + 1];
    size_t rtot = 0;
    while (rtot < MAX_RESP_BYTES) {
        ssize_t n = recv(fd, resp + rtot, MAX_RESP_BYTES - rtot, 0);
        if (n <= 0) break;
        rtot += (size_t)n;
    }
    close(fd);
    resp[rtot] = '\0';

    if (rtot == 0) return -4;

    const char *body = strstr(resp, "\r\n\r\n");
    if (body) {
        body += 4;
        *jpeg_quality = parse_int_key(body, "next_quality", *jpeg_quality, 5, 100);
        *scale_pct    = parse_int_key(body, "next_scale",   *scale_pct, 20, 100);
        write_atomic(reply_path, body, strlen(body));
    } else {
        write_atomic(reply_path, resp, rtot);
    }
    return 0;
}

int main(int argc, char **argv) {
    if (argc < 3) {
        fprintf(stderr,
                "usage: %s <relay_ip> <relay_port> [watch_path] [img.jpg|none] "
                "[reply.txt] [cooldown_sec] [min_conf] [jpeg_quality]\n",
                argv[0]);
        return 1;
    }

    const char *relay_ip   = argv[1];
    int relay_port         = atoi(argv[2]);
    const char *watch_path = (argc > 3) ? argv[3] : "/tmp/npu/yolov5/live_out.txt";
    const char *img_path   = (argc > 4) ? argv[4] : "/tmp/npu/yolov5/live_in.jpg";
    const char *reply_path = (argc > 5) ? argv[5] : "/tmp/npu/api_last_reply.txt";
    int cooldown_sec       = (argc > 6) ? atoi(argv[6]) : 3;
    float min_conf         = (argc > 7) ? (float)atof(argv[7]) : -1.0f;
    int jpeg_quality       = (argc > 8) ? atoi(argv[8]) : 45;
    int scale_pct          = (argc > 9) ? atoi(argv[9]) : 50;

    if (relay_port <= 0 || relay_port > 65535) {
        fprintf(stderr, "invalid port: %d\n", relay_port);
        return 1;
    }
    if (cooldown_sec < 1) cooldown_sec = 1;
    if (jpeg_quality < 5 || jpeg_quality > 100) jpeg_quality = 45;
    if (scale_pct < 20 || scale_pct > 100) scale_pct = 50;

    signal(SIGPIPE, SIG_IGN);
    signal(SIGTERM, on_signal);
    signal(SIGINT, on_signal);

    const size_t body_cap = 327680;
    char *body_buf = (char *)malloc(body_cap);
    if (!body_buf) {
        fprintf(stderr, "oom allocating body buffer\n");
        return 2;
    }

    printf("READY relay=%s:%d watch=%s img=%s cooldown=%ds min_conf=%.2f quality=%d\n",
           relay_ip, relay_port, watch_path, img_path, cooldown_sec, min_conf, jpeg_quality);
    fflush(stdout);

    time_t last_mtime = 0;
    time_t last_sent = 0;
    bool always_send = (min_conf < 0.0f);

    while (!g_stop) {
        struct stat st;
        if (stat(watch_path, &st) == 0 && st.st_mtime != last_mtime) {
            last_mtime = st.st_mtime;
            time_t now = time(NULL);
            if (now - last_sent >= cooldown_sec) {
                Detection dets[MAX_DETECTIONS];
                int n = 0;
                if (strcmp(watch_path, img_path) != 0) {
                    n = parse_detections(watch_path, always_send ? 0.0f : min_conf,
                                         dets, MAX_DETECTIONS);
                    if (n < 0) n = 0;
                }
                if (n > 0 || always_send) {
                    int rc = post_detections(relay_ip, relay_port, dets, n,
                                             img_path, reply_path, &jpeg_quality, &scale_pct,
                                             body_buf, body_cap);
                    last_sent = time(NULL);
                    printf("ts=%ld dets=%d q=%d scale=%d%% post_rc=%d\n",
                           (long)last_sent, n, jpeg_quality, scale_pct, rc);
                    fflush(stdout);
                }
            }
        }
        struct timespec ts = { 0, POLL_INTERVAL_US * 1000L };
        nanosleep(&ts, NULL);
    }

    free(body_buf);
    printf("STOPPED\n");
    return 0;
}
