package i2;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8481a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f8482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8483c;

    w() {
    }

    public final void a(v vVar) {
        synchronized (this.f8481a) {
            try {
                if (this.f8482b == null) {
                    this.f8482b = new ArrayDeque();
                }
                this.f8482b.add(vVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(g gVar) {
        v vVar;
        synchronized (this.f8481a) {
            if (this.f8482b != null && !this.f8483c) {
                this.f8483c = true;
                while (true) {
                    synchronized (this.f8481a) {
                        try {
                            vVar = (v) this.f8482b.poll();
                            if (vVar == null) {
                                this.f8483c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    vVar.a(gVar);
                }
            }
        }
    }
}
