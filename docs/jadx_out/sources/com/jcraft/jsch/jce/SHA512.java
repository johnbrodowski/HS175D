package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class SHA512 implements HASH {
    MessageDigest md;

    @Override // com.jcraft.jsch.HASH
    public byte[] digest() throws Exception {
        return this.md.digest();
    }

    @Override // com.jcraft.jsch.HASH
    public int getBlockSize() {
        return 64;
    }

    @Override // com.jcraft.jsch.HASH
    public void init() throws Exception {
        try {
            this.md = MessageDigest.getInstance("SHA-512");
        } catch (Exception e8) {
            System.err.println(e8);
        }
    }

    @Override // com.jcraft.jsch.HASH
    public void update(byte[] bArr, int i7, int i8) throws Exception {
        this.md.update(bArr, i7, i8);
    }
}
