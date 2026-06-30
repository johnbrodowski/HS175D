package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
final class m3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y2.i0 f3160b = new y2.i0("VerifySliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3161a;

    m3(h0 h0Var) {
        this.f3161a = h0Var;
    }

    private final void b(l3 l3Var, File file) {
        try {
            File fileA = this.f3161a.A(l3Var.f3004b, l3Var.f3142c, l3Var.f3143d, l3Var.f3144e);
            if (!fileA.exists()) {
                throw new i1(String.format("Cannot find metadata files for slice %s.", l3Var.f3144e), l3Var.f3003a);
            }
            try {
                if (!l2.a(k3.a(file, fileA)).equals(l3Var.f3145f)) {
                    throw new i1(String.format("Verification failed for slice %s.", l3Var.f3144e), l3Var.f3003a);
                }
                f3160b.d("Verification of slice %s of pack %s successful.", l3Var.f3144e, l3Var.f3004b);
            } catch (IOException e8) {
                throw new i1(String.format("Could not digest file during verification for slice %s.", l3Var.f3144e), e8, l3Var.f3003a);
            } catch (NoSuchAlgorithmException e9) {
                throw new i1("SHA256 algorithm not supported.", e9, l3Var.f3003a);
            }
        } catch (IOException e10) {
            throw new i1(String.format("Could not reconstruct slice archive during verification for slice %s.", l3Var.f3144e), e10, l3Var.f3003a);
        }
    }

    public final void a(l3 l3Var) {
        File fileB = this.f3161a.B(l3Var.f3004b, l3Var.f3142c, l3Var.f3143d, l3Var.f3144e);
        if (!fileB.exists()) {
            throw new i1(String.format("Cannot find unverified files for slice %s.", l3Var.f3144e), l3Var.f3003a);
        }
        b(l3Var, fileB);
        File fileC = this.f3161a.C(l3Var.f3004b, l3Var.f3142c, l3Var.f3143d, l3Var.f3144e);
        if (!fileC.exists()) {
            fileC.mkdirs();
        }
        if (!fileB.renameTo(fileC)) {
            throw new i1(String.format("Failed to move slice %s after verification.", l3Var.f3144e), l3Var.f3003a);
        }
    }
}
