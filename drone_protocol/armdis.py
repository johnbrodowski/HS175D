#!/usr/bin/env python3
"""Reusable static-analysis helper for img_trans_app.bin (stripped ARM32 ET_EXEC).
Usage:
  python dis.py func 0x19c08 [n]      # disassemble function containing addr
  python dis.py callers 0x19c08       # find bl/blx callers of addr, show each caller fn
  python dis.py xref SUBSTR           # find code sites referencing a .rodata substring
  python dis.py cmdptrs               # every pointer to a CMD_ string (find dispatch/table)
  python dis.py strxref 0xADDR        # who references the string at this rodata addr
"""
import sys, struct, bisect
from elftools.elf.elffile import ELFFile
from capstone import *
from capstone.arm import ARM_OP_MEM, ARM_OP_IMM, ARM_REG_PC

BIN="img_trans_app.bin"
e=ELFFile(open(BIN,'rb'))
secs={s.name:(s['sh_addr'],s.data()) for s in e.iter_sections() if s.name}
text_a,text=secs['.text']
robufs=[(secs[n][0],secs[n][1]) for n in ('.rodata','.data.rel.ro','.data') if n in secs]
ro_a,ro=secs['.rodata']
def getstr(a):
    for base,buf in robufs:
        if base<=a<base+len(buf):
            o=a-base; end=buf.find(b'\x00',o)
            if 0<=end-o<300:
                try:return buf[o:end].decode('latin1')
                except:return None
    return None
rel=e.get_section_by_name('.rel.plt');dyn=e.get_section_by_name('.dynsym');plt_a=e.get_section_by_name('.plt')['sh_addr']
syms=list(dyn.iter_symbols());imports={}
for i,r in enumerate(rel.iter_relocations()): imports[plt_a+20+12*i]=syms[r['r_info_sym']].name
md=Cs(CS_ARCH_ARM,CS_MODE_ARM); md.detail=True
def rd32(va):
    o=va-text_a; return int.from_bytes(text[o:o+4],'little') if 0<=o<=len(text)-4 else None
insns={}
# gap-tolerant linear sweep: capstone halts at undecodable words (literal pools);
# restart 4 bytes past each stop so the WHOLE .text is covered (ARM is fixed 4-byte).
_off=0; _N=len(text)
while _off <= _N-4:
    _end=_off
    for ins in md.disasm(text[_off:], text_a+_off):
        insns[ins.address]=ins
        _end=(ins.address-text_a)+ins.size
    _off=_end if _end>_off else _off+4
addrs=sorted(insns)
# xref map (ldr-literal + movw/movt pairs)
xref={}
pend={}
for a in addrs:
    ins=insns[a]; mn=ins.mnemonic
    if mn=='ldr':
        for op in ins.operands:
            if op.type==ARM_OP_MEM and op.mem.base==ARM_REG_PC:
                v=rd32((a+8)+op.mem.disp)
                if v is not None and getstr(v): xref[a]=getstr(v)
    elif mn=='movw' and len(ins.operands)==2 and ins.operands[1].type==ARM_OP_IMM:
        pend[ins.operands[0].reg]=ins.operands[1].imm
    elif mn=='movt' and len(ins.operands)==2 and ins.operands[1].type==ARM_OP_IMM:
        rg=ins.operands[0].reg
        if rg in pend:
            full=(ins.operands[1].imm<<16)|pend.pop(rg)
            if getstr(full): xref[a]=getstr(full)
def annot(a):
    ins=insns[a]
    if a in xref: return '; "%s"'%xref[a][:46]
    if ins.mnemonic in('bl','blx') and ins.operands and ins.operands[0].type==ARM_OP_IMM:
        t=ins.operands[0].imm; return '; CALL %s'%imports.get(t,'sub_%x'%t)
    return ''
def fstart(a):
    i=bisect.bisect_right(addrs,a)-1
    for j in range(i,max(0,i-1200),-1):
        ins=insns[addrs[j]]
        if ins.mnemonic in('push','stmfd','stmdb') and 'lr' in ins.op_str: return addrs[j]
    return addrs[max(0,i-30)]
def dump(start,n=120):
    a=start;c=0
    while a in insns and c<n:
        ins=insns[a]; print("0x%08x %-7s %-26s %s"%(a,ins.mnemonic,ins.op_str,annot(a))); a+=ins.size;c+=1
def callers(target):
    out=[]
    for a in addrs:
        ins=insns[a]
        if ins.mnemonic in('bl','blx') and ins.operands and ins.operands[0].type==ARM_OP_IMM and ins.operands[0].imm==target:
            out.append(a)
    return out

cmd=sys.argv[1] if len(sys.argv)>1 else 'help'
if cmd=='func':
    a=int(sys.argv[2],16); n=int(sys.argv[3]) if len(sys.argv)>3 else 120
    s=fstart(a); print("== func @0x%x (req 0x%x) =="%(s,a)); dump(s,n)
elif cmd=='callers':
    t=int(sys.argv[2],16); cs=callers(t)
    print("callers of 0x%x: %s"%(t,[hex(x) for x in cs]))
    for c in cs[:6]:
        s=fstart(c); print("\n== caller fn @0x%x (call site 0x%x) =="%(s,c)); dump(s,90)
elif cmd=='xref':
    sub=sys.argv[2]; xs=[a for a,v in xref.items() if sub in v]
    print("xref(%r): %s"%(sub,[hex(x) for x in xs]))
    for x in xs[:4]:
        s=fstart(x); print("\n== fn @0x%x =="%s); dump(s,90)
elif cmd=='strxref':
    target=int(sys.argv[2],16)
    for a,v in xref.items():
        pass
    # find code addr whose resolved pointer == target
    hits=[]
    for a in addrs:
        ins=insns[a]
        if ins.mnemonic=='ldr':
            for op in ins.operands:
                if op.type==ARM_OP_MEM and op.mem.base==ARM_REG_PC:
                    if rd32((a+8)+op.mem.disp)==target: hits.append(a)
    print("ldr-literal refs to 0x%x: %s"%(target,[hex(x) for x in hits]))
    for h in hits[:4]:
        s=fstart(h); print("\n== fn @0x%x =="%s); dump(s,80)
elif cmd=='cmdptrs':
    cmdstr={}
    off=0
    while off<len(ro):
        end=ro.find(b'\x00',off)
        if end<0:break
        s=ro[off:end]
        if s.startswith(b'CMD_'):
            try:cmdstr[ro_a+off]=s.decode('latin1')
            except:pass
        off=end+1
    for sname in ('.data.rel.ro','.data','.rodata','.text'):
        if sname not in secs:continue
        base,buf=secs[sname]; hits=[]
        for o in range(0,len(buf)-3,4):
            w=struct.unpack_from('<I',buf,o)[0]
            if w in cmdstr: hits.append((base+o,cmdstr[w]))
        if hits:
            print("\n## %s: %d CMD-string ptrs"%(sname,len(hits)))
            prev=None
            for addr,name in hits:
                d=addr-prev if prev else 0; prev=addr
                print("  loc0x%08x (+%d)  %s"%(addr,d,name))
else:
    print(__doc__)
