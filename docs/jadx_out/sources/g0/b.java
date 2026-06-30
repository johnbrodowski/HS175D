package g0;

import f0.j;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f8220a;

    b(Future future) {
        this.f8220a = future;
    }

    public Object a() {
        try {
            return this.f8220a.get();
        } catch (InterruptedException unused) {
            return null;
        } catch (ExecutionException e8) {
            throw new j(e8.getCause());
        }
    }

    public boolean b() {
        return this.f8220a.isDone();
    }
}
