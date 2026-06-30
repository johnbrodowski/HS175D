package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface MAC {
    void doFinal(byte[] bArr, int i7);

    int getBlockSize();

    String getName();

    void init(byte[] bArr) throws Exception;

    void update(int i7);

    void update(byte[] bArr, int i7, int i8);
}
