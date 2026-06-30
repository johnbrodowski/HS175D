package g6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8270b;

    public j(Object obj, Object obj2) {
        this.f8269a = obj;
        this.f8270b = obj2;
    }

    public final Object a() {
        return this.f8269a;
    }

    public final Object b() {
        return this.f8270b;
    }

    public final Object c() {
        return this.f8269a;
    }

    public final Object d() {
        return this.f8270b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.j.a(this.f8269a, jVar.f8269a) && kotlin.jvm.internal.j.a(this.f8270b, jVar.f8270b);
    }

    public int hashCode() {
        Object obj = this.f8269a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f8270b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f8269a + ", " + this.f8270b + ')';
    }
}
