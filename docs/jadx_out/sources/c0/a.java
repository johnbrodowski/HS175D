package c0;

import f0.t;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t f390b = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final t f391c = new t();

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0007a implements ThreadFactory {
        ThreadFactoryC0007a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "NetThread");
            thread.setDaemon(true);
            return thread;
        }
    }

    public a(int i7) {
        this.f389a = new ThreadPoolExecutor(0, i7, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0007a());
    }
}
