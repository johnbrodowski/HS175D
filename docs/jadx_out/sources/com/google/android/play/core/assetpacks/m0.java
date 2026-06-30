package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
final class m0 extends AssetPackState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f3155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3156i;

    m0(String str, int i7, int i8, long j7, long j8, int i9, int i10, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f3148a = str;
        this.f3149b = i7;
        this.f3150c = i8;
        this.f3151d = j7;
        this.f3152e = j8;
        this.f3153f = i9;
        this.f3154g = i10;
        if (str2 == null) {
            throw new NullPointerException("Null availableVersionTag");
        }
        this.f3155h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null installedVersionTag");
        }
        this.f3156i = str3;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String b() {
        return this.f3155h;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long d() {
        return this.f3151d;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int e() {
        return this.f3150c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackState) {
            AssetPackState assetPackState = (AssetPackState) obj;
            if (this.f3148a.equals(assetPackState.g()) && this.f3149b == assetPackState.h() && this.f3150c == assetPackState.e() && this.f3151d == assetPackState.d() && this.f3152e == assetPackState.i() && this.f3153f == assetPackState.j() && this.f3154g == assetPackState.k() && this.f3155h.equals(assetPackState.b()) && this.f3156i.equals(assetPackState.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String f() {
        return this.f3156i;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String g() {
        return this.f3148a;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int h() {
        return this.f3149b;
    }

    public final int hashCode() {
        int iHashCode = this.f3148a.hashCode() ^ 1000003;
        long j7 = this.f3152e;
        String str = this.f3155h;
        long j8 = this.f3151d;
        return (((((((((((((((iHashCode * 1000003) ^ this.f3149b) * 1000003) ^ this.f3150c) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f3153f) * 1000003) ^ this.f3154g) * 1000003) ^ str.hashCode()) * 1000003) ^ this.f3156i.hashCode();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long i() {
        return this.f3152e;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int j() {
        return this.f3153f;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int k() {
        return this.f3154g;
    }

    public final String toString() {
        return "AssetPackState{name=" + this.f3148a + ", status=" + this.f3149b + ", errorCode=" + this.f3150c + ", bytesDownloaded=" + this.f3151d + ", totalBytesToDownload=" + this.f3152e + ", transferProgressPercentage=" + this.f3153f + ", updateAvailability=" + this.f3154g + ", availableVersionTag=" + this.f3155h + ", installedVersionTag=" + this.f3156i + "}";
    }
}
