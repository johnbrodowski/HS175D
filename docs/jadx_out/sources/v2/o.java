package v2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f12447g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f12448h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12449i;

    class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f12450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f12451c;

        a(List list, Matrix matrix) {
            this.f12450b = list;
            this.f12451c = matrix;
        }

        @Override // v2.o.g
        public void a(Matrix matrix, u2.a aVar, int i7, Canvas canvas) {
            Iterator it = this.f12450b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f12451c, aVar, i7, canvas);
            }
        }
    }

    static class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f12453b;

        public b(d dVar) {
            this.f12453b = dVar;
        }

        @Override // v2.o.g
        public void a(Matrix matrix, u2.a aVar, int i7, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f12453b.k(), this.f12453b.o(), this.f12453b.l(), this.f12453b.j()), i7, this.f12453b.m(), this.f12453b.n());
        }
    }

    static class c extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f12454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f12455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f12456d;

        public c(e eVar, float f7, float f8) {
            this.f12454b = eVar;
            this.f12455c = f7;
            this.f12456d = f8;
        }

        @Override // v2.o.g
        public void a(Matrix matrix, u2.a aVar, int i7, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f12454b.f12465c - this.f12456d, this.f12454b.f12464b - this.f12455c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f12455c, this.f12456d);
            matrix2.preRotate(c());
            aVar.b(canvas, matrix2, rectF, i7);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f12454b.f12465c - this.f12456d) / (this.f12454b.f12464b - this.f12455c)));
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f12457h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f12458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f12461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f12462f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f12463g;

        public d(float f7, float f8, float f9, float f10) {
            q(f7);
            u(f8);
            r(f9);
            p(f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f12461e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f12458b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f12460d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f12462f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f12463g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f12459c;
        }

        private void p(float f7) {
            this.f12461e = f7;
        }

        private void q(float f7) {
            this.f12458b = f7;
        }

        private void r(float f7) {
            this.f12460d = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f7) {
            this.f12462f = f7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f7) {
            this.f12463g = f7;
        }

        private void u(float f7) {
            this.f12459c = f7;
        }

        @Override // v2.o.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f12466a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f12457h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f12464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f12465c;

        @Override // v2.o.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f12466a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f12464b, this.f12465c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f12466a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Matrix f12467a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, u2.a aVar, int i7, Canvas canvas);

        public final void b(u2.a aVar, int i7, Canvas canvas) {
            a(f12467a, aVar, i7, canvas);
        }
    }

    public o() {
        n(0.0f, 0.0f);
    }

    private void b(float f7) {
        if (g() == f7) {
            return;
        }
        float fG = ((f7 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f12448h.add(new b(dVar));
        p(f7);
    }

    private void c(g gVar, float f7, float f8) {
        b(f7);
        this.f12448h.add(gVar);
        p(f8);
    }

    private float g() {
        return this.f12445e;
    }

    private float h() {
        return this.f12446f;
    }

    private void p(float f7) {
        this.f12445e = f7;
    }

    private void q(float f7) {
        this.f12446f = f7;
    }

    private void r(float f7) {
        this.f12443c = f7;
    }

    private void s(float f7) {
        this.f12444d = f7;
    }

    private void t(float f7) {
        this.f12441a = f7;
    }

    private void u(float f7) {
        this.f12442b = f7;
    }

    public void a(float f7, float f8, float f9, float f10, float f11, float f12) {
        d dVar = new d(f7, f8, f9, f10);
        dVar.s(f11);
        dVar.t(f12);
        this.f12447g.add(dVar);
        b bVar = new b(dVar);
        float f13 = f11 + f12;
        boolean z7 = f12 < 0.0f;
        if (z7) {
            f11 = (f11 + 180.0f) % 360.0f;
        }
        c(bVar, f11, z7 ? (180.0f + f13) % 360.0f : f13);
        double d8 = f13;
        r(((f7 + f9) * 0.5f) + (((f9 - f7) / 2.0f) * ((float) Math.cos(Math.toRadians(d8)))));
        s(((f8 + f10) * 0.5f) + (((f10 - f8) / 2.0f) * ((float) Math.sin(Math.toRadians(d8)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f12447g.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((f) this.f12447g.get(i7)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f12449i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f12448h), new Matrix(matrix));
    }

    float i() {
        return this.f12443c;
    }

    float j() {
        return this.f12444d;
    }

    float k() {
        return this.f12441a;
    }

    float l() {
        return this.f12442b;
    }

    public void m(float f7, float f8) {
        e eVar = new e();
        eVar.f12464b = f7;
        eVar.f12465c = f8;
        this.f12447g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f7);
        s(f8);
    }

    public void n(float f7, float f8) {
        o(f7, f8, 270.0f, 0.0f);
    }

    public void o(float f7, float f8, float f9, float f10) {
        t(f7);
        u(f8);
        r(f7);
        s(f8);
        p(f9);
        q((f9 + f10) % 360.0f);
        this.f12447g.clear();
        this.f12448h.clear();
        this.f12449i = false;
    }
}
