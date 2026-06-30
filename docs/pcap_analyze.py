#!/usr/bin/env python3
"""Minimal pcap/pcapng parser to fingerprint the HS175D WiFi protocol."""
import struct, sys, collections

PATH = sys.argv[1] if len(sys.argv) > 1 else "PCAPdroid_23_Jun_17_45_25.pcap"

def parse_pcap(data):
    """Yield (ts, linktype, frame_bytes) for classic pcap or pcapng."""
    magic = data[:4]
    if magic in (b'\xd4\xc3\xb2\xa1', b'\xa1\xb2\xc3\xd4'):
        le = magic == b'\xd4\xc3\xb2\xa1'
        end = '<' if le else '>'
        linktype = struct.unpack(end+'I', data[20:24])[0]
        off = 24
        while off + 16 <= len(data):
            ts_s, ts_u, caplen, origlen = struct.unpack(end+'IIII', data[off:off+16])
            off += 16
            yield (ts_s, linktype, data[off:off+caplen])
            off += caplen
    elif magic == b'\x0a\x0d\x0d\x0a':  # pcapng
        off = 0
        linktype = 1
        while off + 12 <= len(data):
            btype, blen = struct.unpack('<II', data[off:off+8])
            block = data[off:off+blen]
            if btype == 0x00000001:  # Interface Description
                linktype = struct.unpack('<H', block[8:10])[0]
            elif btype == 0x00000006:  # Enhanced Packet Block
                caplen = struct.unpack('<I', block[20:24])[0]
                yield (0, linktype, block[28:28+caplen])
            elif btype == 0x00000003:  # Simple Packet Block
                origlen = struct.unpack('<I', block[8:12])[0]
                yield (0, linktype, block[12:12+origlen])
            off += blen
    else:
        raise SystemExit(f"Unknown magic: {magic.hex()}")

def strip_l2(linktype, frame):
    """Return (ethertype-ish, ip_packet) -> return ip bytes for IPv4."""
    if linktype == 101:  # raw IP
        return frame
    if linktype == 1:    # Ethernet
        if len(frame) < 14: return None
        eth = struct.unpack('>H', frame[12:14])[0]
        if eth == 0x0800:
            return frame[14:]
        return None
    if linktype == 113:  # linux cooked
        if len(frame) < 16: return None
        proto = struct.unpack('>H', frame[14:16])[0]
        if proto == 0x0800:
            return frame[16:]
        return None
    # try assume raw IP
    if frame and frame[0] >> 4 == 4:
        return frame
    return None

with open(PATH, 'rb') as f:
    data = f.read()

ports = collections.Counter()
flows = collections.Counter()
# sample payloads per (proto, dstport) and (proto, srcport)
samples = collections.defaultdict(list)
udp_by_dport = collections.defaultdict(lambda: collections.Counter())
n_pkts = 0
ips = collections.Counter()

for ts, lt, frame in parse_pcap(data):
    ip = strip_l2(lt, frame)
    if not ip or len(ip) < 20: continue
    if ip[0] >> 4 != 4: continue
    ihl = (ip[0] & 0xf) * 4
    proto = ip[9]
    src = ".".join(str(b) for b in ip[12:16])
    dst = ".".join(str(b) for b in ip[16:20])
    l4 = ip[ihl:]
    if proto == 17 and len(l4) >= 8:  # UDP
        sport, dport, ulen = struct.unpack('>HHH', l4[:6])
        payload = l4[8:]
        n_pkts += 1
        ips[src]+=1; ips[dst]+=1
        ports[('UDP', dport)] += 1
        flows[(src, sport, dst, dport, 'UDP')] += 1
        key = ('UDP', 'dst', dport)
        if len(samples[key]) < 6 and payload:
            samples[key].append((len(payload), payload[:24].hex(' ')))
        key2 = ('UDP', 'src', sport)
        if len(samples[key2]) < 6 and payload:
            samples[key2].append((len(payload), payload[:24].hex(' ')))
    elif proto == 6 and len(l4) >= 20:  # TCP
        sport, dport = struct.unpack('>HH', l4[:4])
        doff = (l4[12] >> 4) * 4
        payload = l4[doff:]
        n_pkts += 1
        ips[src]+=1; ips[dst]+=1
        ports[('TCP', dport)] += 1
        flows[(src, sport, dst, dport, 'TCP')] += 1
        if payload:
            key = ('TCP', 'dst', dport)
            if len(samples[key]) < 6:
                samples[key].append((len(payload), payload[:24].hex(' ')))

print(f"Total L4 packets: {n_pkts}\n")
print("=== Top IPs ===")
for ip,c in ips.most_common(8): print(f"  {ip:18s} {c}")
print("\n=== Ports by packet count ===")
for (proto,port),c in ports.most_common(15):
    print(f"  {proto} :{port:<6} {c}")
print("\n=== Sample payloads (len, first 24 bytes) ===")
for key in sorted(samples, key=lambda k:(k[0],k[2])):
    proto,dir_,port = key
    print(f"\n  [{proto} {dir_}port={port}]")
    for ln,hx in samples[key]:
        print(f"    len={ln:<5} {hx}")
