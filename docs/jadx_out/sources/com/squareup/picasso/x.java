package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HandlerThread f7111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a5.a f7112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f7113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f7114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f7115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f7116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f7117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f7118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f7119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f7120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f7121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f7122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f7123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f7124n;

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f7125a;

        /* JADX INFO: renamed from: com.squareup.picasso.x$a$a, reason: collision with other inner class name */
        class RunnableC0054a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Message f7126a;

            RunnableC0054a(Message message) {
                this.f7126a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unhandled stats message." + this.f7126a.what);
            }
        }

        a(Looper looper, x xVar) {
            super(looper);
            this.f7125a = xVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                this.f7125a.j();
                return;
            }
            if (i7 == 1) {
                this.f7125a.k();
                return;
            }
            if (i7 == 2) {
                this.f7125a.h(message.arg1);
                return;
            }
            if (i7 == 3) {
                this.f7125a.i(message.arg1);
            } else if (i7 != 4) {
                q.f7007o.post(new RunnableC0054a(message));
            } else {
                this.f7125a.l((Long) message.obj);
            }
        }
    }

    x(a5.a aVar) {
        this.f7112b = aVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.f7111a = handlerThread;
        handlerThread.start();
        a0.h(handlerThread.getLooper());
        this.f7113c = new a(handlerThread.getLooper(), this);
    }

    private static long g(int i7, long j7) {
        return j7 / ((long) i7);
    }

    private void m(Bitmap bitmap, int i7) {
        int i8 = a0.i(bitmap);
        Handler handler = this.f7113c;
        handler.sendMessage(handler.obtainMessage(i7, i8, 0));
    }

    a5.d a() {
        return new a5.d(this.f7112b.a(), this.f7112b.size(), this.f7114d, this.f7115e, this.f7116f, this.f7117g, this.f7118h, this.f7119i, this.f7120j, this.f7121k, this.f7122l, this.f7123m, this.f7124n, System.currentTimeMillis());
    }

    void b(Bitmap bitmap) {
        m(bitmap, 2);
    }

    void c(Bitmap bitmap) {
        m(bitmap, 3);
    }

    void d() {
        this.f7113c.sendEmptyMessage(0);
    }

    void e() {
        this.f7113c.sendEmptyMessage(1);
    }

    void f(long j7) {
        Handler handler = this.f7113c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j7)));
    }

    void h(long j7) {
        int i7 = this.f7123m + 1;
        this.f7123m = i7;
        long j8 = this.f7117g + j7;
        this.f7117g = j8;
        this.f7120j = g(i7, j8);
    }

    void i(long j7) {
        this.f7124n++;
        long j8 = this.f7118h + j7;
        this.f7118h = j8;
        this.f7121k = g(this.f7123m, j8);
    }

    void j() {
        this.f7114d++;
    }

    void k() {
        this.f7115e++;
    }

    void l(Long l7) {
        this.f7122l++;
        long jLongValue = this.f7116f + l7.longValue();
        this.f7116f = jLongValue;
        this.f7119i = g(this.f7122l, jLongValue);
    }
}
