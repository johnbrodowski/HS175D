#!/usr/bin/env python3
"""
Map every open TCP port on the HS175D (192.168.100.1) and grab any banner.
Read-only: connect, optionally nudge with CRLF, read whatever is volunteered.
Used to locate the RT-Thread finsh shell (not on :23 for firmware 1.0.127).
"""
import socket, threading, time, re, queue

IP = "192.168.100.1"
PORTS = list(range(1, 10241))
open_ports = []
lock = threading.Lock()
q = queue.Queue()
for p in PORTS:
    q.put(p)


def worker():
    while True:
        try:
            p = q.get_nowait()
        except queue.Empty:
            return
        s = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
        s.settimeout(0.4)
        try:
            if s.connect_ex((IP, p)) == 0:
                with lock:
                    open_ports.append(p)
        except Exception:
            pass
        finally:
            s.close()
        q.task_done()


threads = [threading.Thread(target=worker) for _ in range(300)]
for t in threads:
    t.start()
for t in threads:
    t.join()

open_ports.sort()
print("OPEN PORTS:", open_ports)


def grab(port, nudge=False):
    try:
        s = socket.create_connection((IP, port), timeout=2)
        s.settimeout(1.2)
        if nudge:
            s.sendall(b"\r\n")
        time.sleep(0.5)
        data = b""
        try:
            data = s.recv(4096)
        except Exception:
            pass
        s.close()
        txt = re.sub(r"[^\x09\x0A\x0D\x20-\x7E]", "", data.decode("ascii", "ignore"))
        return txt.strip()
    except Exception as e:
        return "<err %s>" % e


print("\n---- banners ----")
for p in open_ports:
    b = grab(p)
    if not b:
        b = "(silent; CRLF nudge ->) " + grab(p, nudge=True)
    print("port %5d: %s" % (p, b[:300] if b else "(no banner)"))
