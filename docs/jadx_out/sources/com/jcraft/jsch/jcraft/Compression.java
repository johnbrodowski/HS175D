package com.jcraft.jsch.jcraft;

import x4.p;

/* JADX INFO: loaded from: classes.dex */
public class Compression implements com.jcraft.jsch.Compression {
    private static final int BUF_SIZE = 4096;
    private byte[] inflated_buf;
    private int type;
    private final int buffer_margin = 52;
    private byte[] tmpbuf = new byte[4096];
    private p stream = new p();

    @Override // com.jcraft.jsch.Compression
    public byte[] compress(byte[] bArr, int i7, int[] iArr) {
        p pVar = this.stream;
        pVar.f12994a = bArr;
        pVar.f12995b = i7;
        pVar.f12996c = iArr[0] - i7;
        do {
            p pVar2 = this.stream;
            pVar2.f12998e = this.tmpbuf;
            pVar2.f12999f = 0;
            pVar2.f13000g = 4096;
            int iA = pVar2.a(1);
            if (iA != 0) {
                System.err.println("compress: deflate returnd " + iA);
            } else {
                int i8 = 4096 - this.stream.f13000g;
                int i9 = i7 + i8;
                int i10 = i9 + 52;
                if (bArr.length < i10) {
                    byte[] bArr2 = new byte[i10 * 2];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    bArr = bArr2;
                }
                System.arraycopy(this.tmpbuf, 0, bArr, i7, i8);
                i7 = i9;
            }
        } while (this.stream.f13000g == 0);
        iArr[0] = i7;
        return bArr;
    }

    @Override // com.jcraft.jsch.Compression
    public void init(int i7, int i8) {
        if (i7 == 1) {
            this.stream.b(i8);
            this.type = 1;
        } else if (i7 == 0) {
            this.stream.h();
            this.inflated_buf = new byte[4096];
            this.type = 0;
        }
    }

    @Override // com.jcraft.jsch.Compression
    public byte[] uncompress(byte[] bArr, int i7, int[] iArr) {
        p pVar = this.stream;
        pVar.f12994a = bArr;
        pVar.f12995b = i7;
        pVar.f12996c = iArr[0];
        int i8 = 0;
        while (true) {
            p pVar2 = this.stream;
            pVar2.f12998e = this.tmpbuf;
            pVar2.f12999f = 0;
            pVar2.f13000g = 4096;
            int iG = pVar2.g(1);
            if (iG == -5) {
                if (i8 > bArr.length - i7) {
                    byte[] bArr2 = new byte[i8 + i7];
                    System.arraycopy(bArr, 0, bArr2, 0, i7);
                    System.arraycopy(this.inflated_buf, 0, bArr2, i7, i8);
                    bArr = bArr2;
                } else {
                    System.arraycopy(this.inflated_buf, 0, bArr, i7, i8);
                }
                iArr[0] = i8;
                return bArr;
            }
            if (iG != 0) {
                System.err.println("uncompress: inflate returnd " + iG);
                return null;
            }
            byte[] bArr3 = this.inflated_buf;
            int length = bArr3.length;
            int i9 = i8 + 4096;
            int i10 = this.stream.f13000g;
            if (length < i9 - i10) {
                int length2 = bArr3.length * 2;
                if (length2 < i9 - i10) {
                    length2 = i9 - i10;
                }
                byte[] bArr4 = new byte[length2];
                System.arraycopy(bArr3, 0, bArr4, 0, i8);
                this.inflated_buf = bArr4;
            }
            System.arraycopy(this.tmpbuf, 0, this.inflated_buf, i8, 4096 - this.stream.f13000g);
            i8 += 4096 - this.stream.f13000g;
            iArr[0] = i8;
        }
    }
}
