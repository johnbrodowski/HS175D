package t4;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static a f10880o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f10881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f10882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Animation f10883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f10884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f10885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animation f10886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Animation f10887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animation f10888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animation f10889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Animation f10890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Animation f10891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animation f10892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Animation f10893m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Animation f10894n;

    public a(Context context) {
        this.f10891k = this.f10891k;
        this.f10881a = AnimationUtils.loadAnimation(context, R.anim.uptodown_enter);
        this.f10882b = AnimationUtils.loadAnimation(context, R.anim.uptodown_exit);
        this.f10883c = AnimationUtils.loadAnimation(context, R.anim.downtoup_enter);
        this.f10884d = AnimationUtils.loadAnimation(context, R.anim.downtoup_exit);
        this.f10885e = AnimationUtils.loadAnimation(context, R.anim.left_enter);
        this.f10886f = AnimationUtils.loadAnimation(context, R.anim.left_exit);
        this.f10887g = AnimationUtils.loadAnimation(context, R.anim.right_enter);
        this.f10888h = AnimationUtils.loadAnimation(context, R.anim.right_exit);
        this.f10891k = AnimationUtils.loadAnimation(context, R.anim.scan_rotate);
        this.f10892l = AnimationUtils.loadAnimation(context, R.anim.alpha);
        this.f10889i = AnimationUtils.loadAnimation(context, R.anim.alpha_enter);
        this.f10890j = AnimationUtils.loadAnimation(context, R.anim.alpha_exit);
        this.f10893m = AnimationUtils.loadAnimation(context, R.anim.left_right);
        this.f10894n = AnimationUtils.loadAnimation(context, R.anim.rotate_360);
        this.f10894n = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.f10894n.setInterpolator(new LinearInterpolator());
        this.f10894n.setDuration(3000L);
        this.f10894n.setRepeatCount(-1);
        this.f10894n.setFillAfter(true);
    }

    public static a d(Context context) {
        if (f10880o == null) {
            f10880o = new a(context);
        }
        return f10880o;
    }

    public Animation a() {
        return this.f10890j;
    }

    public Animation b() {
        return this.f10883c;
    }

    public Animation c() {
        return this.f10884d;
    }

    public Animation e() {
        return this.f10885e;
    }

    public Animation f() {
        return this.f10886f;
    }

    public Animation g() {
        return this.f10892l;
    }

    public Animation h() {
        return this.f10887g;
    }

    public Animation i() {
        return this.f10888h;
    }

    public Animation j() {
        return this.f10894n;
    }

    public Animation k() {
        return this.f10881a;
    }

    public Animation l() {
        return this.f10882b;
    }
}
