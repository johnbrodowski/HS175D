package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.circularreveal.c;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1832j = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f1834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f1835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f1836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f1837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.e f1838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1841i;

    public interface a {
        void b(Canvas canvas);

        boolean d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f1833a = aVar;
        View view = (View) aVar;
        this.f1834b = view;
        view.setWillNotDraw(false);
        this.f1835c = new Path();
        this.f1836d = new Paint(7);
        Paint paint = new Paint(1);
        this.f1837e = paint;
        paint.setColor(0);
    }

    private void d(Canvas canvas) {
        if (o()) {
            Rect bounds = this.f1839g.getBounds();
            float fWidth = this.f1838f.f1846a - (bounds.width() / 2.0f);
            float fHeight = this.f1838f.f1847b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f1839g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    private float g(c.e eVar) {
        return q2.a.b(eVar.f1846a, eVar.f1847b, 0.0f, 0.0f, this.f1834b.getWidth(), this.f1834b.getHeight());
    }

    private void i() {
        if (f1832j == 1) {
            this.f1835c.rewind();
            c.e eVar = this.f1838f;
            if (eVar != null) {
                this.f1835c.addCircle(eVar.f1846a, eVar.f1847b, eVar.f1848c, Path.Direction.CW);
            }
        }
        this.f1834b.invalidate();
    }

    private boolean n() {
        c.e eVar = this.f1838f;
        boolean z7 = eVar == null || eVar.a();
        return f1832j == 0 ? !z7 && this.f1841i : !z7;
    }

    private boolean o() {
        return (this.f1840h || this.f1839g == null || this.f1838f == null) ? false : true;
    }

    private boolean p() {
        return (this.f1840h || Color.alpha(this.f1837e.getColor()) == 0) ? false : true;
    }

    public void a() {
        if (f1832j == 0) {
            this.f1840h = true;
            this.f1841i = false;
            this.f1834b.buildDrawingCache();
            Bitmap drawingCache = this.f1834b.getDrawingCache();
            if (drawingCache == null && this.f1834b.getWidth() != 0 && this.f1834b.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f1834b.getWidth(), this.f1834b.getHeight(), Bitmap.Config.ARGB_8888);
                this.f1834b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f1836d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f1840h = false;
            this.f1841i = true;
        }
    }

    public void b() {
        if (f1832j == 0) {
            this.f1841i = false;
            this.f1834b.destroyDrawingCache();
            this.f1836d.setShader(null);
            this.f1834b.invalidate();
        }
    }

    public void c(Canvas canvas) {
        if (n()) {
            int i7 = f1832j;
            if (i7 == 0) {
                c.e eVar = this.f1838f;
                canvas.drawCircle(eVar.f1846a, eVar.f1847b, eVar.f1848c, this.f1836d);
                if (p()) {
                    c.e eVar2 = this.f1838f;
                    canvas.drawCircle(eVar2.f1846a, eVar2.f1847b, eVar2.f1848c, this.f1837e);
                }
            } else if (i7 == 1) {
                int iSave = canvas.save();
                canvas.clipPath(this.f1835c);
                this.f1833a.b(canvas);
                if (p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f1834b.getWidth(), this.f1834b.getHeight(), this.f1837e);
                }
                canvas.restoreToCount(iSave);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("Unsupported strategy " + i7);
                }
                this.f1833a.b(canvas);
                if (p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f1834b.getWidth(), this.f1834b.getHeight(), this.f1837e);
                }
            }
        } else {
            this.f1833a.b(canvas);
            if (p()) {
                canvas.drawRect(0.0f, 0.0f, this.f1834b.getWidth(), this.f1834b.getHeight(), this.f1837e);
            }
        }
        d(canvas);
    }

    public Drawable e() {
        return this.f1839g;
    }

    public int f() {
        return this.f1837e.getColor();
    }

    public c.e h() {
        c.e eVar = this.f1838f;
        if (eVar == null) {
            return null;
        }
        c.e eVar2 = new c.e(eVar);
        if (eVar2.a()) {
            eVar2.f1848c = g(eVar2);
        }
        return eVar2;
    }

    public boolean j() {
        return this.f1833a.d() && !n();
    }

    public void k(Drawable drawable) {
        this.f1839g = drawable;
        this.f1834b.invalidate();
    }

    public void l(int i7) {
        this.f1837e.setColor(i7);
        this.f1834b.invalidate();
    }

    public void m(c.e eVar) {
        if (eVar == null) {
            this.f1838f = null;
        } else {
            c.e eVar2 = this.f1838f;
            if (eVar2 == null) {
                this.f1838f = new c.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (q2.a.c(eVar.f1848c, g(eVar), 1.0E-4f)) {
                this.f1838f.f1848c = Float.MAX_VALUE;
            }
        }
        i();
    }
}
