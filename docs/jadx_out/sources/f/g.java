package f;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f7829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f7830f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f7831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f7832h;

        public a(int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z7) {
            this.f7825a = i7;
            this.f7826b = i8;
            this.f7827c = i9;
            this.f7828d = i10;
            this.f7829e = i11;
            this.f7830f = i12;
            this.f7831g = i13;
            this.f7832h = z7;
        }

        public String toString() {
            return "r: " + this.f7825a + ", g: " + this.f7826b + ", b: " + this.f7827c + ", a: " + this.f7828d + ", depth: " + this.f7829e + ", stencil: " + this.f7830f + ", num samples: " + this.f7831g + ", coverage sampling: " + this.f7832h;
        }
    }

    int a();

    float b();

    void e();

    boolean g();

    int getHeight();

    boolean h(String str);
}
