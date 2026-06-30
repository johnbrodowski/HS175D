package w0;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f12560a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f12561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f12562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f12563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f12564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f12565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f12566g;

    private static class a extends k {
        a() {
        }

        @Override // w0.k
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // w0.k
        public float b(int i7, int i8, int i9, int i10) {
            if (Math.min(i8 / i10, i7 / i9) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    private static class b extends k {
        b() {
        }

        @Override // w0.k
        public g a(int i7, int i8, int i9, int i10) {
            return g.MEMORY;
        }

        @Override // w0.k
        public float b(int i7, int i8, int i9, int i10) {
            int iCeil = (int) Math.ceil(Math.max(i8 / i10, i7 / i9));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    private static class c extends k {
        c() {
        }

        @Override // w0.k
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // w0.k
        public float b(int i7, int i8, int i9, int i10) {
            return Math.min(1.0f, k.f12560a.b(i7, i8, i9, i10));
        }
    }

    private static class d extends k {
        d() {
        }

        @Override // w0.k
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // w0.k
        public float b(int i7, int i8, int i9, int i10) {
            return Math.max(i9 / i7, i10 / i8);
        }
    }

    private static class e extends k {
        e() {
        }

        @Override // w0.k
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // w0.k
        public float b(int i7, int i8, int i9, int i10) {
            return Math.min(i9 / i7, i10 / i8);
        }
    }

    private static class f extends k {
        f() {
        }

        @Override // w0.k
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // w0.k
        public float b(int i7, int i8, int i9, int i10) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f12561b = dVar;
        f12562c = new a();
        f12563d = new b();
        f12564e = new c();
        f12565f = new f();
        f12566g = dVar;
    }

    public abstract g a(int i7, int i8, int i9, int i10);

    public abstract float b(int i7, int i8, int i9, int i10);
}
