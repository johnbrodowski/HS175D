#!/usr/bin/env python3
"""Extract the phone's stick-control frames (48-wrap inner 68 01) to the drone and print
ONLY when the 13-byte payload changes — so takeoff/land/discrete commands stand out from
the constant neutral stream. Payload layout (per FlySendInfo): [0]roll [1]pitch
[2]accel/throttle [3]yaw [4]trimRoll [5]trimPitch [6..12]=mode/command region."""
import struct, sys

PATH = sys.argv[1] if len(sys.argv) > 1 else "PCAPdroid_24_Jun_19_19_33.pcap"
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
        return fr[14:] if struct.unpack('>H',fr[12:14])[0]==0x0800 else None
    if lt==113:
        if len(fr)<16: return None
        return fr[16:] if struct.unpack('>H',fr[14:16])[0]==0x0800 else None
    if fr and fr[0]>>4==4: return fr
    return None

data=open(PATH,'rb').read()
prev=None; t0=None; n=0
print(f"# {PATH}\n# idx  t(s)   payload[0..12]                              changed")
for ts,lt,fr in parse_pcap(data):
    ip=strip(lt,fr)
    if not ip or len(ip)<20 or ip[0]>>4!=4: continue
    ihl=(ip[0]&0xf)*4
    if ip[9]!=17: continue
    dst=".".join(map(str,ip[16:20]))
    if dst!=DRONE: continue
    l4=ip[ihl:]
    if len(l4)<8: continue
    pl=l4[8:]
    if pl[:1]!=b'\x48' or len(pl)<5: continue
    inner=pl[4:]
    if inner[:2]!=b'\x68\x01' or len(inner)<16: continue
    payload=inner[3:16]            # 13 payload bytes
    if t0 is None: t0=ts
    n+=1
    if payload!=prev:
        diff=""
        if prev is not None:
            diff=" ".join(f"[{i}]{prev[i]:02x}->{payload[i]:02x}" for i in range(13) if payload[i]!=prev[i])
        print(f"{n:5d} {ts-t0:6.2f}  " + " ".join(f"{b:02x}" for b in payload) + f"   {diff}")
        prev=bytes(payload)
print(f"\n# total stick frames to drone: {n}")
