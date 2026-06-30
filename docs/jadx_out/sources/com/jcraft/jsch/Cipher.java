package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface Cipher {
    public static final int DECRYPT_MODE = 1;
    public static final int ENCRYPT_MODE = 0;

    int getBlockSize();

    int getIVSize();

    void init(int i7, byte[] bArr, byte[] bArr2) throws Exception;

    boolean isCBC();

    void update(byte[] bArr, int i7, int i8, byte[] bArr2, int i9) throws Exception;
}
