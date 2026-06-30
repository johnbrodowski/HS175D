package com.badlogic.gdx.backends.android;

import android.content.res.Configuration;
import android.service.dreams.DreamService;
import f.a;
import f.c;
import f.e;
import f.f;
import f.i;
import f0.c0;
import k.d;
import k.g;
import k.j;
import k.l;

/* JADX INFO: loaded from: classes.dex */
public class AndroidDaydream extends DreamService implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected d f559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected g f560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected l f561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f562d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final f0.a f563e = new f0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final f0.a f564f = new f0.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final c0 f565g = new c0(i.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f566h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected c f567i;

    static {
        f0.i.a();
    }

    public c a() {
        return this.f567i;
    }

    public f.d b() {
        return this.f559a;
    }

    @Override // f.a
    public a.EnumC0068a c() {
        return a.EnumC0068a.Android;
    }

    @Override // f.a
    public void d(String str, String str2) {
        if (this.f566h >= 3) {
            a().d(str, str2);
        }
    }

    @Override // f.a
    public void e(String str, String str2) {
        if (this.f566h >= 2) {
            a().e(str, str2);
        }
    }

    @Override // f.a
    public void f(String str, String str2) {
        if (this.f566h >= 1) {
            a().f(str, str2);
        }
    }

    @Override // f.a
    public void g(String str, String str2, Throwable th) {
        if (this.f566h >= 1) {
            a().g(str, str2, th);
        }
    }

    public e h() {
        return this.f560b;
    }

    public f.g i() {
        return null;
    }

    public j j() {
        return null;
    }

    public f.j k() {
        return this.f561c;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i7 = configuration.hardKeyboardHidden;
        throw null;
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.service.dreams.DreamService
    public void onDreamingStarted() {
        f.f7817a = this;
        j();
        f.f7819c = b();
        f.f7820d = h();
        f.f7818b = i();
        f.f7821e = k();
        j();
        throw null;
    }

    @Override // android.service.dreams.DreamService
    public void onDreamingStopped() {
        throw null;
    }
}
