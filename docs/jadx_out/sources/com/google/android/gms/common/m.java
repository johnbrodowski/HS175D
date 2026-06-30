package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class m extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f1134b;

    m(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f1134b = bArr;
    }

    @Override // com.google.android.gms.common.l
    final byte[] w0() {
        return this.f1134b;
    }
}
