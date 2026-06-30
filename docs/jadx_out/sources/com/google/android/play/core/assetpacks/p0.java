package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class p0 extends o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f3190f;

    p0(String str, long j7, int i7, boolean z7, boolean z8, byte[] bArr) {
        this.f3185a = str;
        this.f3186b = j7;
        this.f3187c = i7;
        this.f3188d = z7;
        this.f3189e = z8;
        this.f3190f = bArr;
    }

    @Override // com.google.android.play.core.assetpacks.o3
    final int a() {
        return this.f3187c;
    }

    @Override // com.google.android.play.core.assetpacks.o3
    final long b() {
        return this.f3186b;
    }

    @Override // com.google.android.play.core.assetpacks.o3
    final String c() {
        return this.f3185a;
    }

    @Override // com.google.android.play.core.assetpacks.o3
    final boolean d() {
        return this.f3189e;
    }

    @Override // com.google.android.play.core.assetpacks.o3
    final boolean e() {
        return this.f3188d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o3) {
            o3 o3Var = (o3) obj;
            String str = this.f3185a;
            if (str != null ? str.equals(o3Var.c()) : o3Var.c() == null) {
                if (this.f3186b == o3Var.b() && this.f3187c == o3Var.a() && this.f3188d == o3Var.e() && this.f3189e == o3Var.d()) {
                    if (Arrays.equals(this.f3190f, o3Var instanceof p0 ? ((p0) o3Var).f3190f : o3Var.f())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.o3
    final byte[] f() {
        return this.f3190f;
    }

    public final int hashCode() {
        String str = this.f3185a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j7 = this.f3186b;
        int i7 = this.f3187c;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ i7) * 1000003) ^ (true != this.f3188d ? 1237 : 1231)) * 1000003) ^ (true != this.f3189e ? 1237 : 1231)) * 1000003) ^ Arrays.hashCode(this.f3190f);
    }

    public final String toString() {
        return "ZipEntry{name=" + this.f3185a + ", size=" + this.f3186b + ", compressionMethod=" + this.f3187c + ", isPartial=" + this.f3188d + ", isEndOfArchive=" + this.f3189e + ", headerBytes=" + Arrays.toString(this.f3190f) + "}";
    }
}
