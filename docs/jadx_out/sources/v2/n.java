package v2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o[] f12423a = new o[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f12424b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f12425c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f12426d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f12427e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f12428f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f12429g = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f12430h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f12431i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f12432j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f12433k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f12434l = true;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f12435a = new n();
    }

    public interface b {
        void a(o oVar, Matrix matrix, int i7);

        void b(o oVar, Matrix matrix, int i7);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f12436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f12437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f12438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f12439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f12440e;

        c(m mVar, float f7, RectF rectF, b bVar, Path path) {
            this.f12439d = bVar;
            this.f12436a = mVar;
            this.f12440e = f7;
            this.f12438c = rectF;
            this.f12437b = path;
        }
    }

    public n() {
        for (int i7 = 0; i7 < 4; i7++) {
            this.f12423a[i7] = new o();
            this.f12424b[i7] = new Matrix();
            this.f12425c[i7] = new Matrix();
        }
    }

    private float a(int i7) {
        return (i7 + 1) * 90;
    }

    private void b(c cVar, int i7) {
        this.f12430h[0] = this.f12423a[i7].k();
        this.f12430h[1] = this.f12423a[i7].l();
        this.f12424b[i7].mapPoints(this.f12430h);
        if (i7 == 0) {
            Path path = cVar.f12437b;
            float[] fArr = this.f12430h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f12437b;
            float[] fArr2 = this.f12430h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f12423a[i7].d(this.f12424b[i7], cVar.f12437b);
        b bVar = cVar.f12439d;
        if (bVar != null) {
            bVar.a(this.f12423a[i7], this.f12424b[i7], i7);
        }
    }

    private void c(c cVar, int i7) {
        int i8 = (i7 + 1) % 4;
        this.f12430h[0] = this.f12423a[i7].i();
        this.f12430h[1] = this.f12423a[i7].j();
        this.f12424b[i7].mapPoints(this.f12430h);
        this.f12431i[0] = this.f12423a[i8].k();
        this.f12431i[1] = this.f12423a[i8].l();
        this.f12424b[i8].mapPoints(this.f12431i);
        float f7 = this.f12430h[0];
        float[] fArr = this.f12431i;
        float fMax = Math.max(((float) Math.hypot(f7 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f12438c, i7);
        this.f12429g.n(0.0f, 0.0f);
        f fVarJ = j(i7, cVar.f12436a);
        fVarJ.b(fMax, fI, cVar.f12440e, this.f12429g);
        this.f12432j.reset();
        this.f12429g.d(this.f12425c[i7], this.f12432j);
        if (this.f12434l && (fVarJ.a() || l(this.f12432j, i7) || l(this.f12432j, i8))) {
            Path path = this.f12432j;
            path.op(path, this.f12428f, Path.Op.DIFFERENCE);
            this.f12430h[0] = this.f12429g.k();
            this.f12430h[1] = this.f12429g.l();
            this.f12425c[i7].mapPoints(this.f12430h);
            Path path2 = this.f12427e;
            float[] fArr2 = this.f12430h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f12429g.d(this.f12425c[i7], this.f12427e);
        } else {
            this.f12429g.d(this.f12425c[i7], cVar.f12437b);
        }
        b bVar = cVar.f12439d;
        if (bVar != null) {
            bVar.b(this.f12429g, this.f12425c[i7], i7);
        }
    }

    private void f(int i7, RectF rectF, PointF pointF) {
        if (i7 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i7 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i7 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private v2.c g(int i7, m mVar) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? mVar.t() : mVar.r() : mVar.j() : mVar.l();
    }

    private d h(int i7, m mVar) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? mVar.s() : mVar.q() : mVar.i() : mVar.k();
    }

    private float i(RectF rectF, int i7) {
        float[] fArr = this.f12430h;
        o oVar = this.f12423a[i7];
        fArr[0] = oVar.f12443c;
        fArr[1] = oVar.f12444d;
        this.f12424b[i7].mapPoints(fArr);
        return (i7 == 1 || i7 == 3) ? Math.abs(rectF.centerX() - this.f12430h[0]) : Math.abs(rectF.centerY() - this.f12430h[1]);
    }

    private f j(int i7, m mVar) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? mVar.o() : mVar.p() : mVar.n() : mVar.h();
    }

    public static n k() {
        return a.f12435a;
    }

    private boolean l(Path path, int i7) {
        this.f12433k.reset();
        this.f12423a[i7].d(this.f12424b[i7], this.f12433k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f12433k.computeBounds(rectF, true);
        path.op(this.f12433k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(c cVar, int i7) {
        h(i7, cVar.f12436a).b(this.f12423a[i7], 90.0f, cVar.f12440e, cVar.f12438c, g(i7, cVar.f12436a));
        float fA = a(i7);
        this.f12424b[i7].reset();
        f(i7, cVar.f12438c, this.f12426d);
        Matrix matrix = this.f12424b[i7];
        PointF pointF = this.f12426d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f12424b[i7].preRotate(fA);
    }

    private void n(int i7) {
        this.f12430h[0] = this.f12423a[i7].i();
        this.f12430h[1] = this.f12423a[i7].j();
        this.f12424b[i7].mapPoints(this.f12430h);
        float fA = a(i7);
        this.f12425c[i7].reset();
        Matrix matrix = this.f12425c[i7];
        float[] fArr = this.f12430h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f12425c[i7].preRotate(fA);
    }

    public void d(m mVar, float f7, RectF rectF, Path path) {
        e(mVar, f7, rectF, null, path);
    }

    public void e(m mVar, float f7, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f12427e.rewind();
        this.f12428f.rewind();
        this.f12428f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(mVar, f7, rectF, bVar, path);
        for (int i7 = 0; i7 < 4; i7++) {
            m(cVar, i7);
            n(i7);
        }
        for (int i8 = 0; i8 < 4; i8++) {
            b(cVar, i8);
            c(cVar, i8);
        }
        path.close();
        this.f12427e.close();
        if (this.f12427e.isEmpty()) {
            return;
        }
        path.op(this.f12427e, Path.Op.UNION);
    }
}
