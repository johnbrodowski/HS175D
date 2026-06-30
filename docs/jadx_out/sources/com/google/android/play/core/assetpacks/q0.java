package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
abstract class q0 {
    static int a(byte[] bArr, int i7) {
        return ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
    }

    static long b(byte[] bArr, int i7) {
        int i8 = i7 + 2;
        return ((long) ((a(bArr, i8) << 16) | a(bArr, i7))) & 4294967295L;
    }
}
