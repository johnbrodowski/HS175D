package r0;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f10340b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10341a;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    static class C0104a implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Pattern f10342a;

        C0104a(Pattern pattern) {
            this.f10342a = pattern;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f10342a.matcher(str).matches();
        }
    }

    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f10344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f10345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10346d;

        /* JADX INFO: renamed from: r0.a$b$a, reason: collision with other inner class name */
        class C0105a extends Thread {
            C0105a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (b.this.f10345c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    b.this.f10344b.a(th);
                }
            }
        }

        b(String str, c cVar, boolean z7) {
            this.f10343a = str;
            this.f10344b = cVar;
            this.f10345c = z7;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C0105a c0105a;
            c0105a = new C0105a(runnable, "glide-" + this.f10343a + "-thread-" + this.f10346d);
            this.f10346d = this.f10346d + 1;
            return c0105a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f10349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f10350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f10351d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ c[] f10352e;

        /* JADX INFO: renamed from: r0.a$c$a, reason: collision with other inner class name */
        enum C0106a extends c {
            C0106a(String str, int i7) {
                super(str, i7, null);
            }

            @Override // r0.a.c
            protected void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        enum b extends c {
            b(String str, int i7) {
                super(str, i7, null);
            }

            @Override // r0.a.c
            protected void a(Throwable th) {
                super.a(th);
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            c cVar = new c("IGNORE", 0);
            f10348a = cVar;
            C0106a c0106a = new C0106a("LOG", 1);
            f10349b = c0106a;
            b bVar = new b("THROW", 2);
            f10350c = bVar;
            f10352e = new c[]{cVar, c0106a, bVar};
            f10351d = c0106a;
        }

        private c(String str, int i7) {
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f10352e.clone();
        }

        /* synthetic */ c(String str, int i7, C0104a c0104a) {
            this(str, i7);
        }

        protected void a(Throwable th) {
        }
    }

    a(int i7, String str, c cVar, boolean z7, boolean z8) {
        this(i7, i7, 0L, str, cVar, z7, z8);
    }

    public static int a() {
        File[] fileArrListFiles;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new C0104a(Pattern.compile("cpu[0-9]+")));
        } catch (Throwable th) {
            try {
                if (Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Failed to calculate accurate cpu count", th);
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                fileArrListFiles = null;
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
        return Math.min(4, Math.max(Math.max(1, Runtime.getRuntime().availableProcessors()), fileArrListFiles != null ? fileArrListFiles.length : 0));
    }

    private Future b(Future future) {
        if (this.f10341a) {
            boolean z7 = false;
            while (!future.isDone()) {
                try {
                    try {
                        future.get();
                    } catch (InterruptedException unused) {
                        z7 = true;
                    } catch (ExecutionException e8) {
                        throw new RuntimeException(e8);
                    }
                } finally {
                    if (z7) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        return future;
    }

    public static a c() {
        return d(1, "disk-cache", c.f10351d);
    }

    public static a d(int i7, String str, c cVar) {
        return new a(i7, str, cVar, true, false);
    }

    public static a e() {
        return f(a(), "source", c.f10351d);
    }

    public static a f(int i7, String str, c cVar) {
        return new a(i7, str, cVar, false, false);
    }

    public static a g() {
        return new a(0, Integer.MAX_VALUE, f10340b, "source-unlimited", c.f10351d, false, false, new SynchronousQueue());
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (this.f10341a) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return b(super.submit(runnable));
    }

    a(int i7, int i8, long j7, String str, c cVar, boolean z7, boolean z8) {
        this(i7, i8, j7, str, cVar, z7, z8, new PriorityBlockingQueue());
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return b(super.submit(runnable, obj));
    }

    a(int i7, int i8, long j7, String str, c cVar, boolean z7, boolean z8, BlockingQueue blockingQueue) {
        super(i7, i8, j7, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) blockingQueue, new b(str, cVar, z7));
        this.f10341a = z8;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return b(super.submit(callable));
    }
}
