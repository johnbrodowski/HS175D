package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
abstract class n extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakReference f1135c = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f1136b;

    n(byte[] bArr) {
        super(bArr);
        this.f1136b = f1135c;
    }

    @Override // com.google.android.gms.common.l
    final byte[] w0() {
        byte[] bArrX0;
        synchronized (this) {
            try {
                bArrX0 = (byte[]) this.f1136b.get();
                if (bArrX0 == null) {
                    bArrX0 = x0();
                    this.f1136b = new WeakReference(bArrX0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrX0;
    }

    protected abstract byte[] x0();
}
