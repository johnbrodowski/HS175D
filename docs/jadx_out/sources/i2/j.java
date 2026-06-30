package i2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static Object a(g gVar) throws InterruptedException {
        u1.g.h();
        u1.g.f();
        u1.g.k(gVar, "Task must not be null");
        if (gVar.h()) {
            return d(gVar);
        }
        l lVar = new l(null);
        e(gVar, lVar);
        lVar.d();
        return d(gVar);
    }

    public static g b(Exception exc) {
        z zVar = new z();
        zVar.j(exc);
        return zVar;
    }

    public static g c(Object obj) {
        z zVar = new z();
        zVar.k(obj);
        return zVar;
    }

    private static Object d(g gVar) throws ExecutionException {
        if (gVar.i()) {
            return gVar.f();
        }
        if (gVar.g()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(gVar.e());
    }

    private static void e(g gVar, m mVar) {
        Executor executor = i.f8460b;
        gVar.d(executor, mVar);
        gVar.c(executor, mVar);
        gVar.a(executor, mVar);
    }
}
