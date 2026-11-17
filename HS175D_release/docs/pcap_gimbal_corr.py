#!/usr/bin/env python3
"""Correlate 88 07 packets with stick-flag-byte changes during the camera session."""
import struct, sys
PATH = sys.argv[1] if len(sys.argv) > 1 else "PCAPdroid_23_Jun_17_45_25.pcap"
DRONE="192.168.100.1"
def parse(data):
    m=data[:4]
    if m in (b'\xd4\xc3\xb2\xa1',b'\xa1\xb2\xc3\xd4'):
        e='<' if m==b'\xd4\xc3\xb2\xa1' else '>'; lt=struct.unpack(e+'I',data[20:24])[0]; o=24
        while o+16<=len(data):
            s,u,c,ol=struct.unpack(e+'IIII',data[o:o+16]); o+=16
            yield(s+u/1e6,lt,data[o:o+c]); o+=c
    elif m==b'\x0a\x0d\x0d\x0a':
        o=0;lt=1
        while o+12<=len(data):
            bt,bl=struct.unpack('<II',data[o:o+8]); b=data[o:o+bl]
            if bt==1: lt=struct.unpack('<H',b[8:10])[0]
            elif bt==6:
                c=struct.unpack('<I',b[20:24])[0]; ts=struct.unpack('<II',b[12:20])
                yield(((ts[1]<<32)|ts[0])/1e6,lt,b[28:28+c])
            o+=bl
def strip(lt,fr):
    if lt==101: return fr
    if lt==1:
        if len(fr)<14 or struct.unpack('>H',fr[12:14])[0]!=0x0800: return None
        return fr[14:]
    if lt==113:
        if len(fr)<16 or struct.unpack('>H',fr[14:16])[0]!=0x0800: return None
        return fr[16:]
    return fr if fr and fr[0]>>4==4 else None
data=open(PATH,'rb').read()
events=[]; t0=None
for ts,lt,fr in parse(data):
    ip=strip(lt,fr)
    if not ip or len(ip)<20 or ip[0]>>4!=4 or ip[9]!=17: continue
    dst=".".join(map(str,ip[16:20]))
    if dst!=DRONE: continue
    ihl=(ip[0]&0xf)*4; pl=ip[ihl:][8:]
    if not pl: continue
    if t0 is None: t0=ts
    rt=ts-t0
    if pl[:2]==b'\x88\x07':
        events.append((rt,'GIMBAL', f"P1={pl[3]:3d} ({pl.hex(' ')})"))
    elif pl[:1]==b'\x48' and len(pl)>=15 and pl[4:6]==b'\x68\x01':
        flag=pl[14]  # stick payload[7] = wrapper(4)+68 01 0d(3)+A0..A3(4)+20 18 00(3)=idx14
        events.append((rt,'STICKFLAG', f"flag=0x{flag:02x}"))

# print a merged timeline but collapse runs of identical stick flags
events.sort()
last_flag=None
print(" t(s)     kind        detail")
for rt,kind,detail in events:
    if kind=='STICKFLAG':
        if detail==last_flag: continue   # only show transitions
        last_flag=detail
        print(f"{rt:7.3f}  {kind:10s} {detail}   <-- flag changed")
    else:
        print(f"{rt:7.3f}  {kind:10s} {detail}")
