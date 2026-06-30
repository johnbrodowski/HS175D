package pl.droidsonroids.gif;

import java.lang.Thread;

/* JADX INFO: loaded from: classes.dex */
abstract class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f10196a;

    k(b bVar) {
        this.f10196a = bVar;
    }

    abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f10196a.e()) {
                return;
            }
            a();
        } catch (Throwable th) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
            }
            throw th;
        }
    }
}
