package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public class Packet {
    private static Random random;
    byte[] ba4 = new byte[4];
    Buffer buffer;

    public Packet(Buffer buffer) {
        this.buffer = buffer;
    }

    static void setRandom(Random random2) {
        random = random2;
    }

    Buffer getBuffer() {
        return this.buffer;
    }

    void padding(int i7) {
        Buffer buffer = this.buffer;
        int i8 = buffer.index;
        int i9 = (-i8) & (i7 - 1);
        if (i9 < i7) {
            i9 += i7;
        }
        int i10 = (i8 + i9) - 4;
        byte[] bArr = this.ba4;
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
        System.arraycopy(bArr, 0, buffer.buffer, 0, 4);
        this.buffer.buffer[4] = (byte) i9;
        synchronized (random) {
            Random random2 = random;
            Buffer buffer2 = this.buffer;
            random2.fill(buffer2.buffer, buffer2.index, i9);
        }
        this.buffer.skip(i9);
    }

    public void reset() {
        this.buffer.index = 5;
    }

    int shift(int i7, int i8, int i9) {
        int i10 = i7 + 14;
        int i11 = (-i10) & (i8 - 1);
        if (i11 < i8) {
            i11 += i8;
        }
        int i12 = i11 + i10 + i9 + 32;
        Buffer buffer = this.buffer;
        byte[] bArr = buffer.buffer;
        int length = bArr.length;
        int i13 = buffer.index;
        if (length < ((i12 + i13) - 14) - i7) {
            byte[] bArr2 = new byte[((i13 + i12) - 14) - i7];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.buffer.buffer = bArr2;
        }
        byte[] bArr3 = this.buffer.buffer;
        System.arraycopy(bArr3, i10, bArr3, i12, (r6.index - 14) - i7);
        Buffer buffer2 = this.buffer;
        buffer2.index = 10;
        buffer2.putInt(i7);
        this.buffer.index = i10;
        return i12;
    }

    void unshift(byte b8, int i7, int i8, int i9) {
        byte[] bArr = this.buffer.buffer;
        System.arraycopy(bArr, i8, bArr, 14, i9);
        Buffer buffer = this.buffer;
        buffer.buffer[5] = b8;
        buffer.index = 6;
        buffer.putInt(i7);
        this.buffer.putInt(i9);
        this.buffer.index = i9 + 14;
    }
}
