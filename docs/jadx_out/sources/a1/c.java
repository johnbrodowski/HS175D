package a1;

import a1.g;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import l0.m;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f84c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f85d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f86e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f87f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f90i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f91j;

    static class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p0.d f92a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g f93b;

        public a(p0.d dVar, g gVar) {
            this.f92a = dVar;
            this.f93b = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, k0.a aVar, p0.d dVar, m mVar, int i7, int i8, Bitmap bitmap) {
        this(new a(dVar, new g(i0.c.b(context), aVar, i7, i8, mVar, bitmap)));
    }

    private Rect c() {
        if (this.f91j == null) {
            this.f91j = new Rect();
        }
        return this.f91j;
    }

    private Paint g() {
        if (this.f90i == null) {
            this.f90i = new Paint(2);
        }
        return this.f90i;
    }

    private void j() {
        this.f87f = 0;
    }

    private void l() {
        j1.h.a(!this.f85d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f82a.f93b.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f83b) {
                return;
            }
            this.f83b = true;
            this.f82a.f93b.r(this);
            invalidateSelf();
        }
    }

    private void m() {
        this.f83b = false;
        this.f82a.f93b.s(this);
    }

    @Override // a1.g.b
    public void a() {
        if (getCallback() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (f() == e() - 1) {
            this.f87f++;
        }
        int i7 = this.f88g;
        if (i7 == -1 || this.f87f < i7) {
            return;
        }
        stop();
    }

    public ByteBuffer b() {
        return this.f82a.f93b.b();
    }

    public Bitmap d() {
        return this.f82a.f93b.e();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f85d) {
            return;
        }
        if (this.f89h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), c());
            this.f89h = false;
        }
        canvas.drawBitmap(this.f82a.f93b.c(), (Rect) null, c(), g());
    }

    public int e() {
        return this.f82a.f93b.f();
    }

    public int f() {
        return this.f82a.f93b.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f82a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f82a.f93b.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f82a.f93b.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int h() {
        return this.f82a.f93b.j();
    }

    public void i() {
        this.f85d = true;
        this.f82a.f93b.a();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f83b;
    }

    public void k(m mVar, Bitmap bitmap) {
        this.f82a.f93b.o(mVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f89h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        g().setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        g().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        j1.h.a(!this.f85d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f86e = z7;
        if (!z7) {
            m();
        } else if (this.f84c) {
            l();
        }
        return super.setVisible(z7, z8);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f84c = true;
        j();
        if (this.f86e) {
            l();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f84c = false;
        m();
    }

    c(a aVar) {
        this.f86e = true;
        this.f88g = -1;
        this.f82a = (a) j1.h.d(aVar);
    }
}
