package q;

import f0.j;
import f0.r;
import x.i;

/* JADX INFO: loaded from: classes.dex */
public class e extends p.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f10216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f10217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f10218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f10219m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f10220n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f10221o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f10222p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static long f10223q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f10224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10229i;

    static {
        long jD = p.a.d("diffuseTexture");
        f10216j = jD;
        long jD2 = p.a.d("specularTexture");
        f10217k = jD2;
        long jD3 = p.a.d("bumpTexture");
        f10218l = jD3;
        long jD4 = p.a.d("normalTexture");
        f10219m = jD4;
        long jD5 = p.a.d("ambientTexture");
        f10220n = jD5;
        long jD6 = p.a.d("emissiveTexture");
        f10221o = jD6;
        long jD7 = p.a.d("reflectionTexture");
        f10222p = jD7;
        f10223q = jD | jD2 | jD3 | jD4 | jD5 | jD6 | jD7;
    }

    public e(long j7) {
        super(j7);
        this.f10225e = 0.0f;
        this.f10226f = 0.0f;
        this.f10227g = 1.0f;
        this.f10228h = 1.0f;
        this.f10229i = 0;
        if (!f(j7)) {
            throw new j("Invalid type specified");
        }
        this.f10224d = new i();
    }

    public static final boolean f(long j7) {
        return (j7 & f10223q) != 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(p.a aVar) {
        long j7 = this.f9975a;
        long j8 = aVar.f9975a;
        if (j7 != j8) {
            return j7 < j8 ? -1 : 1;
        }
        e eVar = (e) aVar;
        int iCompareTo = this.f10224d.compareTo(eVar.f10224d);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i7 = this.f10229i;
        int i8 = eVar.f10229i;
        if (i7 != i8) {
            return i7 - i8;
        }
        if (!a0.d.a(this.f10227g, eVar.f10227g)) {
            return this.f10227g > eVar.f10227g ? 1 : -1;
        }
        if (!a0.d.a(this.f10228h, eVar.f10228h)) {
            return this.f10228h > eVar.f10228h ? 1 : -1;
        }
        if (!a0.d.a(this.f10225e, eVar.f10225e)) {
            return this.f10225e > eVar.f10225e ? 1 : -1;
        }
        if (a0.d.a(this.f10226f, eVar.f10226f)) {
            return 0;
        }
        return this.f10226f > eVar.f10226f ? 1 : -1;
    }

    @Override // p.a
    public int hashCode() {
        return (((((((((((super.hashCode() * 991) + this.f10224d.hashCode()) * 991) + r.b(this.f10225e)) * 991) + r.b(this.f10226f)) * 991) + r.b(this.f10227g)) * 991) + r.b(this.f10228h)) * 991) + this.f10229i;
    }

    public e(long j7, i iVar) {
        this(j7);
        this.f10224d.c(iVar);
    }

    public e(long j7, i iVar, float f7, float f8, float f9, float f10, int i7) {
        this(j7, iVar);
        this.f10225e = f7;
        this.f10226f = f8;
        this.f10227g = f9;
        this.f10228h = f10;
        this.f10229i = i7;
    }

    public e(long j7, i iVar, float f7, float f8, float f9, float f10) {
        this(j7, iVar, f7, f8, f9, f10, 0);
    }
}
