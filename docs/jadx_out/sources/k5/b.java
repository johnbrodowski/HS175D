package k5;

import android.os.Handler;
import android.os.Message;
import i5.s;
import java.util.concurrent.TimeUnit;
import l5.c;

/* JADX INFO: loaded from: classes.dex */
final class b extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f8811b;

    private static final class a extends s.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f8812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f8813b;

        a(Handler handler) {
            this.f8812a = handler;
        }

        @Override // i5.s.c
        public l5.b c(Runnable runnable, long j7, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f8813b) {
                return c.a();
            }
            RunnableC0084b runnableC0084b = new RunnableC0084b(this.f8812a, c6.a.u(runnable));
            Message messageObtain = Message.obtain(this.f8812a, runnableC0084b);
            messageObtain.obj = this;
            this.f8812a.sendMessageDelayed(messageObtain, Math.max(0L, timeUnit.toMillis(j7)));
            if (!this.f8813b) {
                return runnableC0084b;
            }
            this.f8812a.removeCallbacks(runnableC0084b);
            return c.a();
        }

        @Override // l5.b
        public void dispose() {
            this.f8813b = true;
            this.f8812a.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: renamed from: k5.b$b, reason: collision with other inner class name */
    private static final class RunnableC0084b implements Runnable, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f8814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f8815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f8816c;

        RunnableC0084b(Handler handler, Runnable runnable) {
            this.f8814a = handler;
            this.f8815b = runnable;
        }

        @Override // l5.b
        public void dispose() {
            this.f8816c = true;
            this.f8814a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f8815b.run();
            } catch (Throwable th) {
                IllegalStateException illegalStateException = new IllegalStateException("Fatal Exception thrown on Scheduler.", th);
                c6.a.s(illegalStateException);
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
            }
        }
    }

    b(Handler handler) {
        this.f8811b = handler;
    }

    @Override // i5.s
    public s.c a() {
        return new a(this.f8811b);
    }

    @Override // i5.s
    public l5.b d(Runnable runnable, long j7, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        RunnableC0084b runnableC0084b = new RunnableC0084b(this.f8811b, c6.a.u(runnable));
        this.f8811b.postDelayed(runnableC0084b, Math.max(0L, timeUnit.toMillis(j7)));
        return runnableC0084b;
    }
}
