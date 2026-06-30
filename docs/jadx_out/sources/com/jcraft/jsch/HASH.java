package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface HASH {
    byte[] digest() throws Exception;

    int getBlockSize();

    void init() throws Exception;

    void update(byte[] bArr, int i7, int i8) throws Exception;
}
