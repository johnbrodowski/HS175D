package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
abstract class l extends u1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1133a;

    protected l(byte[] bArr) {
        u1.g.a(bArr.length == 25);
        this.f1133a = Arrays.hashCode(bArr);
    }

    protected static byte[] v0(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e8) {
            throw new AssertionError(e8);
        }
    }

    public final boolean equals(Object obj) {
        z1.b bVarU;
        if (obj != null && (obj instanceof u1.l)) {
            try {
                u1.l lVar = (u1.l) obj;
                if (lVar.o0() == this.f1133a && (bVarU = lVar.u()) != null) {
                    return Arrays.equals(w0(), (byte[]) z1.d.v0(bVarU));
                }
                return false;
            } catch (RemoteException e8) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e8);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1133a;
    }

    @Override // u1.l
    public final int o0() {
        return this.f1133a;
    }

    @Override // u1.l
    public final z1.b u() {
        return z1.d.w0(w0());
    }

    abstract byte[] w0();
}
