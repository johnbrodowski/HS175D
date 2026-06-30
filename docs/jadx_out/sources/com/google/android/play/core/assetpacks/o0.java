package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
final class o0 extends h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3181e;

    o0(int i7, String str, long j7, long j8, int i8) {
        this.f3177a = i7;
        this.f3178b = str;
        this.f3179c = j7;
        this.f3180d = j8;
        this.f3181e = i8;
    }

    @Override // com.google.android.play.core.assetpacks.h3
    final int a() {
        return this.f3177a;
    }

    @Override // com.google.android.play.core.assetpacks.h3
    final int b() {
        return this.f3181e;
    }

    @Override // com.google.android.play.core.assetpacks.h3
    final long c() {
        return this.f3179c;
    }

    @Override // com.google.android.play.core.assetpacks.h3
    final long d() {
        return this.f3180d;
    }

    @Override // com.google.android.play.core.assetpacks.h3
    final String e() {
        return this.f3178b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h3) {
            h3 h3Var = (h3) obj;
            if (this.f3177a == h3Var.a() && ((str = this.f3178b) != null ? str.equals(h3Var.e()) : h3Var.e() == null) && this.f3179c == h3Var.c() && this.f3180d == h3Var.d() && this.f3181e == h3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f3178b;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i7 = this.f3177a;
        long j7 = this.f3179c;
        long j8 = this.f3180d;
        return ((((((iHashCode ^ ((i7 ^ 1000003) * 1000003)) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ this.f3181e;
    }

    public final String toString() {
        return "SliceCheckpoint{fileExtractionStatus=" + this.f3177a + ", filePath=" + this.f3178b + ", fileOffset=" + this.f3179c + ", remainingBytes=" + this.f3180d + ", previousChunk=" + this.f3181e + "}";
    }
}
