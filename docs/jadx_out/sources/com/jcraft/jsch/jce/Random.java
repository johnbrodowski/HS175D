package com.jcraft.jsch.jce;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public class Random implements com.jcraft.jsch.Random {
    private SecureRandom random;
    private byte[] tmp = new byte[16];

    public Random() {
        this.random = null;
        this.random = new SecureRandom();
    }

    @Override // com.jcraft.jsch.Random
    public void fill(byte[] bArr, int i7, int i8) {
        if (i8 > this.tmp.length) {
            this.tmp = new byte[i8];
        }
        this.random.nextBytes(this.tmp);
        System.arraycopy(this.tmp, 0, bArr, i7, i8);
    }
}
