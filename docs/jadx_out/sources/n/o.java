package n;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9177h;

    public o(int i7, int i8, String str) {
        this(i7, i8, str, 0);
    }

    public static o a() {
        return new o(256, 3, "a_binormal");
    }

    public static o b(int i7) {
        return new o(64, 2, "a_boneWeight" + i7, i7);
    }

    public static o c() {
        return new o(4, 4, 5121, true, "a_color");
    }

    public static o d() {
        return new o(2, 4, 5126, false, "a_color");
    }

    public static o e() {
        return new o(8, 3, "a_normal");
    }

    public static o f() {
        return new o(1, 3, "a_position");
    }

    public static o g() {
        return new o(128, 3, "a_tangent");
    }

    public static o h(int i7) {
        return new o(16, 2, "a_texCoord" + i7, i7);
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return i((o) obj);
        }
        return false;
    }

    public int hashCode() {
        return (((j() * 541) + this.f9171b) * 541) + this.f9175f.hashCode();
    }

    public boolean i(o oVar) {
        return oVar != null && this.f9170a == oVar.f9170a && this.f9171b == oVar.f9171b && this.f9173d == oVar.f9173d && this.f9172c == oVar.f9172c && this.f9175f.equals(oVar.f9175f) && this.f9176g == oVar.f9176g;
    }

    public int j() {
        return (this.f9177h << 8) + (this.f9176g & 255);
    }

    public int k() {
        int i7 = this.f9173d;
        if (i7 == 5126 || i7 == 5132) {
            return this.f9171b * 4;
        }
        switch (i7) {
            case 5120:
            case 5121:
                return this.f9171b;
            case 5122:
            case 5123:
                return this.f9171b * 2;
            default:
                return 0;
        }
    }

    public o(int i7, int i8, String str, int i9) {
        this(i7, i8, i7 == 4 ? 5121 : 5126, i7 == 4, str, i9);
    }

    public o(int i7, int i8, int i9, boolean z7, String str) {
        this(i7, i8, i9, z7, str, 0);
    }

    public o(int i7, int i8, int i9, boolean z7, String str, int i10) {
        this.f9170a = i7;
        this.f9171b = i8;
        this.f9173d = i9;
        this.f9172c = z7;
        this.f9175f = str;
        this.f9176g = i10;
        this.f9177h = Integer.numberOfTrailingZeros(i7);
    }
}
