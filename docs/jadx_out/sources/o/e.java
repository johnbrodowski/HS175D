package o;

import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private int A;
    private boolean[] B;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f0.a f9480t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c[] f9482v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9483w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f9485y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f0.a f9486z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0095e f9461a = new C0095e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f9462b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0095e f9463c = new C0095e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f9464d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f9465e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f9466f = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f9467g = new f();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f9468h = new f();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f9469i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f9470j = new f();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f9471k = new f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private f f9472l = new f();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f9473m = new f();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f9474n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C0095e f9475o = new f();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private C0095e f9476p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private f f9477q = new f();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private f f9478r = new f();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private i f9479s = new i();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private j f9481u = j.single;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f9484x = 4;
    public float C = 1.0f;
    private boolean H = true;
    private boolean I = false;
    boolean J = true;

    public static class a extends d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static float[] f9487e = new float[4];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f9488c = {1.0f, 1.0f, 1.0f};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float[] f9489d = {0.0f};

        public a() {
            this.f9492b = true;
        }

        @Override // o.e.d
        public void a(BufferedReader bufferedReader) {
            super.a(bufferedReader);
            if (!this.f9491a) {
                return;
            }
            this.f9488c = new float[e.h(bufferedReader, "colorsCount")];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                float[] fArr = this.f9488c;
                if (i8 >= fArr.length) {
                    break;
                }
                fArr[i8] = e.g(bufferedReader, "colors" + i8);
                i8++;
            }
            this.f9489d = new float[e.h(bufferedReader, "timelineCount")];
            while (true) {
                float[] fArr2 = this.f9489d;
                if (i7 >= fArr2.length) {
                    return;
                }
                fArr2[i7] = e.g(bufferedReader, "timeline" + i7);
                i7++;
            }
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f9490j;

        @Override // o.e.f, o.e.C0095e, o.e.d
        public void a(BufferedReader bufferedReader) throws IOException {
            super.a(bufferedReader);
            if (bufferedReader.markSupported()) {
                bufferedReader.mark(100);
            }
            String line = bufferedReader.readLine();
            if (line == null) {
                throw new IOException("Missing value: independent");
            }
            if (line.contains("independent")) {
                this.f9490j = Boolean.parseBoolean(e.j(line));
            } else if (bufferedReader.markSupported()) {
                bufferedReader.reset();
            } else {
                f.f.f7817a.f("ParticleEmitter", "The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.");
                throw new IOException("The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.");
            }
        }
    }

    public static class c extends o.h {
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f9491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f9492b;

        public void a(BufferedReader bufferedReader) {
            if (this.f9492b) {
                this.f9491a = true;
            } else {
                this.f9491a = e.e(bufferedReader, "active");
            }
        }

        public void b(boolean z7) {
            this.f9491a = z7;
        }

        public void c(boolean z7) {
            this.f9492b = z7;
        }
    }

    /* JADX INFO: renamed from: o.e$e, reason: collision with other inner class name */
    public static class C0095e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f9493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f9494d;

        @Override // o.e.d
        public void a(BufferedReader bufferedReader) {
            super.a(bufferedReader);
            if (this.f9491a) {
                this.f9493c = e.g(bufferedReader, "lowMin");
                this.f9494d = e.g(bufferedReader, "lowMax");
            }
        }
    }

    public static class f extends C0095e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float[] f9495e = {1.0f};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f9496f = {0.0f};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f9497g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f9498h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f9499i;

        @Override // o.e.C0095e, o.e.d
        public void a(BufferedReader bufferedReader) {
            super.a(bufferedReader);
            if (!this.f9491a) {
                return;
            }
            this.f9497g = e.g(bufferedReader, "highMin");
            this.f9498h = e.g(bufferedReader, "highMax");
            this.f9499i = e.e(bufferedReader, "relative");
            this.f9495e = new float[e.h(bufferedReader, "scalingCount")];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                float[] fArr = this.f9495e;
                if (i8 >= fArr.length) {
                    break;
                }
                fArr[i8] = e.g(bufferedReader, "scaling" + i8);
                i8++;
            }
            this.f9496f = new float[e.h(bufferedReader, "timelineCount")];
            while (true) {
                float[] fArr2 = this.f9496f;
                if (i7 >= fArr2.length) {
                    return;
                }
                fArr2[i7] = e.g(bufferedReader, "timeline" + i7);
                i7++;
            }
        }
    }

    public enum g {
        both,
        top,
        bottom
    }

    public enum h {
        point,
        line,
        square,
        ellipse
    }

    public static class i extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f9510d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        h f9509c = h.point;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g f9511e = g.both;

        @Override // o.e.d
        public void a(BufferedReader bufferedReader) {
            super.a(bufferedReader);
            if (this.f9491a) {
                h hVarValueOf = h.valueOf(e.i(bufferedReader, "shape"));
                this.f9509c = hVarValueOf;
                if (hVarValueOf == h.ellipse) {
                    this.f9510d = e.e(bufferedReader, "edges");
                    this.f9511e = g.valueOf(e.i(bufferedReader, "side"));
                }
            }
        }
    }

    public enum j {
        single,
        random,
        animated
    }

    public e(BufferedReader bufferedReader) throws IOException {
        c();
        d(bufferedReader);
    }

    private void c() {
        this.f9480t = new f0.a();
        this.f9486z = new f0.a();
        this.f9463c.c(true);
        this.f9465e.c(true);
        this.f9464d.c(true);
        this.f9466f.c(true);
        this.f9473m.c(true);
        this.f9479s.c(true);
        this.f9477q.c(true);
        this.f9478r.c(true);
    }

    static boolean e(BufferedReader bufferedReader, String str) {
        return Boolean.parseBoolean(i(bufferedReader, str));
    }

    static boolean f(String str) {
        return Boolean.parseBoolean(j(str));
    }

    static float g(BufferedReader bufferedReader, String str) {
        return Float.parseFloat(i(bufferedReader, str));
    }

    static int h(BufferedReader bufferedReader, String str) {
        return Integer.parseInt(i(bufferedReader, str));
    }

    static String i(BufferedReader bufferedReader, String str) throws IOException {
        String line = bufferedReader.readLine();
        if (line != null) {
            return j(line);
        }
        throw new IOException("Missing value: " + str);
    }

    static String j(String str) {
        return str.substring(str.indexOf(":") + 1).trim();
    }

    public f0.a a() {
        return this.f9486z;
    }

    public f0.a b() {
        return this.f9480t;
    }

    public void d(BufferedReader bufferedReader) throws IOException {
        try {
            this.f9485y = i(bufferedReader, "name");
            bufferedReader.readLine();
            this.f9461a.a(bufferedReader);
            bufferedReader.readLine();
            this.f9463c.a(bufferedReader);
            bufferedReader.readLine();
            m(h(bufferedReader, "minParticleCount"));
            l(h(bufferedReader, "maxParticleCount"));
            bufferedReader.readLine();
            this.f9465e.a(bufferedReader);
            bufferedReader.readLine();
            this.f9464d.a(bufferedReader);
            bufferedReader.readLine();
            this.f9462b.a(bufferedReader);
            bufferedReader.readLine();
            this.f9475o.a(bufferedReader);
            bufferedReader.readLine();
            this.f9476p.a(bufferedReader);
            bufferedReader.readLine();
            this.f9479s.a(bufferedReader);
            bufferedReader.readLine();
            this.f9477q.a(bufferedReader);
            bufferedReader.readLine();
            this.f9478r.a(bufferedReader);
            if (bufferedReader.readLine().trim().equals("- Scale -")) {
                this.f9466f.a(bufferedReader);
                this.f9467g.b(false);
            } else {
                this.f9466f.a(bufferedReader);
                bufferedReader.readLine();
                this.f9467g.a(bufferedReader);
            }
            bufferedReader.readLine();
            this.f9469i.a(bufferedReader);
            bufferedReader.readLine();
            this.f9470j.a(bufferedReader);
            bufferedReader.readLine();
            this.f9468h.a(bufferedReader);
            bufferedReader.readLine();
            this.f9471k.a(bufferedReader);
            bufferedReader.readLine();
            this.f9472l.a(bufferedReader);
            bufferedReader.readLine();
            this.f9474n.a(bufferedReader);
            bufferedReader.readLine();
            this.f9473m.a(bufferedReader);
            bufferedReader.readLine();
            this.D = e(bufferedReader, "attached");
            this.E = e(bufferedReader, "continuous");
            this.F = e(bufferedReader, "aligned");
            this.H = e(bufferedReader, "additive");
            this.G = e(bufferedReader, "behind");
            String line = bufferedReader.readLine();
            if (line.startsWith("premultipliedAlpha")) {
                this.I = f(line);
                line = bufferedReader.readLine();
            }
            if (line.startsWith("spriteMode")) {
                this.f9481u = j.valueOf(j(line));
                bufferedReader.readLine();
            }
            f0.a aVar = new f0.a();
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 == null || line2.isEmpty()) {
                    break;
                } else {
                    aVar.a(line2);
                }
            }
            k(aVar);
        } catch (RuntimeException e8) {
            if (this.f9485y == null) {
                throw e8;
            }
            throw new RuntimeException("Error parsing emitter: " + this.f9485y, e8);
        }
    }

    public void k(f0.a aVar) {
        this.f9486z = aVar;
    }

    public void l(int i7) {
        this.f9484x = i7;
        this.B = new boolean[i7];
        this.A = 0;
        this.f9482v = new c[i7];
    }

    public void m(int i7) {
        this.f9483w = i7;
    }

    public void n(f0.a aVar) {
        this.f9480t = aVar;
        if (aVar.f7834b == 0) {
            return;
        }
        c[] cVarArr = this.f9482v;
        if (cVarArr.length > 0) {
            c cVar = cVarArr[0];
        }
    }
}
