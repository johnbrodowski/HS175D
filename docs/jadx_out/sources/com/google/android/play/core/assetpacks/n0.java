package com.google.android.play.core.assetpacks;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class n0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f3165b;

    n0(long j7, Map map) {
        this.f3164a = j7;
        this.f3165b = map;
    }

    @Override // com.google.android.play.core.assetpacks.c
    public final Map c() {
        return this.f3165b;
    }

    @Override // com.google.android.play.core.assetpacks.c
    public final long d() {
        return this.f3164a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f3164a == cVar.d() && this.f3165b.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.f3164a;
        return ((((int) (j7 ^ (j7 >>> 32))) ^ 1000003) * 1000003) ^ this.f3165b.hashCode();
    }

    public final String toString() {
        return "AssetPackStates{totalBytes=" + this.f3164a + ", packStates=" + this.f3165b.toString() + "}";
    }
}
