package com.badlogic.gdx.backends.android;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import f.a;
import f.c;
import f.e;
import f.f;
import f.i;
import f0.c0;
import java.lang.reflect.Method;
import k.d;
import k.g;
import k.j;
import k.l;

/* JADX INFO: loaded from: classes.dex */
public class AndroidApplication extends Activity implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected d f545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected g f546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected l f547c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected c f554j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f548d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final f0.a f549e = new f0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final f0.a f550f = new f0.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final c0 f551g = new c0(i.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f0.a f552h = new f0.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f553i = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f555k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f556l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f557m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f558n = false;

    static {
        f0.i.a();
    }

    public c a() {
        return this.f554j;
    }

    public f.d b() {
        return this.f545a;
    }

    @Override // f.a
    public a.EnumC0068a c() {
        return a.EnumC0068a.Android;
    }

    @Override // f.a
    public void d(String str, String str2) {
        if (this.f553i >= 3) {
            a().d(str, str2);
        }
    }

    @Override // f.a
    public void e(String str, String str2) {
        if (this.f553i >= 2) {
            a().e(str, str2);
        }
    }

    @Override // f.a
    public void f(String str, String str2) {
        if (this.f553i >= 1) {
            a().f(str, str2);
        }
    }

    @Override // f.a
    public void g(String str, String str2, Throwable th) {
        if (this.f553i >= 1) {
            a().g(str, str2, th);
        }
    }

    public e h() {
        return this.f546b;
    }

    public f.g i() {
        return null;
    }

    public j j() {
        return null;
    }

    public f.j k() {
        return this.f547c;
    }

    public int l() {
        return Build.VERSION.SDK_INT;
    }

    protected void m(boolean z7) {
        if (!z7 || l() < 11) {
            return;
        }
        View decorView = getWindow().getDecorView();
        try {
            Method method = View.class.getMethod("setSystemUiVisibility", Integer.TYPE);
            if (l() <= 13) {
                method.invoke(decorView, 0);
            }
            method.invoke(decorView, 1);
        } catch (Exception e8) {
            n("AndroidApplication", "Can't hide status bar", e8);
        }
    }

    public void n(String str, String str2, Throwable th) {
        if (this.f553i >= 2) {
            a().a(str, str2, th);
        }
    }

    public void o(boolean z7) {
        if (!z7 || l() < 19) {
            return;
        }
        try {
            View.class.getMethod("setSystemUiVisibility", Integer.TYPE).invoke(getWindow().getDecorView(), 5894);
        } catch (Exception e8) {
            n("AndroidApplication", "Can't set immersive mode", e8);
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        synchronized (this.f552h) {
            try {
                f0.a aVar = this.f552h;
                if (aVar.f7834b > 0) {
                    h.c.a(aVar.get(0));
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i7 = configuration.hardKeyboardHidden;
        throw null;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        throw null;
    }

    @Override // android.app.Activity
    protected void onResume() {
        f.f7817a = this;
        j();
        f.f7819c = b();
        f.f7820d = h();
        f.f7818b = i();
        f.f7821e = k();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        super.onWindowFocusChanged(z7);
        o(this.f555k);
        m(this.f556l);
        if (!z7) {
            this.f557m = 0;
            return;
        }
        this.f557m = 1;
        if (this.f558n) {
            this.f545a.e();
            this.f558n = false;
        }
    }
}
