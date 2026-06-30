package s3;

import android.util.Log;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static i f10546e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f10547a = i.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedBlockingDeque f10548b = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f10550d = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThreadPoolExecutor f10549c = new ThreadPoolExecutor(1, 100, 15, TimeUnit.SECONDS, new ArrayBlockingQueue(100), new a());

    class a implements RejectedExecutionHandler {
        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            i.this.c(runnable);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f10552a = null;

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    this.f10552a = (Runnable) i.this.f10548b.take();
                    synchronized (this) {
                        i.this.f10549c.execute(this.f10552a);
                    }
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    private i() {
        new Thread(this.f10550d).start();
    }

    public static i d() {
        if (f10546e == null) {
            f10546e = new i();
        }
        return f10546e;
    }

    public void c(Runnable runnable) {
        Log.e(this.f10547a, runnable.getClass().getSimpleName());
        try {
            this.f10548b.put(runnable);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
    }
}
