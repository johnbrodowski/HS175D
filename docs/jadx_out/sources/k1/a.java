package k1;

import android.util.Log;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f8727a = new C0080a();

    static class b implements d {
        b() {
        }

        @Override // k1.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List b() {
            return new ArrayList();
        }
    }

    static class c implements g {
        c() {
        }

        @Override // k1.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    public interface d {
        Object b();
    }

    private static final class e implements Pools.Pool {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f8729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Pools.Pool f8730c;

        e(Pools.Pool pool, d dVar, g gVar) {
            this.f8730c = pool;
            this.f8728a = dVar;
            this.f8729b = gVar;
        }

        @Override // androidx.core.util.Pools.Pool
        public Object acquire() {
            Object objAcquire = this.f8730c.acquire();
            if (objAcquire == null) {
                objAcquire = this.f8728a.b();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + objAcquire.getClass());
                }
            }
            if (objAcquire instanceof f) {
                ((f) objAcquire).e().b(false);
            }
            return objAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(Object obj) {
            if (obj instanceof f) {
                ((f) obj).e().b(true);
            }
            this.f8729b.a(obj);
            return this.f8730c.release(obj);
        }
    }

    public interface f {
        k1.b e();
    }

    public interface g {
        void a(Object obj);
    }

    private static Pools.Pool a(Pools.Pool pool, d dVar) {
        return b(pool, dVar, c());
    }

    private static Pools.Pool b(Pools.Pool pool, d dVar, g gVar) {
        return new e(pool, dVar, gVar);
    }

    private static g c() {
        return f8727a;
    }

    public static Pools.Pool d(int i7, d dVar) {
        return a(new Pools.SimplePool(i7), dVar);
    }

    public static Pools.Pool e(int i7, d dVar) {
        return a(new Pools.SynchronizedPool(i7), dVar);
    }

    public static Pools.Pool f() {
        return g(20);
    }

    public static Pools.Pool g(int i7) {
        return b(new Pools.SynchronizedPool(i7), new b(), new c());
    }

    /* JADX INFO: renamed from: k1.a$a, reason: collision with other inner class name */
    static class C0080a implements g {
        C0080a() {
        }

        @Override // k1.a.g
        public void a(Object obj) {
        }
    }
}
