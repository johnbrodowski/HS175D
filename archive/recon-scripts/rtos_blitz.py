#!/usr/bin/env python3
"""
RT-Thread finsh recon "blitz" for the Holy Stone HS175D (192.168.100.1:23).

Connecting to the drone's telnet/finsh port triggers a MAC-level ban on the
connecting adapter (documented behaviour, see Documents/GitHub/h120d-protocol).
So we fire all recon commands in one short session, capture everything, and
accept the ban (power-cycle the drone afterwards to clear it).

READ-ONLY ONLY. Every command here is finsh introspection (list_*/ls). Nothing
that can actuate motors or change state. Do not add set_*/fly/pwm/reboot here.
"""
import socket, time, sys, re

IP, PORT = "192.168.100.1", 23
CMDS = ["list_thread()", "list_device()", "list_timer()",
        "list_tcps()", "ls()", "list()"]
OUT = r"C:\Users\johnb\source\repos\HS175D\docs\rtos_dump.txt"


def read_all(sock, wait=0.7):
    """Drain everything the shell sends, then idle-wait briefly for more."""
    time.sleep(wait)
    sock.setblocking(False)
    chunks, end = [], time.time() + 1.5
    while time.time() < end:
        try:
            data = sock.recv(8192)
            if not data:
                break
            chunks.append(data)
            end = time.time() + 0.3          # extend window while data flows
        except BlockingIOError:
            time.sleep(0.1)
        except Exception:
            break
    sock.setblocking(True)
    raw = b"".join(chunks).decode("ascii", "ignore")
    return re.sub(r"[^\x09\x0A\x0D\x20-\x7E]", "", raw)   # strip telnet/IAC noise


def main():
    out = []
    try:
        s = socket.create_connection((IP, PORT), timeout=3)
        s.settimeout(1.5)
        print("=== connected %s:%d - BLITZ START (MAC will be banned) ===" % (IP, PORT))
        out.append("---- BANNER ----\n" + read_all(s, 0.8))
        for c in CMDS:
            s.sendall((c + "\r\n").encode("ascii"))
            resp = read_all(s, 0.7)
            out.append("---- > %s ----\n%s" % (c, resp))
            print("  sent:", c)
        s.close()
        print("=== BLITZ DONE ===")
    except Exception as e:
        out.append("ERROR: %s" % e)
        print("blitz error:", e)

    text = "\n".join(out)
    with open(OUT, "w", encoding="utf-8") as f:
        f.write(text)
    print("\n========== CAPTURE (%s) ==========" % OUT)
    print(text)


if __name__ == "__main__":
    main()
