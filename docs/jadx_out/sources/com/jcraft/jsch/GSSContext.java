package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public interface GSSContext {
    void create(String str, String str2) throws JSchException;

    void dispose();

    byte[] getMIC(byte[] bArr, int i7, int i8);

    byte[] init(byte[] bArr, int i7, int i8) throws JSchException;

    boolean isEstablished();
}
