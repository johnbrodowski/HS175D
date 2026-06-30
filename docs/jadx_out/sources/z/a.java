package z;

import f.h;
import f0.j0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f13229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f13230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f13231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f13232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f13233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f13234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f13235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f13236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a0.h f13237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a0.h f13238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a0.h f13239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a0.h f13240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final j0 f13241m;

    /* JADX INFO: renamed from: z.a$a, reason: collision with other inner class name */
    class C0168a extends j0 {
        C0168a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f13235g) {
                return;
            }
            c cVar = aVar.f13229a;
            a0.h hVar = aVar.f13237i;
            aVar.f13235g = cVar.a(hVar.f55a, hVar.f56b);
        }
    }

    public static class b implements c {
    }

    public interface c {
        boolean a(float f7, float f8);
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13243a = 10;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[] f13244b = new float[10];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float[] f13245c = new float[10];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long[] f13246d = new long[10];

        d() {
        }
    }

    public a(c cVar) {
        this(20.0f, 0.4f, 1.1f, 0.15f, cVar);
    }

    public a(float f7, float f8, float f9, float f10, c cVar) {
        this(f7, f7, f8, f9, f10, cVar);
    }

    public a(float f7, float f8, float f9, float f10, float f11, c cVar) {
        this.f13236h = new d();
        this.f13237i = new a0.h();
        this.f13238j = new a0.h();
        this.f13239k = new a0.h();
        this.f13240l = new a0.h();
        this.f13241m = new C0168a();
        if (cVar != null) {
            this.f13230b = f7;
            this.f13231c = f8;
            this.f13232d = (long) (f9 * 1.0E9f);
            this.f13233e = f10;
            this.f13234f = (long) (f11 * 1.0E9f);
            this.f13229a = cVar;
            return;
        }
        throw new IllegalArgumentException("listener cannot be null.");
    }
}
