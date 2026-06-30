package com.jcraft.jsch.jcraft;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
class HMAC {
    private static final int B = 64;
    private byte[] k_ipad = null;
    private byte[] k_opad = null;
    private MessageDigest md = null;
    private int bsize = 0;
    private final byte[] tmp = new byte[4];

    HMAC() {
    }

    public void doFinal(byte[] bArr, int i7) {
        byte[] bArrDigest = this.md.digest();
        this.md.update(this.k_opad, 0, 64);
        this.md.update(bArrDigest, 0, this.bsize);
        try {
            this.md.digest(bArr, i7, this.bsize);
        } catch (Exception unused) {
        }
        this.md.update(this.k_ipad, 0, 64);
    }

    public int getBlockSize() {
        return this.bsize;
    }

    public void init(byte[] bArr) throws Exception {
        this.md.reset();
        int length = bArr.length;
        int i7 = this.bsize;
        if (length > i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, 0, bArr2, 0, i7);
            bArr = bArr2;
        }
        if (bArr.length > 64) {
            this.md.update(bArr, 0, bArr.length);
            bArr = this.md.digest();
        }
        byte[] bArr3 = new byte[64];
        this.k_ipad = bArr3;
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        byte[] bArr4 = new byte[64];
        this.k_opad = bArr4;
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        for (int i8 = 0; i8 < 64; i8++) {
            byte[] bArr5 = this.k_ipad;
            bArr5[i8] = (byte) (bArr5[i8] ^ 54);
            byte[] bArr6 = this.k_opad;
            bArr6[i8] = (byte) (bArr6[i8] ^ 92);
        }
        this.md.update(this.k_ipad, 0, 64);
    }

    protected void setH(MessageDigest messageDigest) {
        this.md = messageDigest;
        this.bsize = messageDigest.getDigestLength();
    }

    public void update(int i7) {
        byte[] bArr = this.tmp;
        bArr[0] = (byte) (i7 >>> 24);
        bArr[1] = (byte) (i7 >>> 16);
        bArr[2] = (byte) (i7 >>> 8);
        bArr[3] = (byte) i7;
        update(bArr, 0, 4);
    }

    public void update(byte[] bArr, int i7, int i8) {
        this.md.update(bArr, i7, i8);
    }
}
