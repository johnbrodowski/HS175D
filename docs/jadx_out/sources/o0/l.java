package o0;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class l implements l0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f9730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f9731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l0.h f9732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f9733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l0.j f9734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9735j;

    public l(Object obj, l0.h hVar, int i7, int i8, Map map, Class cls, Class cls2, l0.j jVar) {
        this.f9727b = j1.h.d(obj);
        this.f9732g = (l0.h) j1.h.e(hVar, "Signature must not be null");
        this.f9728c = i7;
        this.f9729d = i8;
        this.f9733h = (Map) j1.h.d(map);
        this.f9730e = (Class) j1.h.e(cls, "Resource class must not be null");
        this.f9731f = (Class) j1.h.e(cls2, "Transcode class must not be null");
        this.f9734i = (l0.j) j1.h.d(jVar);
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f9727b.equals(lVar.f9727b) && this.f9732g.equals(lVar.f9732g) && this.f9729d == lVar.f9729d && this.f9728c == lVar.f9728c && this.f9733h.equals(lVar.f9733h) && this.f9730e.equals(lVar.f9730e) && this.f9731f.equals(lVar.f9731f) && this.f9734i.equals(lVar.f9734i);
    }

    @Override // l0.h
    public int hashCode() {
        if (this.f9735j == 0) {
            int iHashCode = this.f9727b.hashCode();
            this.f9735j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f9732g.hashCode()) * 31) + this.f9728c) * 31) + this.f9729d;
            this.f9735j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f9733h.hashCode();
            this.f9735j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f9730e.hashCode();
            this.f9735j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f9731f.hashCode();
            this.f9735j = iHashCode5;
            this.f9735j = (iHashCode5 * 31) + this.f9734i.hashCode();
        }
        return this.f9735j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f9727b + ", width=" + this.f9728c + ", height=" + this.f9729d + ", resourceClass=" + this.f9730e + ", transcodeClass=" + this.f9731f + ", signature=" + this.f9732g + ", hashCode=" + this.f9735j + ", transformations=" + this.f9733h + ", options=" + this.f9734i + '}';
    }
}
