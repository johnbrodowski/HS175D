package k4;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.f;
import java.util.ArrayList;
import java.util.List;
import t4.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f.a {
    private static final int K = Color.argb(255, 255, 0, 0);
    private static final int L = Color.argb(25, 255, 0, 0);
    protected double A;
    protected double B;
    protected double C;
    protected double D;
    protected double E;
    protected double F;
    protected com.hy.syma.helper.f H;
    protected Context I;
    protected d J;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ConstraintLayout f8781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ConstraintLayout f8782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ConstraintLayout f8783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8785j;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected ConstraintLayout.LayoutParams f8796u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected ConstraintLayout.LayoutParams f8797v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected double f8800y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected double f8801z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8776a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8777b = "MainMapModule";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f8778c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f8779d = R$drawable.dianbg;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f8780e = R$drawable.home_img;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f8786k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f8787l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f8788m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f8789n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f8790o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f8791p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f8792q = 800;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f8793r = 120;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f8794s = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected List f8795t = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected float f8798w = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected float f8799x = 0.0f;
    protected int G = 50;

    public b(Context context, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3) {
        this.f8784i = true;
        this.f8785j = true;
        this.I = context;
        this.f8781f = constraintLayout;
        this.f8782g = constraintLayout3;
        this.f8783h = constraintLayout2;
        this.f8784i = false;
        this.J = new a(context, R$drawable.dianbg, R$drawable.home_img);
        f();
        constraintLayout.addView(this.J.i());
        this.f8796u = (ConstraintLayout.LayoutParams) constraintLayout.getLayoutParams();
        this.f8797v = (ConstraintLayout.LayoutParams) constraintLayout3.getLayoutParams();
        this.f8785j = true;
        q(true);
        this.J.t(this.f8800y, this.f8801z);
        if (g()) {
            com.hy.syma.helper.f fVarB = com.hy.syma.helper.f.b(context);
            this.H = fVarB;
            if (fVarB.c() != 0.0d && this.H.d() != 0.0d) {
                m(this.H.a(), this.H.c(), this.H.d());
            }
            this.H.f(this);
        }
    }

    public void b() {
        this.f8784i = false;
        d dVar = this.J;
        if (dVar != null) {
            this.f8781f.removeView(dVar.i());
            dVar.n();
        }
        this.J = new a(this.I, R$drawable.dianbg, R$drawable.home_img);
        f();
        this.J.m(null);
        this.J.p();
        this.f8781f.addView(this.J.i());
        q(this.f8785j);
        n(this.A, this.B, true);
        o();
    }

    public boolean c() {
        return f2.d.a(this.I) == 0;
    }

    public void d() {
        this.f8795t.clear();
        this.J.f(true);
        this.A = 0.0d;
        this.B = 0.0d;
    }

    public Point e() {
        return this.J.g(this.A, this.B);
    }

    public abstract void f();

    protected abstract boolean g();

    public void h(Bundle bundle) {
        this.J.m(bundle);
    }

    public void i() {
        this.J.n();
    }

    public void j() {
        this.J.o();
    }

    public void k() {
        this.J.p();
    }

    public void l(Bundle bundle) {
        this.J.q(bundle);
    }

    @Override // com.hy.syma.helper.f.a
    public abstract void m(double d8, double d9, double d10);

    public void n(double d8, double d9, boolean z7) {
        if (d8 == 0.0d && d9 == 0.0d) {
            return;
        }
        if (!z7) {
            this.C = d8;
            this.D = d9;
        }
        if (z7 || !k.b(d8, d9)) {
            this.A = d8;
            this.B = d9;
        } else {
            double[] dArrB = this.J.b(d8, d9);
            this.A = dArrB[0];
            this.B = dArrB[1];
        }
        p();
    }

    protected void o() {
        this.J.s(this.E, this.F, this.f8800y, this.f8801z, this.f8794s);
    }

    protected abstract void p();

    protected void q(boolean z7) {
        if (z7) {
            this.f8781f.bringToFront();
            this.f8783h.bringToFront();
        } else {
            this.f8782g.bringToFront();
            this.f8783h.bringToFront();
        }
    }

    protected void r(boolean z7) {
        this.J.u(z7);
    }

    public void s(double d8, double d9, boolean z7) {
        if (d8 == 0.0d && d9 == 0.0d) {
            return;
        }
        if (k.b(d8, d9)) {
            double[] dArrB = this.J.b(d8, d9);
            this.E = dArrB[0];
            this.F = dArrB[1];
        } else {
            this.E = d8;
            this.F = d9;
        }
        o();
    }

    public void a() {
    }
}
