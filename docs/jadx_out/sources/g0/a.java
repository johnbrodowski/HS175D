package g0;

import f0.f;
import f0.j;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f8215a;

    /* JADX INFO: renamed from: g0.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0071a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8216a;

        ThreadFactoryC0071a(String str) {
            this.f8216a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f8216a);
            thread.setDaemon(true);
            return thread;
        }
    }

    class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f8218a;

        b(c cVar) {
            this.f8218a = cVar;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return this.f8218a.call();
        }
    }

    public a(int i7, String str) {
        this.f8215a = Executors.newFixedThreadPool(i7, new ThreadFactoryC0071a(str));
    }

    @Override // f0.f
    public void dispose() {
        this.f8215a.shutdown();
        try {
            this.f8215a.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
        } catch (InterruptedException e8) {
            throw new j("Couldn't shutdown loading thread", e8);
        }
    }

    public g0.b e(c cVar) {
        if (this.f8215a.isShutdown()) {
            throw new j("Cannot run tasks on an executor that has been shutdown (disposed)");
        }
        return new g0.b(this.f8215a.submit(new b(cVar)));
    }
}
