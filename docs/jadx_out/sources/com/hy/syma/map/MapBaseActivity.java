package com.hy.syma.map;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.f;
import com.hy.syma.model.q;
import java.util.ArrayList;
import java.util.List;
import org.libsdl.app.SDLActivity;
import t4.d0;
import t4.k;
import t4.n;
import t4.s;
import t4.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class MapBaseActivity extends SDLActivity implements f.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static boolean f5897b0 = true;
    public ConstraintLayout.LayoutParams A;
    public ConstraintLayout.LayoutParams B;
    public g3.a E;
    public double F;
    public double G;
    public double H;
    public double I;
    public double K;
    public double L;
    public double M;
    public double N;
    public double O;
    public double P;
    public double Q;
    public double R;
    public TextView S;
    public ImageView T;
    public com.hy.syma.helper.f V;
    public k4.d W;
    private k4.e Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RefreshRadiusBroadCastReceiver f5899a0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ConstraintLayout f5903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConstraintLayout f5904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ConstraintLayout f5905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConstraintLayout f5906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConstraintLayout f5907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f5908j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5913o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5898a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5900b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5901c = R$drawable.dianbg;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5902d = R$drawable.home_img;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f5909k = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5914p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5915q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5916r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5917s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5918t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5919u = 5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5920v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5921w = 30;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5922x = 30;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5923y = 300;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public List f5924z = new ArrayList();
    public float C = 0.0f;
    public float D = 0.0f;
    public int J = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
    public int U = 50;
    public boolean X = false;

    public class RefreshRadiusBroadCastReceiver extends BroadcastReceiver {
        public RefreshRadiusBroadCastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.w("fragment", "RefreshRadiusBroadCastReceiver onReceive " + action);
            if ("com.hy.syma.RefreshRadiusBroadCastReceiver".equals(action)) {
                MapBaseActivity mapBaseActivity = MapBaseActivity.this;
                mapBaseActivity.f5921w = intent.getIntExtra("def_maxRadius", mapBaseActivity.f5921w);
                MapBaseActivity.this.s0();
            }
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f5926a;

        a(ArrayList arrayList) {
            this.f5926a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i7 = 1; i7 < this.f5926a.size(); i7++) {
                w wVar = (w) this.f5926a.get(i7);
                w wVar2 = (w) this.f5926a.get(i7 - 1);
                MapBaseActivity.this.W.d(wVar2.f10965a, wVar2.f10966b, wVar.f10965a, wVar.f10966b);
            }
        }
    }

    class b implements k4.f {
        b() {
        }

        @Override // k4.f
        public void a() {
            Log.i("MapActivity", "onMapReady");
            MapBaseActivity.this.y0(!MapBaseActivity.f5897b0);
            MapBaseActivity.this.s0();
            MapBaseActivity mapBaseActivity = MapBaseActivity.this;
            mapBaseActivity.W.t(mapBaseActivity.F, mapBaseActivity.G);
        }

        @Override // k4.f
        public void b(double d8, double d9) {
            MapBaseActivity.this.D0();
            MapBaseActivity.this.F0(d8, d9);
        }

        @Override // k4.f
        public void c(double d8, double d9) {
            if (MapBaseActivity.f5897b0) {
                MapBaseActivity.this.B0();
                return;
            }
            MapBaseActivity mapBaseActivity = MapBaseActivity.this;
            if (mapBaseActivity.f5915q || mapBaseActivity.f5916r) {
                if (mapBaseActivity.f5924z.size() == 10) {
                    d0.e(MapBaseActivity.this, R.string.waypaint_cant_add);
                    MapBaseActivity mapBaseActivity2 = MapBaseActivity.this;
                    mapBaseActivity2.f5915q = false;
                    g3.a aVar = mapBaseActivity2.E;
                    if (aVar != null) {
                        aVar.o();
                        return;
                    }
                    return;
                }
                MapBaseActivity mapBaseActivity3 = MapBaseActivity.this;
                if (mapBaseActivity3.f5916r) {
                    mapBaseActivity3.c0();
                }
                MapBaseActivity.this.t0(false);
                MapBaseActivity mapBaseActivity4 = MapBaseActivity.this;
                float fA = n.a(mapBaseActivity4.F, mapBaseActivity4.G, d8, d9);
                MapBaseActivity mapBaseActivity5 = MapBaseActivity.this;
                if (fA <= mapBaseActivity5.f5921w) {
                    k4.d dVar = mapBaseActivity5.W;
                    dVar.c(d8, d9, mapBaseActivity5.K, mapBaseActivity5.L, mapBaseActivity5.j0(dVar.j()));
                    MapBaseActivity mapBaseActivity6 = MapBaseActivity.this;
                    mapBaseActivity6.f5924z.add(new q(d8, d9, mapBaseActivity6.f5918t, mapBaseActivity6.f5919u, mapBaseActivity6.f5920v));
                } else {
                    d0.e(mapBaseActivity5, R.string.route_exceeds_max_distance);
                }
                MapBaseActivity.this.f5916r = false;
            }
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Integer num = (Integer) valueAnimator.getAnimatedValue();
            MapBaseActivity mapBaseActivity = MapBaseActivity.this;
            ConstraintLayout.LayoutParams layoutParams = mapBaseActivity.B;
            int iIntValue = ((mapBaseActivity.f5910l - mapBaseActivity.f5912n) * num.intValue()) / 100;
            MapBaseActivity mapBaseActivity2 = MapBaseActivity.this;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = iIntValue + mapBaseActivity2.f5912n;
            ConstraintLayout.LayoutParams layoutParams2 = mapBaseActivity2.B;
            int iIntValue2 = ((mapBaseActivity2.f5911m - mapBaseActivity2.f5913o) * num.intValue()) / 100;
            MapBaseActivity mapBaseActivity3 = MapBaseActivity.this;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = iIntValue2 + mapBaseActivity3.f5913o;
            mapBaseActivity3.f5904f.setLayoutParams(mapBaseActivity3.B);
            Log.i("MapActivity", "getWindowManager5:" + MapBaseActivity.this.f5910l + "," + MapBaseActivity.this.f5911m + ": " + ((ViewGroup.MarginLayoutParams) MapBaseActivity.this.B).width + "," + ((ViewGroup.MarginLayoutParams) MapBaseActivity.this.B).height);
            FrameLayout frameLayout = MapBaseActivity.this.f5908j;
            ConstraintLayout.LayoutParams layoutParams3 = MapBaseActivity.this.B;
            frameLayout.setLayoutParams(new ConstraintLayout.LayoutParams(((ViewGroup.MarginLayoutParams) layoutParams3).width, ((ViewGroup.MarginLayoutParams) layoutParams3).height));
        }
    }

    class d implements Animator.AnimatorListener {
        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Integer num = (Integer) valueAnimator.getAnimatedValue();
            MapBaseActivity mapBaseActivity = MapBaseActivity.this;
            ConstraintLayout.LayoutParams layoutParams = mapBaseActivity.A;
            int iIntValue = ((mapBaseActivity.f5910l - mapBaseActivity.f5912n) * num.intValue()) / 100;
            MapBaseActivity mapBaseActivity2 = MapBaseActivity.this;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = iIntValue + mapBaseActivity2.f5912n;
            ConstraintLayout.LayoutParams layoutParams2 = mapBaseActivity2.A;
            int iIntValue2 = ((mapBaseActivity2.f5911m - mapBaseActivity2.f5913o) * num.intValue()) / 100;
            MapBaseActivity mapBaseActivity3 = MapBaseActivity.this;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = iIntValue2 + mapBaseActivity3.f5913o;
            mapBaseActivity3.f5903e.setLayoutParams(mapBaseActivity3.A);
        }
    }

    class f implements Animator.AnimatorListener {
        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public void A0(boolean z7) {
        this.X = z7;
    }

    public void B0() {
        if (!f5897b0 || s.a()) {
            return;
        }
        boolean z7 = !f5897b0;
        f5897b0 = z7;
        W(z7);
    }

    public void C0() {
        if (f5897b0 || s.a()) {
            return;
        }
        boolean z7 = !f5897b0;
        f5897b0 = z7;
        W(z7);
    }

    public abstract void D0();

    public void E0(double d8, double d9) {
        if (d8 == 0.0d && d9 == 0.0d) {
            return;
        }
        if (k.b(d8, d9)) {
            double[] dArrB = this.W.b(d8, d9);
            this.Q = dArrB[0];
            this.R = dArrB[1];
        } else {
            this.Q = d8;
            this.R = d9;
        }
        s0();
    }

    public abstract void F0(double d8, double d9);

    public void V(int i7) {
        k4.d dVar = this.W;
        if (dVar != null) {
            dVar.l(i7);
        }
    }

    public void W(boolean z7) {
        Log.d("MapActivity", "miniFlag:" + z7);
        y0(z7 ^ true);
        if (z7) {
            ImageView imageView = this.T;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            this.S.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = this.B;
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            this.f5912n = i7;
            int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            this.f5913o = i8;
            ConstraintLayout.LayoutParams layoutParams2 = this.A;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = i7;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i8;
            this.f5903e.setLayoutParams(layoutParams2);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new c());
            valueAnimatorOfInt.addListener(new d());
            valueAnimatorOfInt.start();
            this.f5915q = false;
            this.f5916r = false;
        } else {
            ImageView imageView2 = this.T;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            this.S.setVisibility(0);
            ConstraintLayout.LayoutParams layoutParams3 = this.A;
            int i9 = ((ViewGroup.MarginLayoutParams) layoutParams3).width;
            this.f5912n = i9;
            int i10 = ((ViewGroup.MarginLayoutParams) layoutParams3).height;
            this.f5913o = i10;
            ConstraintLayout.LayoutParams layoutParams4 = this.B;
            ((ViewGroup.MarginLayoutParams) layoutParams4).width = i9;
            ((ViewGroup.MarginLayoutParams) layoutParams4).height = i10;
            this.f5904f.setLayoutParams(layoutParams4);
            FrameLayout frameLayout = this.f5908j;
            ConstraintLayout.LayoutParams layoutParams5 = this.B;
            frameLayout.setLayoutParams(new ConstraintLayout.LayoutParams(((ViewGroup.MarginLayoutParams) layoutParams5).width, ((ViewGroup.MarginLayoutParams) layoutParams5).height));
            Log.i("MapActivity", "getWindowManager4:" + this.f5910l + "," + this.f5911m + ": " + ((ViewGroup.MarginLayoutParams) this.B).width + "," + ((ViewGroup.MarginLayoutParams) this.B).height);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 100);
            valueAnimatorOfInt2.setDuration(200L);
            valueAnimatorOfInt2.addUpdateListener(new e());
            valueAnimatorOfInt2.addListener(new f());
            valueAnimatorOfInt2.start();
        }
        u0(f5897b0);
        X(f5897b0);
    }

    public abstract void X(boolean z7);

    public void Y() {
    }

    public void Z() {
        this.f5914p = false;
        k4.d dVar = this.W;
        if (dVar != null) {
            this.f5903e.removeView(dVar.i());
            dVar.n();
        }
        this.W = new k4.a(this, R$drawable.dianbg, R$drawable.home_img);
        o0();
        this.W.m(null);
        this.W.p();
        this.f5903e.addView(this.W.i());
        u0(f5897b0);
        r0(this.K, this.L, true, true);
        s0();
    }

    public boolean a0() {
        return f2.d.a(this) == 0;
    }

    public void b0() {
        this.f5924z.clear();
        this.W.e();
        this.Y.b();
        s0();
        r0(this.K, this.L, false, true);
    }

    public void c0() {
        this.f5924z.clear();
        this.W.f(false);
        s0();
        r0(this.K, this.L, false, true);
    }

    public void d0() {
        this.W.t(this.K, this.L);
    }

    public void e0() {
        this.W.t(this.F, this.G);
    }

    public void f0() {
        double d8 = this.O;
        if (d8 == 0.0d && this.P == 0.0d) {
            return;
        }
        this.W.t(d8, this.P);
        v0();
    }

    public double[] g0() {
        return this.W.h();
    }

    public double h0() {
        return this.M;
    }

    public double i0() {
        return this.N;
    }

    public int j0(int i7) {
        switch (i7) {
            case 0:
                return R$drawable.dianbg_01;
            case 1:
                return R$drawable.dianbg_02;
            case 2:
                return R$drawable.dianbg_03;
            case 3:
                return R$drawable.dianbg_04;
            case 4:
                return R$drawable.dianbg_05;
            case 5:
                return R$drawable.dianbg_06;
            case 6:
                return R$drawable.dianbg_07;
            case 7:
                return R$drawable.dianbg_08;
            case 8:
                return R$drawable.dianbg_09;
            case 9:
                return R$drawable.dianbg_10;
            case 10:
                return R$drawable.dianbg_11;
            case 11:
                return R$drawable.dianbg_12;
            case 12:
                return R$drawable.dianbg_13;
            case 13:
                return R$drawable.dianbg_14;
            case 14:
                return R$drawable.dianbg_15;
            case 15:
                return R$drawable.dianbg_16;
            case 16:
                return R$drawable.dianbg_17;
            case 17:
                return R$drawable.dianbg_18;
            case 18:
                return R$drawable.dianbg_19;
            case 19:
                return R$drawable.dianbg_20;
            case 20:
                return R$drawable.dianbg_21;
            case 21:
                return R$drawable.dianbg_22;
            case 22:
                return R$drawable.dianbg_23;
            case 23:
                return R$drawable.dianbg_24;
            case 24:
                return R$drawable.dianbg_25;
            case 25:
                return R$drawable.dianbg_26;
            case 26:
                return R$drawable.dianbg_27;
            case 27:
                return R$drawable.dianbg_28;
            case 28:
                return R$drawable.dianbg_29;
            case 29:
                return R$drawable.dianbg_30;
            case 30:
                return R$drawable.dianbg_31;
            case 31:
                return R$drawable.dianbg_32;
            case 32:
                return R$drawable.dianbg_33;
            case 33:
                return R$drawable.dianbg_34;
            case 34:
                return R$drawable.dianbg_35;
            case 35:
                return R$drawable.dianbg_36;
            case 36:
                return R$drawable.dianbg_37;
            case 37:
                return R$drawable.dianbg_38;
            case 38:
                return R$drawable.dianbg_39;
            case 39:
                return R$drawable.dianbg_40;
            case 40:
                return R$drawable.dianbg_41;
            case 41:
                return R$drawable.dianbg_42;
            case 42:
                return R$drawable.dianbg_43;
            case 43:
                return R$drawable.dianbg_44;
            case 44:
                return R$drawable.dianbg_45;
            case 45:
                return R$drawable.dianbg_46;
            case 46:
                return R$drawable.dianbg_47;
            case 47:
                return R$drawable.dianbg_48;
            case 48:
                return R$drawable.dianbg_49;
            case 49:
                return R$drawable.dianbg_50;
            default:
                return -1;
        }
    }

    public View k0() {
        return this.W.i();
    }

    public double l0() {
        return this.F;
    }

    @Override // com.hy.syma.helper.f.a
    public void m(double d8, double d9, double d10) {
        Log.e("MapActivity", "locationChange " + this.K + ", " + this.L);
        if (d9 == 0.0d && d10 == 0.0d) {
            return;
        }
        this.H = d9;
        this.I = d10;
        if (k.c(d9, d10)) {
            double[] dArrB = this.W.b(d9, d10);
            this.F = dArrB[0];
            this.G = dArrB[1];
        } else {
            this.F = d9;
            this.G = d10;
            if (this.f5914p) {
                Log.e("MapActivity", "changeToGoogleMapView");
                if (a0()) {
                    Z();
                    return;
                } else {
                    Y();
                    return;
                }
            }
        }
        if (f5897b0 && !p0()) {
            this.W.t(this.F, this.G);
        }
        if (this.f5915q || this.f5916r || this.f5924z.size() != 0) {
            return;
        }
        s0();
    }

    public double m0() {
        return this.G;
    }

    public List n0() {
        return this.f5924z;
    }

    public void o0() {
        Log.i("MapActivity", "initMap");
        this.Y = k4.e.c();
        this.W.k(new b());
    }

    @Override // org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5899a0 = new RefreshRadiusBroadCastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.hy.syma.RefreshRadiusBroadCastReceiver");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.f5899a0, intentFilter, 4);
        } else {
            registerReceiver(this.f5899a0, intentFilter);
        }
        Log.d("fragment", "RefreshRadiusBroadCastReceiver onCreate ");
    }

    @Override // org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.W.n();
        unregisterReceiver(this.f5899a0);
    }

    @Override // org.libsdl.app.SDLActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k4.d dVar = this.W;
        if (dVar != null) {
            dVar.o();
        }
    }

    @Override // org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        k4.d dVar = this.W;
        if (dVar != null) {
            dVar.p();
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.W.q(bundle);
    }

    public boolean p0() {
        return this.X;
    }

    public void q0() {
        ArrayList arrayListD = this.Y.d();
        if (arrayListD.isEmpty()) {
            return;
        }
        w wVar = (w) arrayListD.get(arrayListD.size() - 1);
        this.K = wVar.f10965a;
        this.L = wVar.f10966b;
        com.hy.syma.helper.k.a().b(new Thread(new a(arrayListD)));
    }

    public void r0(double d8, double d9, boolean z7, boolean z8) {
        if (d8 == 0.0d && d9 == 0.0d) {
            return;
        }
        if (!z8) {
            this.M = d8;
            this.N = d9;
        }
        double d10 = this.K;
        double d11 = this.L;
        if (z8 || !k.b(d8, d9)) {
            this.K = d8;
            this.L = d9;
        } else {
            double[] dArrB = this.W.b(d8, d9);
            this.K = dArrB[0];
            this.L = dArrB[1];
        }
        if (this.X) {
            this.W.w(this.Q, this.R, this.K, this.L);
            if (d10 != 0.0d || d11 != 0.0d) {
                this.W.d(d10, d11, this.K, this.L);
                this.Y.a(d10, d11);
            }
        }
        t0(z7 && this.X);
    }

    public void s0() {
        k4.d dVar = this.W;
        if (dVar != null) {
            dVar.s(this.Q, this.R, this.F, this.G, this.J);
        }
    }

    public void t0(boolean z7) {
        this.W.r(this.K, this.L, this.Z, z7);
        this.W.v(this.K, this.L);
    }

    public void u0(boolean z7) {
        if (z7) {
            this.f5907i.bringToFront();
            this.f5903e.bringToFront();
            this.f5905g.bringToFront();
            ConstraintLayout constraintLayout = this.f5906h;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
                return;
            }
            return;
        }
        this.f5907i.bringToFront();
        this.f5904f.bringToFront();
        this.f5905g.bringToFront();
        ConstraintLayout constraintLayout2 = this.f5906h;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
    }

    public void v0() {
    }

    public void w0(int i7) {
        this.J = i7;
        s0();
    }

    public void x0(float f7) {
        this.Z = f7;
        t0(false);
    }

    public void y0(boolean z7) {
        this.W.u(z7);
    }

    public void z0(double d8, double d9) {
        if (!k.c(d8, d9)) {
            this.O = d8;
            this.P = d9;
        } else {
            double[] dArrB = this.W.b(d8, d9);
            this.O = dArrB[0];
            this.P = dArrB[1];
        }
    }
}
