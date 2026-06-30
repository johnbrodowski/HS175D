package q;

import f0.j;

/* JADX INFO: loaded from: classes.dex */
public class b extends p.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f10202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f10203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f10204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f10205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f10206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f10207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f10208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static long f10209l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n.b f10210d;

    static {
        long jD = p.a.d("diffuseColor");
        f10202e = jD;
        long jD2 = p.a.d("specularColor");
        f10203f = jD2;
        long jD3 = p.a.d("ambientColor");
        f10204g = jD3;
        long jD4 = p.a.d("emissiveColor");
        f10205h = jD4;
        long jD5 = p.a.d("reflectionColor");
        f10206i = jD5;
        long jD6 = p.a.d("ambientLightColor");
        f10207j = jD6;
        long jD7 = p.a.d("fogColor");
        f10208k = jD7;
        f10209l = jD | jD3 | jD2 | jD4 | jD5 | jD6 | jD7;
    }

    public b(long j7) {
        super(j7);
        this.f10210d = new n.b();
        if (!f(j7)) {
            throw new j("Invalid type specified");
        }
    }

    public static final boolean f(long j7) {
        return (j7 & f10209l) != 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(p.a aVar) {
        long j7 = this.f9975a;
        long j8 = aVar.f9975a;
        return j7 != j8 ? (int) (j7 - j8) : ((b) aVar).f10210d.g() - this.f10210d.g();
    }

    @Override // p.a
    public int hashCode() {
        return (super.hashCode() * 953) + this.f10210d.g();
    }

    public b(long j7, n.b bVar) {
        this(j7);
        if (bVar != null) {
            this.f10210d.e(bVar);
        }
    }

    public b(long j7, float f7, float f8, float f9, float f10) {
        this(j7);
        this.f10210d.d(f7, f8, f9, f10);
    }
}
