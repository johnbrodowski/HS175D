#!/usr/bin/env python3
"""Extract the 0x8807 (suspected gimbal) sequence + decode control/telemetry fields."""
import struct, sys, collections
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
                c=struct.unpack('<I',b[20:24])[0]
                ts=struct.unpack('<II',b[12:20]); yield(((ts[1]<<32)|ts[0])/1e6,lt,b[28:28+c])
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
gimbal=[]; ctrl=[]; pings=[]; t0=None
for ts,lt,fr in parse(data):
    ip=strip(lt,fr)
    if not ip or len(ip)<20 or ip[0]>>4!=4: continue
    ihl=(ip[0]&0xf)*4
    if ip[9]!=17: continue
    src=".".join(map(str,ip[12:16])); dst=".".join(map(str,ip[16:20]))
    l4=ip[ihl:]
    if len(l4)<8: continue
    pl=l4[8:]
    if dst!=DRONE or not pl: continue
    if t0 is None: t0=ts
    rt=ts-t0
    if pl[:2]==b'\x88\x07':
        gimbal.append((rt,pl.hex(' ')))
    elif pl[:1]==b'\x48' and len(pl)>=6:
        inner=pl[4:]
        if inner[:2]==b'\x68\x01': ctrl.append((rt,inner.hex(' ')))
        elif inner[:2]==b'\x68\x0a': pings.append((rt,inner.hex(' ')))

print(f"=== 0x8807 packets (suspected gimbal/camera tilt) — {len(gimbal)} total ===")
for rt,hx in gimbal:
    b=bytes.fromhex(hx.replace(' ',''))
    print(f"  t={rt:7.3f}s  {hx}   [b2={b[2]:3d} b3={b[3]:3d} b4={b[4]:3d} b5={b[5]:3d}]")
print(f"\n=== 0x6801 control (sticks) — {len(ctrl)} total, showing non-neutral + first/last ===")
def show(lst,n=4):
    for rt,hx in lst[:n]: print(f"  t={rt:7.3f}s  {hx}")
    if len(lst)>2*n: print("    ...")
    for rt,hx in lst[-n:]: print(f"  t={rt:7.3f}s  {hx}")
# unique control payloads
seen=collections.Counter(hx for _,hx in ctrl)
print("  unique control payloads:")
for hx,c in seen.most_common(): print(f"    ×{c:<4} {hx}")
print(f"\n=== 0x680a ping/GPS-req — {len(pings)} total ===")
seen2=collections.Counter(hx for _,hx in pings)
for hx,c in seen2.most_common(5): print(f"    ×{c:<4} {hx}")
