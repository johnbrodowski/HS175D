package t5;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {

    static final class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i5.l f11437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11438b;

        a(i5.l lVar, int i7) {
            this.f11437a = lVar;
            this.f11438b = i7;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a6.a call() {
            return this.f11437a.replay(this.f11438b);
        }
    }

    static final class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i5.l f11439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f11441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TimeUnit f11442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i5.s f11443e;

        b(i5.l lVar, int i7, long j7, TimeUnit timeUnit, i5.s sVar) {
            this.f11439a = lVar;
            this.f11440b = i7;
            this.f11441c = j7;
            this.f11442d = timeUnit;
            this.f11443e = sVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a6.a call() {
            return this.f11439a.replay(this.f11440b, this.f11441c, this.f11442d, this.f11443e);
        }
    }

    static final class c implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.n f11444a;

        c(n5.n nVar) {
            this.f11444a = nVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.p apply(Object obj) {
            return new b1((Iterable) this.f11444a.apply(obj));
        }
    }

    static final class d implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.c f11445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f11446b;

        d(n5.c cVar, Object obj) {
            this.f11445a = cVar;
            this.f11446b = obj;
        }

        @Override // n5.n
        public Object apply(Object obj) {
            return this.f11445a.apply(this.f11446b, obj);
        }
    }

    static final class e implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.c f11447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n5.n f11448b;

        e(n5.c cVar, n5.n nVar) {
            this.f11447a = cVar;
            this.f11448b = nVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.p apply(Object obj) {
            return new s1((i5.p) this.f11448b.apply(obj), new d(this.f11447a, obj));
        }
    }

    static final class f implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.n f11449a;

        f(n5.n nVar) {
            this.f11449a = nVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.p apply(Object obj) {
            return new g3((i5.p) this.f11449a.apply(obj), 1L).map(p5.a.l(obj)).defaultIfEmpty(obj);
        }
    }

    static final class g implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.n f11450a;

        g(n5.n nVar) {
            this.f11450a = nVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.l apply(Object obj) {
            return c6.a.o(new u5.b((i5.v) p5.b.e(this.f11450a.apply(obj), "The mapper returned a null value")));
        }
    }

    static final class h implements n5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11451a;

        h(i5.r rVar) {
            this.f11451a = rVar;
        }

        @Override // n5.a
        public void run() {
            this.f11451a.onComplete();
        }
    }

    static final class i implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11452a;

        i(i5.r rVar) {
            this.f11452a = rVar;
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            this.f11452a.onError(th);
        }
    }

    static final class j implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11453a;

        j(i5.r rVar) {
            this.f11453a = rVar;
        }

        @Override // n5.f
        public void accept(Object obj) {
            this.f11453a.onNext(obj);
        }
    }

    static final class k implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i5.l f11454a;

        k(i5.l lVar) {
            this.f11454a = lVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a6.a call() {
            return this.f11454a.replay();
        }
    }

    static final class l implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.n f11455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i5.s f11456b;

        l(n5.n nVar, i5.s sVar) {
            this.f11455a = nVar;
            this.f11456b = sVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.p apply(i5.l lVar) {
            return i5.l.wrap((i5.p) this.f11455a.apply(lVar)).observeOn(this.f11456b);
        }
    }

    static final class m implements n5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.b f11457a;

        m(n5.b bVar) {
            this.f11457a = bVar;
        }

        @Override // n5.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object obj, i5.e eVar) {
            this.f11457a.a(obj, eVar);
            return obj;
        }
    }

    static final class n implements n5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.f f11458a;

        n(n5.f fVar) {
            this.f11458a = fVar;
        }

        @Override // n5.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object obj, i5.e eVar) {
            this.f11458a.accept(eVar);
            return obj;
        }
    }

    static final class o implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i5.l f11459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f11461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i5.s f11462d;

        o(i5.l lVar, long j7, TimeUnit timeUnit, i5.s sVar) {
            this.f11459a = lVar;
            this.f11460b = j7;
            this.f11461c = timeUnit;
            this.f11462d = sVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a6.a call() {
            return this.f11459a.replay(this.f11460b, this.f11461c, this.f11462d);
        }
    }

    static final class p implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.n f11463a;

        p(n5.n nVar) {
            this.f11463a = nVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.p apply(List list) {
            return i5.l.zipIterable(list, this.f11463a, false, i5.l.bufferSize());
        }
    }

    private static n5.n a(n5.n nVar) {
        p5.b.e(nVar, "mapper is null");
        return new g(nVar);
    }

    public static n5.n b(n5.n nVar) {
        return new c(nVar);
    }

    public static n5.n c(n5.n nVar, n5.c cVar) {
        return new e(cVar, nVar);
    }

    public static n5.n d(n5.n nVar) {
        return new f(nVar);
    }

    public static n5.a e(i5.r rVar) {
        return new h(rVar);
    }

    public static n5.f f(i5.r rVar) {
        return new i(rVar);
    }

    public static n5.f g(i5.r rVar) {
        return new j(rVar);
    }

    public static Callable h(i5.l lVar) {
        return new k(lVar);
    }

    public static Callable i(i5.l lVar, int i7) {
        return new a(lVar, i7);
    }

    public static Callable j(i5.l lVar, int i7, long j7, TimeUnit timeUnit, i5.s sVar) {
        return new b(lVar, i7, j7, timeUnit, sVar);
    }

    public static Callable k(i5.l lVar, long j7, TimeUnit timeUnit, i5.s sVar) {
        return new o(lVar, j7, timeUnit, sVar);
    }

    public static n5.n l(n5.n nVar, i5.s sVar) {
        return new l(nVar, sVar);
    }

    public static n5.c m(n5.b bVar) {
        return new m(bVar);
    }

    public static n5.c n(n5.f fVar) {
        return new n(fVar);
    }

    public static i5.l o(i5.l lVar, n5.n nVar) {
        return lVar.switchMap(a(nVar), 1);
    }

    public static i5.l p(i5.l lVar, n5.n nVar) {
        return lVar.switchMapDelayError(a(nVar), 1);
    }

    public static n5.n q(n5.n nVar) {
        return new p(nVar);
    }
}
