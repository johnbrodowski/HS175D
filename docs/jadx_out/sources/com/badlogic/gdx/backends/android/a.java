package com.badlogic.gdx.backends.android;

import android.util.Log;
import f.a;
import f.b;
import f.c;
import f.f;
import f.i;
import f0.c0;
import k.d;
import k.g;
import k.l;

/* JADX INFO: loaded from: classes.dex */
public class a implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AndroidLiveWallpaperService f595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected d f596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g f597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected l f598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected b f599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f600f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final f0.a f601g = new f0.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final f0.a f602h = new f0.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final c0 f603i = new c0(i.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f604j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected c f605k;

    static {
        f0.i.a();
    }

    public a(AndroidLiveWallpaperService androidLiveWallpaperService) {
        this.f595a = androidLiveWallpaperService;
    }

    public c a() {
        return this.f605k;
    }

    public void b() {
        d dVar = this.f596b;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // f.a
    public a.EnumC0068a c() {
        return a.EnumC0068a.Android;
    }

    @Override // f.a
    public void d(String str, String str2) {
        if (this.f604j >= 3) {
            a().d(str, str2);
        }
    }

    @Override // f.a
    public void e(String str, String str2) {
        if (this.f604j >= 2) {
            a().e(str, str2);
        }
    }

    @Override // f.a
    public void f(String str, String str2) {
        if (this.f604j >= 1) {
            a().f(str, str2);
        }
    }

    @Override // f.a
    public void g(String str, String str2, Throwable th) {
        if (this.f604j >= 1) {
            a().g(str, str2, th);
        }
    }

    public void h() {
        if (AndroidLiveWallpaperService.f568l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaper - onPause()");
        }
        this.f596b.d();
        throw null;
    }

    public void i() {
        f.f7817a = this;
        f.f7819c = this.f596b;
        f.f7820d = this.f597c;
        f.f7818b = null;
        f.f7821e = this.f598d;
        throw null;
    }
}
