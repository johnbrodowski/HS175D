#!/usr/bin/env python3
"""Deeper decode: flow directions, JSON command channel, UDP control/telemetry."""
import struct, sys, collections, re

PATH = sys.argv[1] if len(sys.argv) > 1 else "PCAPdroid_23_Jun_17_45_25.pcap"
DRONE = "192.168.100.1"

def parse_pcap(data):
    magic = data[:4]
    if magic in (b'\xd4\xc3\xb2\xa1', b'\xa1\xb2\xc3\xd4'):
        le = magic == b'\xd4\xc3\xb2\xa1'; end='<' if le else '>'
        linktype = struct.unpack(end+'I', data[20:24])[0]; off=24
        while off+16 <= len(data):
            ts_s,ts_u,caplen,origlen = struct.unpack(end+'IIII', data[off:off+16]); off+=16
            yield (ts_s+ts_u/1e6, linktype, data[off:off+caplen]); off+=caplen
    elif magic == b'\x0a\x0d\x0d\x0a':
        off=0; linktype=1
        while off+12 <= len(data):
            btype,blen = struct.unpack('<II', data[off:off+8]); block=data[off:off+blen]
            if btype==1: linktype=struct.unpack('<H',block[8:10])[0]
            elif btype==6:
                caplen=struct.unpack('<I',block[20:24])[0]; yield(0,linktype,block[28:28+caplen])
            elif btype==3:
                ol=struct.unpack('<I',block[8:12])[0]; yield(0,linktype,block[12:12+ol])
            off+=blen

def strip(lt, fr):
    if lt==101: return fr
    if lt==1:
        if len(fr)<14: return None
        if struct.unpack('>H',fr[12:14])[0]==0x0800: return fr[14:]
        return None
    if lt==113:
        if len(fr)<16: return None
        if struct.unpack('>H',fr[14:16])[0]==0x0800: return fr[16:]
        return None
    if fr and fr[0]>>4==4: return fr
    return None

data=open(PATH,'rb').read()

# --- UDP control/telemetry by inner magic ---
udp_inner = collections.defaultdict(lambda: collections.Counter())
udp_sample = {}
drone_udp_ports = collections.Counter()
# --- TCP reassembly for JSON channel ---
tcp_streams = collections.defaultdict(bytearray)

for ts,lt,fr in parse_pcap(data):
    ip = strip(lt,fr)
    if not ip or len(ip)<20 or ip[0]>>4!=4: continue
    ihl=(ip[0]&0xf)*4; proto=ip[9]
    src=".".join(map(str,ip[12:16])); dst=".".join(map(str,ip[16:20]))
    l4=ip[ihl:]
    if proto==17 and len(l4)>=8:
        sport,dport=struct.unpack('>HH',l4[:4]); pl=l4[8:]
        if not pl: continue
        to_drone = dst==DRONE
        if pl[:1]==b'\x48' and len(pl)>=5:  # 48 00 04 LL wrapper
            inner=pl[4:]
            magic=inner[:2].hex()
            tag=('->drone' if to_drone else '->host', '48wrap', magic)
            udp_inner[tag][len(pl)]+=1
            if tag not in udp_sample: udp_sample[tag]=pl.hex(' ')
            if to_drone: drone_udp_ports[dport]+=1
        elif pl[:1]==b'\x58':  # raw 58 telemetry
            tag=('->host','raw58',pl[:2].hex())
            udp_inner[tag][len(pl)]+=1
            if tag not in udp_sample: udp_sample[tag]=pl.hex(' ')
        else:
            tag=('->drone' if to_drone else '->host','other:%d'%(dport if to_drone else sport), pl[:3].hex())
            udp_inner[tag][len(pl)]+=1
            if tag not in udp_sample: udp_sample[tag]=pl.hex(' ')
            if to_drone: drone_udp_ports[dport]+=1
    elif proto==6 and len(l4)>=20:
        sport,dport=struct.unpack('>HH',l4[:4]); doff=(l4[12]>>4)*4; pl=l4[doff:]
        if pl:
            key=(src,sport,dst,dport)
            tcp_streams[key]+=pl

print("=== Drone-side UDP ports receiving from host ===")
for p,c in drone_udp_ports.most_common(): print(f"  drone UDP :{p}  ({c} pkts)")

print("\n=== UDP control/telemetry by magic ===")
for tag in sorted(udp_inner):
    dirn,kind,magic=tag
    lens=", ".join(f"{l}B×{c}" for l,c in udp_inner[tag].most_common())
    print(f"  [{dirn:8s} {kind:7s} 0x{magic}]  {lens}")
    print(f"        {udp_sample[tag]}")

print("\n=== TCP JSON command channel (CMD/PARAM/RESULT messages) ===")
seen=set()
for key,buf in tcp_streams.items():
    src,sport,dst,dport=key
    text=bytes(buf)
    # extract balanced-ish JSON objects starting with {"CMD"
    for m in re.finditer(rb'\{"CMD".*?\}(?=\{"CMD"|\s*$|\r|\n)', text):
        s=m.group(0)
        try: dec=s.decode('utf-8','replace')
        except: continue
        direction = "host->drone" if dst==DRONE else "drone->host"
        line=f"  [{direction}] {dec[:200]}"
        if line not in seen:
            seen.add(line); print(line)
