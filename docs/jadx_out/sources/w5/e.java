package w5;

import i5.s;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class e extends s.c implements l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f12708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f12709b;

    public e(ThreadFactory threadFactory) {
        this.f12708a = k.a(threadFactory);
    }

    @Override // i5.s.c
    public l5.b b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // i5.s.c
    public l5.b c(Runnable runnable, long j7, TimeUnit timeUnit) {
        return this.f12709b ? o5.e.INSTANCE : e(runnable, j7, timeUnit, null);
    }

    @Override // l5.b
    public void dispose() {
        if (this.f12709b) {
            return;
        }
        this.f12709b = true;
        this.f12708a.shutdownNow();
    }

    public j e(Runnable runnable, long j7, TimeUnit timeUnit, o5.b bVar) {
        j jVar = new j(c6.a.u(runnable), bVar);
        if (bVar != null && !bVar.c(jVar)) {
            return jVar;
        }
        try {
            jVar.a(j7 <= 0 ? this.f12708a.submit((Callable) jVar) : this.f12708a.schedule((Callable) jVar, j7, timeUnit));
        } catch (RejectedExecutionException e8) {
            if (bVar != null) {
                bVar.a(jVar);
            }
            c6.a.s(e8);
        }
        return jVar;
    }

    public l5.b f(Runnable runnable, long j7, TimeUnit timeUnit) {
        i iVar = new i(c6.a.u(runnable));
        try {
            iVar.a(j7 <= 0 ? this.f12708a.submit(iVar) : this.f12708a.schedule(iVar, j7, timeUnit));
            return iVar;
        } catch (RejectedExecutionException e8) {
            c6.a.s(e8);
            return o5.e.INSTANCE;
        }
    }

    public l5.b g(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        h hVar = new h(c6.a.u(runnable));
        try {
            hVar.a(this.f12708a.scheduleAtFixedRate(hVar, j7, j8, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e8) {
            c6.a.s(e8);
            return o5.e.INSTANCE;
        }
    }

    public void h() {
        if (this.f12709b) {
            return;
        }
        this.f12709b = true;
        this.f12708a.shutdown();
    }
}
