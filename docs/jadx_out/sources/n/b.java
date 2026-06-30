package n;

import f0.r;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final b A;
    public static final b B;
    public static final b C;
    public static final b D;
    public static final b E;
    public static final b F;
    public static final b G;
    public static final b H;
    public static final b I;
    public static final b J;
    public static final b K;
    public static final b L;
    public static final b M;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f9081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f9082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f9083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f9084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f9085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f9086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f9087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f9088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f9089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f9090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f9091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f9092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f9093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f9094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f9095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f9096u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f9097v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f9098w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b f9099x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f9100y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f9101z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9105d;

    static {
        b bVar = new b(1.0f, 1.0f, 1.0f, 1.0f);
        f9080e = bVar;
        f9081f = new b(-1077952513);
        f9082g = new b(2139062271);
        f9083h = new b(1061109759);
        f9084i = new b(0.0f, 0.0f, 0.0f, 1.0f);
        f9085j = bVar.f();
        f9086k = new b(0.0f, 0.0f, 0.0f, 0.0f);
        f9087l = new b(0.0f, 0.0f, 1.0f, 1.0f);
        f9088m = new b(0.0f, 0.0f, 0.5f, 1.0f);
        f9089n = new b(1097458175);
        f9090o = new b(1887473919);
        f9091p = new b(-2016482305);
        f9092q = new b(0.0f, 1.0f, 1.0f, 1.0f);
        f9093r = new b(0.0f, 0.5f, 0.5f, 1.0f);
        f9094s = new b(16711935);
        f9095t = new b(2147418367);
        f9096u = new b(852308735);
        f9097v = new b(579543807);
        f9098w = new b(1804477439);
        f9099x = new b(-65281);
        f9100y = new b(-2686721);
        f9101z = new b(-626712321);
        A = new b(-5963521);
        B = new b(-1958407169);
        C = new b(-759919361);
        D = new b(-1306385665);
        E = new b(-16776961);
        F = new b(-13361921);
        G = new b(-8433409);
        H = new b(-92245249);
        I = new b(-9849601);
        J = new b(1.0f, 0.0f, 1.0f, 1.0f);
        K = new b(-1608453889);
        L = new b(-293409025);
        M = new b(-1339006721);
    }

    public b() {
    }

    public static int b(float f7, float f8, float f9, float f10) {
        return (((int) (f7 * 255.0f)) << 24) | (((int) (f8 * 255.0f)) << 16) | (((int) (f9 * 255.0f)) << 8) | ((int) (f10 * 255.0f));
    }

    public static void c(b bVar, int i7) {
        bVar.f9102a = (((-16777216) & i7) >>> 24) / 255.0f;
        bVar.f9103b = ((16711680 & i7) >>> 16) / 255.0f;
        bVar.f9104c = ((65280 & i7) >>> 8) / 255.0f;
        bVar.f9105d = (i7 & 255) / 255.0f;
    }

    public static b h(String str) {
        if (str.charAt(0) == '#') {
            str = str.substring(1);
        }
        return new b(Integer.valueOf(str.substring(0, 2), 16).intValue() / 255.0f, Integer.valueOf(str.substring(2, 4), 16).intValue() / 255.0f, Integer.valueOf(str.substring(4, 6), 16).intValue() / 255.0f, (str.length() != 8 ? 255 : Integer.valueOf(str.substring(6, 8), 16).intValue()) / 255.0f);
    }

    public b a() {
        float f7 = this.f9102a;
        if (f7 < 0.0f) {
            this.f9102a = 0.0f;
        } else if (f7 > 1.0f) {
            this.f9102a = 1.0f;
        }
        float f8 = this.f9103b;
        if (f8 < 0.0f) {
            this.f9103b = 0.0f;
        } else if (f8 > 1.0f) {
            this.f9103b = 1.0f;
        }
        float f9 = this.f9104c;
        if (f9 < 0.0f) {
            this.f9104c = 0.0f;
        } else if (f9 > 1.0f) {
            this.f9104c = 1.0f;
        }
        float f10 = this.f9105d;
        if (f10 < 0.0f) {
            this.f9105d = 0.0f;
        } else if (f10 > 1.0f) {
            this.f9105d = 1.0f;
        }
        return this;
    }

    public b d(float f7, float f8, float f9, float f10) {
        this.f9102a = f7;
        this.f9103b = f8;
        this.f9104c = f9;
        this.f9105d = f10;
        return a();
    }

    public b e(b bVar) {
        this.f9102a = bVar.f9102a;
        this.f9103b = bVar.f9103b;
        this.f9104c = bVar.f9104c;
        this.f9105d = bVar.f9105d;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && g() == ((b) obj).g();
    }

    public float f() {
        return r.c((((int) (this.f9105d * 255.0f)) << 24) | (((int) (this.f9104c * 255.0f)) << 16) | (((int) (this.f9103b * 255.0f)) << 8) | ((int) (this.f9102a * 255.0f)));
    }

    public int g() {
        return (((int) (this.f9105d * 255.0f)) << 24) | (((int) (this.f9104c * 255.0f)) << 16) | (((int) (this.f9103b * 255.0f)) << 8) | ((int) (this.f9102a * 255.0f));
    }

    public int hashCode() {
        float f7 = this.f9102a;
        int iA = (f7 != 0.0f ? r.a(f7) : 0) * 31;
        float f8 = this.f9103b;
        int iA2 = (iA + (f8 != 0.0f ? r.a(f8) : 0)) * 31;
        float f9 = this.f9104c;
        int iA3 = (iA2 + (f9 != 0.0f ? r.a(f9) : 0)) * 31;
        float f10 = this.f9105d;
        return iA3 + (f10 != 0.0f ? r.a(f10) : 0);
    }

    public String toString() {
        String hexString = Integer.toHexString((((int) (this.f9102a * 255.0f)) << 24) | (((int) (this.f9103b * 255.0f)) << 16) | (((int) (this.f9104c * 255.0f)) << 8) | ((int) (this.f9105d * 255.0f)));
        while (hexString.length() < 8) {
            hexString = "0" + hexString;
        }
        return hexString;
    }

    public b(int i7) {
        c(this, i7);
    }

    public b(float f7, float f8, float f9, float f10) {
        this.f9102a = f7;
        this.f9103b = f8;
        this.f9104c = f9;
        this.f9105d = f10;
        a();
    }

    public b(b bVar) {
        e(bVar);
    }
}
