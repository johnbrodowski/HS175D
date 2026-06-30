package i1;

import java.security.MessageDigest;
import l0.h;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8457b;

    public b(Object obj) {
        this.f8457b = j1.h.d(obj);
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.f8457b.toString().getBytes(h.f8881a));
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f8457b.equals(((b) obj).f8457b);
        }
        return false;
    }

    @Override // l0.h
    public int hashCode() {
        return this.f8457b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f8457b + '}';
    }
}
