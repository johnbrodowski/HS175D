package a0;

import f0.r;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class h implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f52c = new h(1.0f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f53d = new h(0.0f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f54e = new h(0.0f, 0.0f);
    private static final long serialVersionUID = 913902788239530931L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f55a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f56b;

    public h() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return r.a(this.f55a) == r.a(hVar.f55a) && r.a(this.f56b) == r.a(hVar.f56b);
    }

    public int hashCode() {
        return ((r.a(this.f55a) + 31) * 31) + r.a(this.f56b);
    }

    public String toString() {
        return "(" + this.f55a + "," + this.f56b + ")";
    }

    public h(float f7, float f8) {
        this.f55a = f7;
        this.f56b = f8;
    }
}
