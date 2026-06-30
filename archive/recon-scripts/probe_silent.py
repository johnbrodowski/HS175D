#!/usr/bin/env python3
"""Probe the silent open ports (5038, 5555) on the HS175D for a shell/banner.
Read-only text nudges only. Props are off; nothing here actuates the aircraft."""
import socket, time, re

IP = "192.168.100.1"
NUDGES = [None, b"\r\n", b"\n", b"help\r\n", b"?\r\n", b"\xff\xfd\x01"]  # last = telnet IAC DO ECHO


def clean(b):
    return re.sub(r"[^\x09\x0A\x0D\x20-\x7E]", ".", b.decode("ascii", "ignore"))


def probe(port):
    print("\n===== port %d =====" % port)
    for nudge in NUDGES:
        try:
            s = socket.create_connection((IP, port), timeout=2)
            s.settimeout(2.0)
            label = "wait-only" if nudge is None else repr(nudge)
            if nudge is None:
                time.sleep(3.0)            # delayed banner?
            else:
                time.sleep(0.3)
                s.sendall(nudge)
                time.sleep(0.8)
            data = b""
            try:
                data = s.recv(4096)
            except Exception:
                pass
            s.close()
            print("  [%-14s] -> %s" % (label, (clean(data) if data else "(silent)")))
        except Exception as e:
            print("  [%s] err %s" % (label, e))
            break


for p in (5038, 5555):
    probe(p)
