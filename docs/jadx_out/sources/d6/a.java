package d6;

import i5.s;
import java.util.concurrent.Callable;
import w5.l;
import w5.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final s f7667a = c6.a.h(new h());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final s f7668b = c6.a.e(new b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final s f7669c = c6.a.f(new c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final s f7670d = m.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final s f7671e = c6.a.g(new f());

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    static final class C0064a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f7672a = new w5.b();
    }

    static final class b implements Callable {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s call() {
            return C0064a.f7672a;
        }
    }

    static final class c implements Callable {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s call() {
            return d.f7673a;
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f7673a = new w5.c();
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f7674a = new w5.d();
    }

    static final class f implements Callable {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s call() {
            return e.f7674a;
        }
    }

    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f7675a = new l();
    }

    static final class h implements Callable {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s call() {
            return g.f7675a;
        }
    }

    public static s a() {
        return c6.a.r(f7668b);
    }

    public static s b() {
        return c6.a.t(f7669c);
    }

    public static s c() {
        return f7670d;
    }
}
