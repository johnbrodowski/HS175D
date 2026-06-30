package com.lgQxView;

/* JADX INFO: loaded from: classes.dex */
public interface LgHwEncoderCallback {
    void lgHwEncoderH264(byte[] bArr, long j7, int i7);

    void lgHwEncoderSpsPps(byte[] bArr, byte[] bArr2, int i7, int i8);

    void lgHwEncoderStop();
}
