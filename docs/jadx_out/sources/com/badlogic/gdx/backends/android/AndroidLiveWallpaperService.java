package com.badlogic.gdx.backends.android;

import android.os.Bundle;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import f.b;
import f.f;
import f0.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidLiveWallpaperService extends WallpaperService {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static boolean f568l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f573e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile com.badlogic.gdx.backends.android.a f569a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SurfaceHolder.Callback f570b = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f574f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f575g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected volatile a f576h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected volatile boolean f577i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected volatile boolean f578j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    volatile int[] f579k = new int[0];

    public class a extends WallpaperService.Engine {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected boolean f580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f583d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f584e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f585f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f586g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f587h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f588i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f589j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f590k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f591l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f592m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f593n;

        public a() {
            super(AndroidLiveWallpaperService.this);
            this.f580a = false;
            this.f584e = true;
            this.f587h = true;
            this.f588i = 0.0f;
            this.f589j = 0.0f;
            this.f590k = 0.0f;
            this.f591l = 0.0f;
            this.f592m = 0;
            this.f593n = 0;
            if (AndroidLiveWallpaperService.f568l) {
                Log.d("WallpaperService", " > AndroidWallpaperEngine() " + hashCode());
            }
        }

        private void d(int i7, int i8, int i9, boolean z7) {
            if (!z7) {
                AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
                if (i7 == androidLiveWallpaperService.f571c && i8 == androidLiveWallpaperService.f572d && i9 == androidLiveWallpaperService.f573e) {
                    if (AndroidLiveWallpaperService.f568l) {
                        Log.d("WallpaperService", " > surface is current, skipping surfaceChanged event");
                        return;
                    }
                    return;
                }
            }
            this.f581b = i7;
            this.f582c = i8;
            this.f583d = i9;
            if (AndroidLiveWallpaperService.this.f576h != this) {
                if (AndroidLiveWallpaperService.f568l) {
                    Log.d("WallpaperService", " > engine is not active, skipping surfaceChanged event");
                    return;
                }
                return;
            }
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService2.f571c = this.f581b;
            androidLiveWallpaperService2.f572d = this.f582c;
            androidLiveWallpaperService2.f573e = this.f583d;
            SurfaceHolder.Callback callback = androidLiveWallpaperService2.f570b;
            SurfaceHolder surfaceHolder = getSurfaceHolder();
            AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
            callback.surfaceChanged(surfaceHolder, androidLiveWallpaperService3.f571c, androidLiveWallpaperService3.f572d, androidLiveWallpaperService3.f573e);
        }

        private void e(boolean z7) {
            if (this.f580a == z7) {
                if (AndroidLiveWallpaperService.f568l) {
                    Log.d("WallpaperService", " > visible state is current, skipping visibilityChanged event!");
                }
            } else {
                this.f580a = z7;
                if (z7) {
                    g();
                } else {
                    f();
                }
            }
        }

        protected void a() {
            if (AndroidLiveWallpaperService.this.f576h == this) {
                b bVar = AndroidLiveWallpaperService.this.f569a.f599e;
            }
        }

        protected void b() {
            if (AndroidLiveWallpaperService.this.f576h == this) {
                b bVar = AndroidLiveWallpaperService.this.f569a.f599e;
            }
        }

        protected void c() {
            if (AndroidLiveWallpaperService.this.f576h == this) {
                b bVar = AndroidLiveWallpaperService.this.f569a.f599e;
            }
        }

        public void f() {
            AndroidLiveWallpaperService.this.f575g--;
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onPause() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f574f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                sb.append(", visible: ");
                sb.append(AndroidLiveWallpaperService.this.f575g);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine paused");
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService.f575g >= androidLiveWallpaperService.f574f) {
                Log.e("WallpaperService", "wallpaper lifecycle error, counted too many visible engines! repairing..");
                AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
                androidLiveWallpaperService2.f575g = Math.max(androidLiveWallpaperService2.f574f - 1, 0);
            }
            if (AndroidLiveWallpaperService.this.f576h != null) {
                AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
                if (androidLiveWallpaperService3.f575g == 0) {
                    androidLiveWallpaperService3.f569a.h();
                }
            }
            if (AndroidLiveWallpaperService.f568l) {
                Log.d("WallpaperService", " > AndroidWallpaperEngine - onPause() done!");
            }
        }

        public void g() {
            AndroidLiveWallpaperService.this.f575g++;
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onResume() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f574f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                sb.append(", visible: ");
                sb.append(AndroidLiveWallpaperService.this.f575g);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine resumed");
            if (AndroidLiveWallpaperService.this.f576h != null) {
                if (AndroidLiveWallpaperService.this.f576h != this) {
                    AndroidLiveWallpaperService.this.c(this);
                    AndroidLiveWallpaperService.this.f570b.surfaceDestroyed(getSurfaceHolder());
                    d(this.f581b, this.f582c, this.f583d, false);
                    AndroidLiveWallpaperService.this.f570b.surfaceCreated(getSurfaceHolder());
                } else {
                    d(this.f581b, this.f582c, this.f583d, false);
                }
                AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
                if (androidLiveWallpaperService.f575g == 1) {
                    androidLiveWallpaperService.f569a.i();
                }
                c();
                b();
                if (f.f7818b.g()) {
                    return;
                }
                f.f7818b.e();
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public Bundle onCommand(String str, int i7, int i8, int i9, Bundle bundle, boolean z7) {
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onCommand(");
                sb.append(str);
                sb.append(" ");
                sb.append(i7);
                sb.append(" ");
                sb.append(i8);
                sb.append(" ");
                sb.append(i9);
                sb.append(" ");
                sb.append(bundle);
                sb.append(" ");
                sb.append(z7);
                sb.append("), linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                Log.d("WallpaperService", sb.toString());
            }
            if (str.equals("android.home.drop")) {
                this.f584e = false;
                this.f585f = i7;
                this.f586g = i8;
                a();
            }
            return super.onCommand(str, i7, i8, i9, bundle, z7);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onCreate(SurfaceHolder surfaceHolder) {
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onCreate() ");
                sb.append(hashCode());
                sb.append(" running: ");
                sb.append(AndroidLiveWallpaperService.this.f574f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                sb.append(", thread: ");
                sb.append(Thread.currentThread().toString());
                Log.d("WallpaperService", sb.toString());
            }
            super.onCreate(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onDestroy() {
            super.onDestroy();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onOffsetsChanged(float f7, float f8, float f9, float f10, int i7, int i8) {
            this.f587h = false;
            this.f588i = f7;
            this.f589j = f8;
            this.f590k = f9;
            this.f591l = f10;
            this.f592m = i7;
            this.f593n = i8;
            b();
            if (!f.f7818b.g()) {
                f.f7818b.e();
            }
            super.onOffsetsChanged(f7, f8, f9, f10, i7, i8);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onSurfaceChanged() isPreview: ");
                sb.append(isPreview());
                sb.append(", ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f574f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                sb.append(", sufcace valid: ");
                sb.append(getSurfaceHolder().getSurface().isValid());
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine surface changed");
            super.onSurfaceChanged(surfaceHolder, i7, i8, i9);
            d(i7, i8, i9, true);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService.f574f++;
            androidLiveWallpaperService.c(this);
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onSurfaceCreated() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f574f);
                sb.append(", linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine surface created");
            super.onSurfaceCreated(surfaceHolder);
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            int i7 = androidLiveWallpaperService2.f574f;
            if (i7 == 1) {
                androidLiveWallpaperService2.f575g = 0;
            }
            if (i7 != 1 || androidLiveWallpaperService2.f569a != null) {
                AndroidLiveWallpaperService.this.f569a.getClass();
                throw null;
            }
            AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService3.f571c = 0;
            androidLiveWallpaperService3.f572d = 0;
            androidLiveWallpaperService3.f573e = 0;
            androidLiveWallpaperService3.f569a = new com.badlogic.gdx.backends.android.a(AndroidLiveWallpaperService.this);
            AndroidLiveWallpaperService.this.a();
            AndroidLiveWallpaperService.this.f569a.getClass();
            throw new Error("You must override 'AndroidLiveWallpaperService.onCreateApplication' method and call 'initialize' from its body.");
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
            SurfaceHolder.Callback callback;
            AndroidLiveWallpaperService.this.f574f--;
            if (AndroidLiveWallpaperService.f568l) {
                StringBuilder sb = new StringBuilder();
                sb.append(" > AndroidWallpaperEngine - onSurfaceDestroyed() ");
                sb.append(hashCode());
                sb.append(", running: ");
                sb.append(AndroidLiveWallpaperService.this.f574f);
                sb.append(" ,linked: ");
                sb.append(AndroidLiveWallpaperService.this.f576h == this);
                sb.append(", isVisible: ");
                sb.append(this.f580a);
                Log.d("WallpaperService", sb.toString());
            }
            Log.i("WallpaperService", "engine surface destroyed");
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService.f574f == 0) {
                androidLiveWallpaperService.b();
            }
            if (AndroidLiveWallpaperService.this.f576h == this && (callback = AndroidLiveWallpaperService.this.f570b) != null) {
                callback.surfaceDestroyed(surfaceHolder);
            }
            this.f581b = 0;
            this.f582c = 0;
            this.f583d = 0;
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService2.f574f == 0) {
                androidLiveWallpaperService2.f576h = null;
            }
            super.onSurfaceDestroyed(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onTouchEvent(MotionEvent motionEvent) {
            if (AndroidLiveWallpaperService.this.f576h != this) {
                return;
            }
            AndroidLiveWallpaperService.this.f569a.getClass();
            throw null;
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onVisibilityChanged(boolean z7) {
            boolean zIsVisible = isVisible();
            if (AndroidLiveWallpaperService.f568l) {
                Log.d("WallpaperService", " > AndroidWallpaperEngine - onVisibilityChanged(paramVisible: " + z7 + " reportedVisible: " + zIsVisible + ") " + hashCode() + ", sufcace valid: " + getSurfaceHolder().getSurface().isValid());
            }
            super.onVisibilityChanged(z7);
            if (zIsVisible || !z7) {
                e(z7);
            } else if (AndroidLiveWallpaperService.f568l) {
                Log.d("WallpaperService", " > fake visibilityChanged event! Android WallpaperService likes do that!");
            }
        }
    }

    static {
        i.a();
        f568l = false;
    }

    public void a() {
        if (f568l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onCreateApplication()");
        }
    }

    public void b() {
        if (f568l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onDeepPauseApplication()");
        }
        if (this.f569a == null) {
            return;
        }
        this.f569a.getClass();
        throw null;
    }

    protected void c(a aVar) {
        synchronized (this.f579k) {
            this.f576h = aVar;
        }
    }

    protected void finalize() throws Throwable {
        Log.i("WallpaperService", "service finalized");
        super.finalize();
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public void onCreate() {
        if (f568l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onCreate() " + hashCode());
        }
        Log.i("WallpaperService", "service created");
        super.onCreate();
    }

    @Override // android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        if (f568l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onCreateEngine()");
        }
        Log.i("WallpaperService", "engine created");
        return new a();
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public void onDestroy() {
        if (f568l) {
            Log.d("WallpaperService", " > AndroidLiveWallpaperService - onDestroy() " + hashCode());
        }
        Log.i("WallpaperService", "service destroyed");
        super.onDestroy();
        if (this.f569a != null) {
            this.f569a.b();
            this.f569a = null;
            this.f570b = null;
        }
    }
}
