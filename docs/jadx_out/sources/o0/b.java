package o0;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class b implements l0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.h f9600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0.h f9601c;

    public b(l0.h hVar, l0.h hVar2) {
        this.f9600b = hVar;
        this.f9601c = hVar2;
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        this.f9600b.b(messageDigest);
        this.f9601c.b(messageDigest);
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9600b.equals(bVar.f9600b) && this.f9601c.equals(bVar.f9601c);
    }

    @Override // l0.h
    public int hashCode() {
        return (this.f9600b.hashCode() * 31) + this.f9601c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f9600b + ", signature=" + this.f9601c + '}';
    }
}
