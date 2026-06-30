package q0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10230a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f10231b = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f10232a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10233b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f10234a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVar;
            synchronized (this.f10234a) {
                aVar = (a) this.f10234a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        void b(a aVar) {
            synchronized (this.f10234a) {
                try {
                    if (this.f10234a.size() < 10) {
                        this.f10234a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(l0.h hVar) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = (a) this.f10230a.get(hVar);
                if (aVarA == null) {
                    aVarA = this.f10231b.a();
                    this.f10230a.put(hVar, aVarA);
                }
                aVarA.f10233b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f10232a.lock();
    }

    void b(l0.h hVar) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) j1.h.d(this.f10230a.get(hVar));
                int i7 = aVar.f10233b;
                if (i7 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, key: " + hVar + ", interestedThreads: " + aVar.f10233b);
                }
                int i8 = i7 - 1;
                aVar.f10233b = i8;
                if (i8 == 0) {
                    a aVar2 = (a) this.f10230a.remove(hVar);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", key: " + hVar);
                    }
                    this.f10231b.b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f10232a.unlock();
    }
}
