package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
final class l0 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3134d;

    l0(int i7, String str, String str2) {
        this.f3132b = i7;
        this.f3133c = str;
        this.f3134d = str2;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final String a() {
        return this.f3134d;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final int b() {
        return this.f3132b;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final String c() {
        return this.f3133c;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f3132b == bVar.b() && ((str = this.f3133c) != null ? str.equals(bVar.c()) : bVar.c() == null) && ((str2 = this.f3134d) != null ? str2.equals(bVar.a()) : bVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f3133c;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i7 = this.f3132b;
        String str2 = this.f3134d;
        return ((iHashCode ^ ((i7 ^ 1000003) * 1000003)) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AssetPackLocation{packStorageMethod=" + this.f3132b + ", path=" + this.f3133c + ", assetsPath=" + this.f3134d + "}";
    }
}
