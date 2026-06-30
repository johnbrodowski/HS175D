package i5;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import t5.a0;
import t5.a1;
import t5.a2;
import t5.a3;
import t5.a4;
import t5.b0;
import t5.b1;
import t5.b2;
import t5.b3;
import t5.b4;
import t5.c0;
import t5.c1;
import t5.c2;
import t5.c3;
import t5.c4;
import t5.d0;
import t5.d1;
import t5.d2;
import t5.d3;
import t5.d4;
import t5.e0;
import t5.e1;
import t5.e2;
import t5.e3;
import t5.e4;
import t5.f0;
import t5.f1;
import t5.f2;
import t5.f3;
import t5.g0;
import t5.g1;
import t5.g3;
import t5.h0;
import t5.h1;
import t5.h2;
import t5.h3;
import t5.i0;
import t5.i1;
import t5.i2;
import t5.i3;
import t5.j0;
import t5.j1;
import t5.j2;
import t5.j3;
import t5.k0;
import t5.k1;
import t5.k2;
import t5.k3;
import t5.l0;
import t5.l1;
import t5.l2;
import t5.l3;
import t5.m1;
import t5.m2;
import t5.m3;
import t5.n0;
import t5.n1;
import t5.n2;
import t5.n3;
import t5.o0;
import t5.o1;
import t5.o2;
import t5.o3;
import t5.p0;
import t5.p1;
import t5.p2;
import t5.p3;
import t5.q0;
import t5.q1;
import t5.q2;
import t5.q3;
import t5.r0;
import t5.r1;
import t5.r2;
import t5.r3;
import t5.s0;
import t5.s1;
import t5.s2;
import t5.s3;
import t5.t1;
import t5.t3;
import t5.u0;
import t5.u1;
import t5.u2;
import t5.u3;
import t5.v0;
import t5.v1;
import t5.v2;
import t5.v3;
import t5.w0;
import t5.w1;
import t5.w2;
import t5.w3;
import t5.x;
import t5.x0;
import t5.x1;
import t5.x2;
import t5.x3;
import t5.y;
import t5.y0;
import t5.y1;
import t5.y2;
import t5.y3;
import t5.z;
import t5.z0;
import t5.z1;
import t5.z2;
import t5.z3;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements p {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8520a;

        static {
            int[] iArr = new int[i5.a.values().length];
            f8520a = iArr;
            try {
                iArr[i5.a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8520a[i5.a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8520a[i5.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8520a[i5.a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private l a(n5.f fVar, n5.f fVar2, n5.a aVar, n5.a aVar2) {
        p5.b.e(fVar, "onNext is null");
        p5.b.e(fVar2, "onError is null");
        p5.b.e(aVar, "onComplete is null");
        p5.b.e(aVar2, "onAfterTerminate is null");
        return c6.a.o(new k0(this, fVar, fVar2, aVar, aVar2));
    }

    public static <T> l amb(Iterable<? extends p> iterable) {
        p5.b.e(iterable, "sources is null");
        return c6.a.o(new t5.h(null, iterable));
    }

    public static <T> l ambArray(p... pVarArr) {
        p5.b.e(pVarArr, "sources is null");
        int length = pVarArr.length;
        return length == 0 ? empty() : length == 1 ? wrap(pVarArr[0]) : c6.a.o(new t5.h(pVarArr, null));
    }

    private l b(long j7, TimeUnit timeUnit, p pVar, s sVar) {
        p5.b.e(timeUnit, "timeUnit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new q3(this, j7, timeUnit, sVar, pVar));
    }

    public static int bufferSize() {
        return f.b();
    }

    private l c(p pVar, n5.n nVar, p pVar2) {
        p5.b.e(nVar, "itemTimeoutIndicator is null");
        return c6.a.o(new p3(this, pVar, nVar, pVar2));
    }

    public static <T, R> l combineLatest(n5.n nVar, int i7, p... pVarArr) {
        return combineLatest(pVarArr, nVar, i7);
    }

    public static <T, R> l combineLatestDelayError(p[] pVarArr, n5.n nVar) {
        return combineLatestDelayError(pVarArr, nVar, bufferSize());
    }

    public static <T> l concat(Iterable<? extends p> iterable) {
        p5.b.e(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(p5.a.i(), bufferSize(), false);
    }

    public static <T> l concatArray(p... pVarArr) {
        return pVarArr.length == 0 ? empty() : pVarArr.length == 1 ? wrap(pVarArr[0]) : c6.a.o(new t5.u(fromArray(pVarArr), p5.a.i(), bufferSize(), z5.i.BOUNDARY));
    }

    public static <T> l concatArrayDelayError(p... pVarArr) {
        return pVarArr.length == 0 ? empty() : pVarArr.length == 1 ? wrap(pVarArr[0]) : concatDelayError(fromArray(pVarArr));
    }

    public static <T> l concatArrayEager(p... pVarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), pVarArr);
    }

    public static <T> l concatDelayError(Iterable<? extends p> iterable) {
        p5.b.e(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    public static <T> l concatEager(p pVar) {
        return concatEager(pVar, bufferSize(), bufferSize());
    }

    public static <T> l create(n nVar) {
        p5.b.e(nVar, "source is null");
        return c6.a.o(new y(nVar));
    }

    public static <T> l defer(Callable<? extends p> callable) {
        p5.b.e(callable, "supplier is null");
        return c6.a.o(new b0(callable));
    }

    public static <T> l empty() {
        return c6.a.o(p0.f11717a);
    }

    public static <T> l error(Callable<? extends Throwable> callable) {
        p5.b.e(callable, "errorSupplier is null");
        return c6.a.o(new q0(callable));
    }

    public static <T> l fromArray(T... tArr) {
        p5.b.e(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : c6.a.o(new y0(tArr));
    }

    public static <T> l fromCallable(Callable<? extends T> callable) {
        p5.b.e(callable, "supplier is null");
        return c6.a.o(new z0(callable));
    }

    public static <T> l fromFuture(Future<? extends T> future) {
        p5.b.e(future, "future is null");
        return c6.a.o(new a1(future, 0L, null));
    }

    public static <T> l fromIterable(Iterable<? extends T> iterable) {
        p5.b.e(iterable, "source is null");
        return c6.a.o(new b1(iterable));
    }

    public static <T> l fromPublisher(b7.a aVar) {
        p5.b.e(aVar, "publisher is null");
        return c6.a.o(new c1(aVar));
    }

    public static <T> l generate(n5.f fVar) {
        p5.b.e(fVar, "generator  is null");
        return generate(p5.a.s(), k1.n(fVar), p5.a.g());
    }

    public static l interval(long j7, long j8, TimeUnit timeUnit) {
        return interval(j7, j8, timeUnit, d6.a.a());
    }

    public static l intervalRange(long j7, long j8, long j9, long j10, TimeUnit timeUnit) {
        return intervalRange(j7, j8, j9, j10, timeUnit, d6.a.a());
    }

    public static <T> l just(T t7) {
        p5.b.e(t7, "The item is null");
        return c6.a.o(new o1(t7));
    }

    public static <T> l merge(Iterable<? extends p> iterable, int i7, int i8) {
        return fromIterable(iterable).flatMap(p5.a.i(), false, i7, i8);
    }

    public static <T> l mergeArray(int i7, int i8, p... pVarArr) {
        return fromArray(pVarArr).flatMap(p5.a.i(), false, i7, i8);
    }

    public static <T> l mergeArrayDelayError(int i7, int i8, p... pVarArr) {
        return fromArray(pVarArr).flatMap(p5.a.i(), true, i7, i8);
    }

    public static <T> l mergeDelayError(Iterable<? extends p> iterable) {
        return fromIterable(iterable).flatMap(p5.a.i(), true);
    }

    public static <T> l never() {
        return c6.a.o(v1.f12023a);
    }

    public static l range(int i7, int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i8);
        }
        if (i8 == 0) {
            return empty();
        }
        if (i8 == 1) {
            return just(Integer.valueOf(i7));
        }
        if (((long) i7) + ((long) (i8 - 1)) <= 2147483647L) {
            return c6.a.o(new b2(i7, i8));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    public static l rangeLong(long j7, long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j8);
        }
        if (j8 == 0) {
            return empty();
        }
        if (j8 == 1) {
            return just(Long.valueOf(j7));
        }
        long j9 = (j8 - 1) + j7;
        if (j7 <= 0 || j9 >= 0) {
            return c6.a.o(new c2(j7, j8));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    public static <T> t sequenceEqual(p pVar, p pVar2) {
        return sequenceEqual(pVar, pVar2, p5.b.d(), bufferSize());
    }

    public static <T> l switchOnNext(p pVar, int i7) {
        p5.b.e(pVar, "sources is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new f3(pVar, p5.a.i(), i7, false));
    }

    public static <T> l switchOnNextDelayError(p pVar) {
        return switchOnNextDelayError(pVar, bufferSize());
    }

    public static l timer(long j7, TimeUnit timeUnit) {
        return timer(j7, timeUnit, d6.a.a());
    }

    public static <T> l unsafeCreate(p pVar) {
        p5.b.e(pVar, "source is null");
        p5.b.e(pVar, "onSubscribe is null");
        if (pVar instanceof l) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return c6.a.o(new d1(pVar));
    }

    public static <T, D> l using(Callable<? extends D> callable, n5.n nVar, n5.f fVar) {
        return using(callable, nVar, fVar, true);
    }

    public static <T> l wrap(p pVar) {
        p5.b.e(pVar, "source is null");
        return pVar instanceof l ? c6.a.o((l) pVar) : c6.a.o(new d1(pVar));
    }

    public static <T, R> l zip(Iterable<? extends p> iterable, n5.n nVar) {
        p5.b.e(nVar, "zipper is null");
        p5.b.e(iterable, "sources is null");
        return c6.a.o(new d4(null, iterable, nVar, bufferSize(), false));
    }

    public static <T, R> l zipArray(n5.n nVar, boolean z7, int i7, p... pVarArr) {
        if (pVarArr.length == 0) {
            return empty();
        }
        p5.b.e(nVar, "zipper is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new d4(pVarArr, null, nVar, i7, z7));
    }

    public static <T, R> l zipIterable(Iterable<? extends p> iterable, n5.n nVar, boolean z7, int i7) {
        p5.b.e(nVar, "zipper is null");
        p5.b.e(iterable, "sources is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new d4(null, iterable, nVar, i7, z7));
    }

    public final t all(n5.p pVar) {
        p5.b.e(pVar, "predicate is null");
        return c6.a.p(new t5.g(this, pVar));
    }

    public final l ambWith(p pVar) {
        p5.b.e(pVar, "other is null");
        return ambArray(this, pVar);
    }

    public final t any(n5.p pVar) {
        p5.b.e(pVar, "predicate is null");
        return c6.a.p(new t5.j(this, pVar));
    }

    public final Object blockingFirst() {
        r5.e eVar = new r5.e();
        subscribe(eVar);
        Object objA = eVar.a();
        if (objA != null) {
            return objA;
        }
        throw new NoSuchElementException();
    }

    public final void blockingForEach(n5.f fVar) {
        Iterator<Object> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                fVar.accept(it.next());
            } catch (Throwable th) {
                m5.b.b(th);
                ((l5.b) it).dispose();
                throw z5.j.c(th);
            }
        }
    }

    public final Iterable<Object> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    public final Object blockingLast() {
        r5.f fVar = new r5.f();
        subscribe(fVar);
        Object objA = fVar.a();
        if (objA != null) {
            return objA;
        }
        throw new NoSuchElementException();
    }

    public final Iterable<Object> blockingLatest() {
        return new t5.c(this);
    }

    public final Iterable<Object> blockingMostRecent(Object obj) {
        return new t5.d(this, obj);
    }

    public final Iterable<Object> blockingNext() {
        return new t5.e(this);
    }

    public final Object blockingSingle() {
        Object objC = singleElement().c();
        if (objC != null) {
            return objC;
        }
        throw new NoSuchElementException();
    }

    public final void blockingSubscribe() {
        t5.k.a(this);
    }

    public final l buffer(int i7) {
        return buffer(i7, i7);
    }

    public final l cache() {
        return t5.q.d(this);
    }

    public final l cacheWithInitialCapacity(int i7) {
        return t5.q.e(this, i7);
    }

    public final <U> l cast(Class<U> cls) {
        p5.b.e(cls, "clazz is null");
        return map(p5.a.d(cls));
    }

    public final <U> t collect(Callable<? extends U> callable, n5.b bVar) {
        p5.b.e(callable, "initialValueSupplier is null");
        p5.b.e(bVar, "collector is null");
        return c6.a.p(new t5.s(this, callable, bVar));
    }

    public final <U> t collectInto(U u7, n5.b bVar) {
        p5.b.e(u7, "initialValue is null");
        return collect(p5.a.k(u7), bVar);
    }

    public final <R> l compose(q qVar) {
        h.c.a(p5.b.e(qVar, "composer is null"));
        throw null;
    }

    public final <R> l concatMap(n5.n nVar) {
        return concatMap(nVar, 2);
    }

    public final <R> l concatMapDelayError(n5.n nVar) {
        return concatMapDelayError(nVar, bufferSize(), true);
    }

    public final <R> l concatMapEager(n5.n nVar) {
        return concatMapEager(nVar, Integer.MAX_VALUE, bufferSize());
    }

    public final <R> l concatMapEagerDelayError(n5.n nVar, boolean z7) {
        return concatMapEagerDelayError(nVar, Integer.MAX_VALUE, bufferSize(), z7);
    }

    public final <U> l concatMapIterable(n5.n nVar) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.o(new x0(this, nVar));
    }

    public final l concatWith(p pVar) {
        p5.b.e(pVar, "other is null");
        return concat(this, pVar);
    }

    public final t contains(Object obj) {
        p5.b.e(obj, "element is null");
        return any(p5.a.h(obj));
    }

    public final t count() {
        return c6.a.p(new x(this));
    }

    public final <U> l debounce(n5.n nVar) {
        p5.b.e(nVar, "debounceSelector is null");
        return c6.a.o(new z(this, nVar));
    }

    public final l defaultIfEmpty(Object obj) {
        p5.b.e(obj, "defaultItem is null");
        return switchIfEmpty(just(obj));
    }

    public final <U> l delay(n5.n nVar) {
        p5.b.e(nVar, "itemDelay is null");
        return flatMap(k1.d(nVar));
    }

    public final <U> l delaySubscription(p pVar) {
        p5.b.e(pVar, "other is null");
        return c6.a.o(new d0(this, pVar));
    }

    public final <T2> l dematerialize() {
        return c6.a.o(new e0(this));
    }

    public final l distinct() {
        return distinct(p5.a.i(), p5.a.f());
    }

    public final l distinctUntilChanged() {
        return distinctUntilChanged(p5.a.i());
    }

    public final l doAfterNext(n5.f fVar) {
        p5.b.e(fVar, "onAfterNext is null");
        return c6.a.o(new i0(this, fVar));
    }

    public final l doAfterTerminate(n5.a aVar) {
        p5.b.e(aVar, "onFinally is null");
        return a(p5.a.g(), p5.a.g(), p5.a.f10075c, aVar);
    }

    public final l doFinally(n5.a aVar) {
        p5.b.e(aVar, "onFinally is null");
        return c6.a.o(new j0(this, aVar));
    }

    public final l doOnComplete(n5.a aVar) {
        return a(p5.a.g(), p5.a.g(), aVar, p5.a.f10075c);
    }

    public final l doOnDispose(n5.a aVar) {
        return doOnLifecycle(p5.a.g(), aVar);
    }

    public final l doOnEach(n5.f fVar) {
        p5.b.e(fVar, "consumer is null");
        return a(p5.a.r(fVar), p5.a.q(fVar), p5.a.p(fVar), p5.a.f10075c);
    }

    public final l doOnError(n5.f fVar) {
        n5.f fVarG = p5.a.g();
        n5.a aVar = p5.a.f10075c;
        return a(fVarG, fVar, aVar, aVar);
    }

    public final l doOnLifecycle(n5.f fVar, n5.a aVar) {
        p5.b.e(fVar, "onSubscribe is null");
        p5.b.e(aVar, "onDispose is null");
        return c6.a.o(new l0(this, fVar, aVar));
    }

    public final l doOnNext(n5.f fVar) {
        n5.f fVarG = p5.a.g();
        n5.a aVar = p5.a.f10075c;
        return a(fVar, fVarG, aVar, aVar);
    }

    public final l doOnSubscribe(n5.f fVar) {
        return doOnLifecycle(fVar, p5.a.f10075c);
    }

    public final l doOnTerminate(n5.a aVar) {
        p5.b.e(aVar, "onTerminate is null");
        return a(p5.a.g(), p5.a.a(aVar), aVar, p5.a.f10075c);
    }

    public final h elementAt(long j7) {
        if (j7 >= 0) {
            return c6.a.n(new n0(this, j7));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j7);
    }

    public final t elementAtOrError(long j7) {
        if (j7 >= 0) {
            return c6.a.p(new o0(this, j7, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j7);
    }

    public final l filter(n5.p pVar) {
        p5.b.e(pVar, "predicate is null");
        return c6.a.o(new r0(this, pVar));
    }

    public final t first(Object obj) {
        return elementAt(0L, obj);
    }

    public final h firstElement() {
        return elementAt(0L);
    }

    public final t firstOrError() {
        return elementAtOrError(0L);
    }

    public final <R> l flatMap(n5.n nVar) {
        return flatMap(nVar, false);
    }

    public final b flatMapCompletable(n5.n nVar) {
        return flatMapCompletable(nVar, false);
    }

    public final <U> l flatMapIterable(n5.n nVar) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.o(new x0(this, nVar));
    }

    public final <R> l flatMapMaybe(n5.n nVar) {
        return flatMapMaybe(nVar, false);
    }

    public final <R> l flatMapSingle(n5.n nVar) {
        return flatMapSingle(nVar, false);
    }

    public final l5.b forEach(n5.f fVar) {
        return subscribe(fVar);
    }

    public final l5.b forEachWhile(n5.p pVar) {
        return forEachWhile(pVar, p5.a.f10078f, p5.a.f10075c);
    }

    public final <K> l groupBy(n5.n nVar) {
        return groupBy(nVar, p5.a.i(), false, bufferSize());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> l groupJoin(p pVar, n5.n nVar, n5.n nVar2, n5.c cVar) {
        p5.b.e(pVar, "other is null");
        p5.b.e(nVar, "leftEnd is null");
        p5.b.e(nVar2, "rightEnd is null");
        p5.b.e(cVar, "resultSelector is null");
        return c6.a.o(new g1(this, pVar, nVar, nVar2, cVar));
    }

    public final l hide() {
        return c6.a.o(new h1(this));
    }

    public final b ignoreElements() {
        return c6.a.l(new j1(this));
    }

    public final t isEmpty() {
        return all(p5.a.b());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> l join(p pVar, n5.n nVar, n5.n nVar2, n5.c cVar) {
        p5.b.e(pVar, "other is null");
        p5.b.e(nVar, "leftEnd is null");
        p5.b.e(nVar2, "rightEnd is null");
        p5.b.e(cVar, "resultSelector is null");
        return c6.a.o(new n1(this, pVar, nVar, nVar2, cVar));
    }

    public final t last(Object obj) {
        p5.b.e(obj, "defaultItem is null");
        return c6.a.p(new q1(this, obj));
    }

    public final h lastElement() {
        return c6.a.n(new p1(this));
    }

    public final t lastOrError() {
        return c6.a.p(new q1(this, null));
    }

    public final <R> l lift(o oVar) {
        p5.b.e(oVar, "onLift is null");
        return c6.a.o(new r1(this, oVar));
    }

    public final <R> l map(n5.n nVar) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.o(new s1(this, nVar));
    }

    public final l materialize() {
        return c6.a.o(new u1(this));
    }

    public final l mergeWith(p pVar) {
        p5.b.e(pVar, "other is null");
        return merge(this, pVar);
    }

    public final l observeOn(s sVar) {
        return observeOn(sVar, false, bufferSize());
    }

    public final <U> l ofType(Class<U> cls) {
        p5.b.e(cls, "clazz is null");
        return filter(p5.a.j(cls)).cast(cls);
    }

    public final l onErrorResumeNext(n5.n nVar) {
        p5.b.e(nVar, "resumeFunction is null");
        return c6.a.o(new x1(this, nVar, false));
    }

    public final l onErrorReturn(n5.n nVar) {
        p5.b.e(nVar, "valueSupplier is null");
        return c6.a.o(new y1(this, nVar));
    }

    public final l onErrorReturnItem(Object obj) {
        p5.b.e(obj, "item is null");
        return onErrorReturn(p5.a.l(obj));
    }

    public final l onExceptionResumeNext(p pVar) {
        p5.b.e(pVar, "next is null");
        return c6.a.o(new x1(this, p5.a.l(pVar), true));
    }

    public final l onTerminateDetach() {
        return c6.a.o(new f0(this));
    }

    public final a6.a publish() {
        return z1.f(this);
    }

    public final h reduce(n5.c cVar) {
        p5.b.e(cVar, "reducer is null");
        return c6.a.n(new d2(this, cVar));
    }

    public final <R> t reduceWith(Callable<R> callable, n5.c cVar) {
        p5.b.e(callable, "seedSupplier is null");
        p5.b.e(cVar, "reducer is null");
        return c6.a.p(new f2(this, callable, cVar));
    }

    public final l repeat() {
        return repeat(Long.MAX_VALUE);
    }

    public final l repeatUntil(n5.e eVar) {
        p5.b.e(eVar, "stop is null");
        return c6.a.o(new i2(this, eVar));
    }

    public final l repeatWhen(n5.n nVar) {
        p5.b.e(nVar, "handler is null");
        return c6.a.o(new j2(this, nVar));
    }

    public final a6.a replay() {
        return k2.j(this);
    }

    public final l retry() {
        return retry(Long.MAX_VALUE, p5.a.c());
    }

    public final l retryUntil(n5.e eVar) {
        p5.b.e(eVar, "stop is null");
        return retry(Long.MAX_VALUE, p5.a.t(eVar));
    }

    public final l retryWhen(n5.n nVar) {
        p5.b.e(nVar, "handler is null");
        return c6.a.o(new n2(this, nVar));
    }

    public final void safeSubscribe(r rVar) {
        p5.b.e(rVar, "s is null");
        if (rVar instanceof b6.d) {
            subscribe(rVar);
        } else {
            subscribe(new b6.d(rVar));
        }
    }

    public final l sample(long j7, TimeUnit timeUnit) {
        return sample(j7, timeUnit, d6.a.a());
    }

    public final l scan(n5.c cVar) {
        p5.b.e(cVar, "accumulator is null");
        return c6.a.o(new r2(this, cVar));
    }

    public final <R> l scanWith(Callable<R> callable, n5.c cVar) {
        p5.b.e(callable, "seedSupplier is null");
        p5.b.e(cVar, "accumulator is null");
        return c6.a.o(new s2(this, callable, cVar));
    }

    public final l serialize() {
        return c6.a.o(new v2(this));
    }

    public final l share() {
        return publish().e();
    }

    public final t single(Object obj) {
        p5.b.e(obj, "defaultItem is null");
        return c6.a.p(new x2(this, obj));
    }

    public final h singleElement() {
        return c6.a.n(new w2(this));
    }

    public final t singleOrError() {
        return c6.a.p(new x2(this, null));
    }

    public final l skip(long j7) {
        return j7 <= 0 ? c6.a.o(this) : c6.a.o(new y2(this, j7));
    }

    public final l skipLast(int i7) {
        if (i7 >= 0) {
            return i7 == 0 ? c6.a.o(this) : c6.a.o(new z2(this, i7));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i7);
    }

    public final <U> l skipUntil(p pVar) {
        p5.b.e(pVar, "other is null");
        return c6.a.o(new b3(this, pVar));
    }

    public final l skipWhile(n5.p pVar) {
        p5.b.e(pVar, "predicate is null");
        return c6.a.o(new c3(this, pVar));
    }

    public final l sorted() {
        return toList().f().map(p5.a.m(p5.a.n())).flatMapIterable(p5.a.i());
    }

    public final l startWith(Iterable<Object> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    public final l startWithArray(Object... objArr) {
        l lVarFromArray = fromArray(objArr);
        return lVarFromArray == empty() ? c6.a.o(this) : concatArray(lVarFromArray, this);
    }

    public final l5.b subscribe() {
        return subscribe(p5.a.g(), p5.a.f10078f, p5.a.f10075c, p5.a.g());
    }

    protected abstract void subscribeActual(r rVar);

    public final l subscribeOn(s sVar) {
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new d3(this, sVar));
    }

    public final <E extends r> E subscribeWith(E e8) {
        subscribe(e8);
        return e8;
    }

    public final l switchIfEmpty(p pVar) {
        p5.b.e(pVar, "other is null");
        return c6.a.o(new e3(this, pVar));
    }

    public final <R> l switchMap(n5.n nVar) {
        return switchMap(nVar, bufferSize());
    }

    public final <R> l switchMapDelayError(n5.n nVar) {
        return switchMapDelayError(nVar, bufferSize());
    }

    public final <R> l switchMapSingle(n5.n nVar) {
        return k1.o(this, nVar);
    }

    public final <R> l switchMapSingleDelayError(n5.n nVar) {
        return k1.p(this, nVar);
    }

    public final l take(long j7) {
        if (j7 >= 0) {
            return c6.a.o(new g3(this, j7));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j7);
    }

    public final l takeLast(int i7) {
        if (i7 >= 0) {
            return i7 == 0 ? c6.a.o(new i1(this)) : i7 == 1 ? c6.a.o(new i3(this)) : c6.a.o(new h3(this, i7));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i7);
    }

    public final <U> l takeUntil(p pVar) {
        p5.b.e(pVar, "other is null");
        return c6.a.o(new k3(this, pVar));
    }

    public final l takeWhile(n5.p pVar) {
        p5.b.e(pVar, "predicate is null");
        return c6.a.o(new m3(this, pVar));
    }

    public final b6.f test() {
        b6.f fVar = new b6.f();
        subscribe(fVar);
        return fVar;
    }

    public final l throttleFirst(long j7, TimeUnit timeUnit) {
        return throttleFirst(j7, timeUnit, d6.a.a());
    }

    public final l throttleLast(long j7, TimeUnit timeUnit) {
        return sample(j7, timeUnit);
    }

    public final l throttleWithTimeout(long j7, TimeUnit timeUnit) {
        return debounce(j7, timeUnit);
    }

    public final l timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, d6.a.a());
    }

    public final <V> l timeout(n5.n nVar) {
        return c(null, nVar, null);
    }

    public final l timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, d6.a.a());
    }

    public final <R> R to(n5.n nVar) {
        try {
            return (R) ((n5.n) p5.b.e(nVar, "converter is null")).apply(this);
        } catch (Throwable th) {
            m5.b.b(th);
            throw z5.j.c(th);
        }
    }

    public final f toFlowable(i5.a aVar) {
        s5.b bVar = new s5.b(this);
        int i7 = a.f8520a[aVar.ordinal()];
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? bVar.c() : c6.a.m(new s5.e(bVar)) : bVar : bVar.f() : bVar.e();
    }

    public final Future<Object> toFuture() {
        return (Future) subscribeWith(new r5.m());
    }

    public final t toList() {
        return toList(16);
    }

    public final <K> t toMap(n5.n nVar) {
        p5.b.e(nVar, "keySelector is null");
        return collect(z5.l.a(), p5.a.D(nVar));
    }

    public final <K> t toMultimap(n5.n nVar) {
        return toMultimap(nVar, p5.a.i(), z5.l.a(), z5.b.c());
    }

    public final t toSortedList() {
        return toSortedList(p5.a.o());
    }

    public final l unsubscribeOn(s sVar) {
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new u3(this, sVar));
    }

    public final l window(long j7) {
        return window(j7, j7, bufferSize());
    }

    public final <U, R> l withLatestFrom(p pVar, n5.c cVar) {
        p5.b.e(pVar, "other is null");
        p5.b.e(cVar, "combiner is null");
        return c6.a.o(new b4(this, cVar, pVar));
    }

    public final <U, R> l zipWith(Iterable<U> iterable, n5.c cVar) {
        p5.b.e(iterable, "other is null");
        p5.b.e(cVar, "zipper is null");
        return c6.a.o(new e4(this, iterable, cVar));
    }

    public static <T, R> l combineLatest(Iterable<? extends p> iterable, n5.n nVar) {
        return combineLatest(iterable, nVar, bufferSize());
    }

    public static <T, R> l combineLatestDelayError(n5.n nVar, int i7, p... pVarArr) {
        return combineLatestDelayError(pVarArr, nVar, i7);
    }

    public static <T> l concatArrayEager(int i7, int i8, p... pVarArr) {
        return fromArray(pVarArr).concatMapEagerDelayError(p5.a.i(), i7, i8, false);
    }

    public static <T> l concatEager(p pVar, int i7, int i8) {
        p5.b.e(Integer.valueOf(i7), "maxConcurrency is null");
        p5.b.e(Integer.valueOf(i8), "prefetch is null");
        return wrap(pVar).concatMapEager(p5.a.i(), i7, i8);
    }

    public static l interval(long j7, long j8, TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new l1(Math.max(0L, j7), Math.max(0L, j8), timeUnit, sVar));
    }

    public static l intervalRange(long j7, long j8, long j9, long j10, TimeUnit timeUnit, s sVar) {
        if (j8 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j8);
        }
        if (j8 == 0) {
            return empty().delay(j9, timeUnit, sVar);
        }
        long j11 = j7 + (j8 - 1);
        if (j7 > 0 && j11 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new m1(j7, j11, Math.max(0L, j9), Math.max(0L, j10), timeUnit, sVar));
    }

    public static <T> l merge(Iterable<? extends p> iterable) {
        return fromIterable(iterable).flatMap(p5.a.i());
    }

    public static <T> l mergeArray(p... pVarArr) {
        return fromArray(pVarArr).flatMap(p5.a.i(), pVarArr.length);
    }

    public static <T> l mergeArrayDelayError(p... pVarArr) {
        return fromArray(pVarArr).flatMap(p5.a.i(), true, pVarArr.length);
    }

    public static <T> l mergeDelayError(Iterable<? extends p> iterable, int i7, int i8) {
        return fromIterable(iterable).flatMap(p5.a.i(), true, i7, i8);
    }

    public static <T> t sequenceEqual(p pVar, p pVar2, n5.d dVar) {
        return sequenceEqual(pVar, pVar2, dVar, bufferSize());
    }

    public static <T> l switchOnNextDelayError(p pVar, int i7) {
        p5.b.e(pVar, "sources is null");
        p5.b.f(i7, "prefetch");
        return c6.a.o(new f3(pVar, p5.a.i(), i7, true));
    }

    public static l timer(long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new r3(Math.max(j7, 0L), timeUnit, sVar));
    }

    public static <T, D> l using(Callable<? extends D> callable, n5.n nVar, n5.f fVar, boolean z7) {
        p5.b.e(callable, "resourceSupplier is null");
        p5.b.e(nVar, "sourceSupplier is null");
        p5.b.e(fVar, "disposer is null");
        return c6.a.o(new v3(callable, nVar, fVar, z7));
    }

    public final Iterable<Object> blockingIterable(int i7) {
        p5.b.f(i7, "bufferSize");
        return new t5.b(this, i7);
    }

    public final void blockingSubscribe(n5.f fVar) {
        t5.k.c(this, fVar, p5.a.f10078f, p5.a.f10075c);
    }

    public final l buffer(int i7, int i8) {
        return buffer(i7, i8, z5.b.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l concatMap(n5.n nVar, int i7) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "prefetch");
        if (!(this instanceof q5.d)) {
            return c6.a.o(new t5.u(this, nVar, i7, z5.i.IMMEDIATE));
        }
        Object objCall = ((q5.d) this).call();
        return objCall == null ? empty() : q2.a(objCall, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l concatMapDelayError(n5.n nVar, int i7, boolean z7) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "prefetch");
        if (!(this instanceof q5.d)) {
            return c6.a.o(new t5.u(this, nVar, i7, z7 ? z5.i.END : z5.i.BOUNDARY));
        }
        Object objCall = ((q5.d) this).call();
        return objCall == null ? empty() : q2.a(objCall, nVar);
    }

    public final <R> l concatMapEager(n5.n nVar, int i7, int i8) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "maxConcurrency");
        p5.b.f(i8, "prefetch");
        return c6.a.o(new t5.v(this, nVar, z5.i.IMMEDIATE, i7, i8));
    }

    public final <R> l concatMapEagerDelayError(n5.n nVar, int i7, int i8, boolean z7) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "maxConcurrency");
        p5.b.f(i8, "prefetch");
        return c6.a.o(new t5.v(this, nVar, z7 ? z5.i.END : z5.i.BOUNDARY, i7, i8));
    }

    public final <K> l distinct(n5.n nVar) {
        return distinct(nVar, p5.a.f());
    }

    public final <K> l distinctUntilChanged(n5.n nVar) {
        p5.b.e(nVar, "keySelector is null");
        return c6.a.o(new h0(this, nVar, p5.b.d()));
    }

    public final <R> l flatMap(n5.n nVar, boolean z7) {
        return flatMap(nVar, z7, Integer.MAX_VALUE);
    }

    public final b flatMapCompletable(n5.n nVar, boolean z7) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.l(new u0(this, nVar, z7));
    }

    public final <R> l flatMapMaybe(n5.n nVar, boolean z7) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.o(new v0(this, nVar, z7));
    }

    public final <R> l flatMapSingle(n5.n nVar, boolean z7) {
        p5.b.e(nVar, "mapper is null");
        return c6.a.o(new w0(this, nVar, z7));
    }

    public final l5.b forEachWhile(n5.p pVar, n5.f fVar) {
        return forEachWhile(pVar, fVar, p5.a.f10075c);
    }

    public final <K> l groupBy(n5.n nVar, boolean z7) {
        return groupBy(nVar, p5.a.i(), z7, bufferSize());
    }

    public final l observeOn(s sVar, boolean z7) {
        return observeOn(sVar, z7, bufferSize());
    }

    public final <R> l publish(n5.n nVar) {
        p5.b.e(nVar, "selector is null");
        return c6.a.o(new a2(this, nVar));
    }

    public final l repeat(long j7) {
        if (j7 >= 0) {
            return j7 == 0 ? empty() : c6.a.o(new h2(this, j7));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j7);
    }

    public final <R> l replay(n5.n nVar) {
        p5.b.e(nVar, "selector is null");
        return k2.k(k1.h(this), nVar);
    }

    public final l retry(n5.d dVar) {
        p5.b.e(dVar, "predicate is null");
        return c6.a.o(new l2(this, dVar));
    }

    public final l sample(long j7, TimeUnit timeUnit, boolean z7) {
        return sample(j7, timeUnit, d6.a.a(), z7);
    }

    public final l sorted(Comparator<Object> comparator) {
        p5.b.e(comparator, "sortFunction is null");
        return toList().f().map(p5.a.m(comparator)).flatMapIterable(p5.a.i());
    }

    public final l startWith(p pVar) {
        p5.b.e(pVar, "other is null");
        return concatArray(pVar, this);
    }

    public final l5.b subscribe(n5.f fVar) {
        return subscribe(fVar, p5.a.f10078f, p5.a.f10075c, p5.a.g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l switchMap(n5.n nVar, int i7) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "bufferSize");
        if (!(this instanceof q5.d)) {
            return c6.a.o(new f3(this, nVar, i7, false));
        }
        Object objCall = ((q5.d) this).call();
        return objCall == null ? empty() : q2.a(objCall, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l switchMapDelayError(n5.n nVar, int i7) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "bufferSize");
        if (!(this instanceof q5.d)) {
            return c6.a.o(new f3(this, nVar, i7, true));
        }
        Object objCall = ((q5.d) this).call();
        return objCall == null ? empty() : q2.a(objCall, nVar);
    }

    public final l throttleFirst(long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new n3(this, j7, timeUnit, sVar));
    }

    public final l throttleLast(long j7, TimeUnit timeUnit, s sVar) {
        return sample(j7, timeUnit, sVar);
    }

    public final l throttleWithTimeout(long j7, TimeUnit timeUnit, s sVar) {
        return debounce(j7, timeUnit, sVar);
    }

    public final l timeInterval(s sVar) {
        return timeInterval(TimeUnit.MILLISECONDS, sVar);
    }

    public final <V> l timeout(n5.n nVar, p pVar) {
        p5.b.e(pVar, "other is null");
        return c(null, nVar, pVar);
    }

    public final l timestamp(s sVar) {
        return timestamp(TimeUnit.MILLISECONDS, sVar);
    }

    public final t toList(int i7) {
        p5.b.f(i7, "capacityHint");
        return c6.a.p(new t3(this, i7));
    }

    public final t toSortedList(Comparator<Object> comparator) {
        p5.b.e(comparator, "comparator is null");
        return toList().d(p5.a.m(comparator));
    }

    public final l window(long j7, long j8) {
        return window(j7, j8, bufferSize());
    }

    public static <T, R> l combineLatest(Iterable<? extends p> iterable, n5.n nVar, int i7) {
        p5.b.e(iterable, "sources is null");
        p5.b.e(nVar, "combiner is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new t5.t(null, iterable, nVar, i7 << 1, false));
    }

    public static <T, R> l combineLatestDelayError(p[] pVarArr, n5.n nVar, int i7) {
        p5.b.f(i7, "bufferSize");
        p5.b.e(nVar, "combiner is null");
        if (pVarArr.length == 0) {
            return empty();
        }
        return c6.a.o(new t5.t(pVarArr, null, nVar, i7 << 1, true));
    }

    public static <T> l concat(p pVar) {
        return concat(pVar, bufferSize());
    }

    public static <T> l concatDelayError(p pVar) {
        return concatDelayError(pVar, bufferSize(), true);
    }

    public static <T> l error(Throwable th) {
        p5.b.e(th, "e is null");
        return error((Callable<? extends Throwable>) p5.a.k(th));
    }

    public static <T> l fromFuture(Future<? extends T> future, long j7, TimeUnit timeUnit) {
        p5.b.e(future, "future is null");
        p5.b.e(timeUnit, "unit is null");
        return c6.a.o(new a1(future, j7, timeUnit));
    }

    public static <T, S> l generate(Callable<S> callable, n5.b bVar) {
        p5.b.e(bVar, "generator  is null");
        return generate(callable, k1.m(bVar), p5.a.g());
    }

    public static <T> l just(T t7, T t8) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        return fromArray(t7, t8);
    }

    public static <T> l merge(Iterable<? extends p> iterable, int i7) {
        return fromIterable(iterable).flatMap(p5.a.i(), i7);
    }

    public static <T> l mergeDelayError(Iterable<? extends p> iterable, int i7) {
        return fromIterable(iterable).flatMap(p5.a.i(), true, i7);
    }

    public static <T> t sequenceEqual(p pVar, p pVar2, n5.d dVar, int i7) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(dVar, "isEqual is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.p(new u2(pVar, pVar2, dVar, i7));
    }

    public final Object blockingSingle(Object obj) {
        return single(obj).c();
    }

    public final void blockingSubscribe(n5.f fVar, n5.f fVar2) {
        t5.k.c(this, fVar, fVar2, p5.a.f10075c);
    }

    public final <U extends Collection<Object>> l buffer(int i7, int i8, Callable<U> callable) {
        p5.b.f(i7, "count");
        p5.b.f(i8, "skip");
        p5.b.e(callable, "bufferSupplier is null");
        return c6.a.o(new t5.l(this, i7, i8, callable));
    }

    public final <U> l concatMapIterable(n5.n nVar, int i7) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "prefetch");
        return concatMap(k1.b(nVar), i7);
    }

    public final l debounce(long j7, TimeUnit timeUnit) {
        return debounce(j7, timeUnit, d6.a.a());
    }

    public final l delay(long j7, TimeUnit timeUnit) {
        return delay(j7, timeUnit, d6.a.a(), false);
    }

    public final l delaySubscription(long j7, TimeUnit timeUnit) {
        return delaySubscription(j7, timeUnit, d6.a.a());
    }

    public final <K> l distinct(n5.n nVar, Callable<? extends Collection<? super K>> callable) {
        p5.b.e(nVar, "keySelector is null");
        p5.b.e(callable, "collectionSupplier is null");
        return c6.a.o(new g0(this, nVar, callable));
    }

    public final l doOnEach(r rVar) {
        p5.b.e(rVar, "observer is null");
        return a(k1.g(rVar), k1.f(rVar), k1.e(rVar), p5.a.f10075c);
    }

    public final t elementAt(long j7, Object obj) {
        if (j7 >= 0) {
            p5.b.e(obj, "defaultItem is null");
            return c6.a.p(new o0(this, j7, obj));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j7);
    }

    public final <R> l flatMap(n5.n nVar, boolean z7, int i7) {
        return flatMap(nVar, z7, i7, bufferSize());
    }

    public final <U, V> l flatMapIterable(n5.n nVar, n5.c cVar) {
        p5.b.e(nVar, "mapper is null");
        p5.b.e(cVar, "resultSelector is null");
        return flatMap(k1.b(nVar), cVar, false, bufferSize(), bufferSize());
    }

    public final l5.b forEachWhile(n5.p pVar, n5.f fVar, n5.a aVar) {
        p5.b.e(pVar, "onNext is null");
        p5.b.e(fVar, "onError is null");
        p5.b.e(aVar, "onComplete is null");
        r5.k kVar = new r5.k(pVar, fVar, aVar);
        subscribe(kVar);
        return kVar;
    }

    public final <K, V> l groupBy(n5.n nVar, n5.n nVar2) {
        return groupBy(nVar, nVar2, false, bufferSize());
    }

    public final l observeOn(s sVar, boolean z7, int i7) {
        p5.b.e(sVar, "scheduler is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new w1(this, sVar, z7, i7));
    }

    public final l onErrorResumeNext(p pVar) {
        p5.b.e(pVar, "next is null");
        return onErrorResumeNext(p5.a.l(pVar));
    }

    public final <R> t reduce(R r7, n5.c cVar) {
        p5.b.e(r7, "seed is null");
        p5.b.e(cVar, "reducer is null");
        return c6.a.p(new e2(this, r7, cVar));
    }

    public final l sample(long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new o2(this, j7, timeUnit, sVar, false));
    }

    public final <R> l scan(R r7, n5.c cVar) {
        p5.b.e(r7, "seed is null");
        return scanWith(p5.a.k(r7), cVar);
    }

    public final l skip(long j7, TimeUnit timeUnit) {
        return skipUntil(timer(j7, timeUnit));
    }

    public final l5.b subscribe(n5.f fVar, n5.f fVar2) {
        return subscribe(fVar, fVar2, p5.a.f10075c, p5.a.g());
    }

    public final l take(long j7, TimeUnit timeUnit) {
        return takeUntil(timer(j7, timeUnit));
    }

    public final l takeUntil(n5.p pVar) {
        p5.b.e(pVar, "predicate is null");
        return c6.a.o(new l3(this, pVar));
    }

    public final b6.f test(boolean z7) {
        b6.f fVar = new b6.f();
        if (z7) {
            fVar.dispose();
        }
        subscribe(fVar);
        return fVar;
    }

    public final l timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, d6.a.a());
    }

    public final l timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, d6.a.a());
    }

    public final <K, V> t toMap(n5.n nVar, n5.n nVar2) {
        p5.b.e(nVar, "keySelector is null");
        p5.b.e(nVar2, "valueSelector is null");
        return collect(z5.l.a(), p5.a.E(nVar, nVar2));
    }

    public final l window(long j7, long j8, int i7) {
        p5.b.g(j7, "count");
        p5.b.g(j8, "skip");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new w3(this, j7, j8, i7));
    }

    public static <T> l concat(p pVar, int i7) {
        p5.b.e(pVar, "sources is null");
        p5.b.f(i7, "prefetch");
        return c6.a.o(new t5.u(pVar, p5.a.i(), i7, z5.i.IMMEDIATE));
    }

    public static <T> l concatDelayError(p pVar, int i7, boolean z7) {
        p5.b.e(pVar, "sources is null");
        p5.b.f(i7, "prefetch is null");
        return c6.a.o(new t5.u(pVar, p5.a.i(), i7, z7 ? z5.i.END : z5.i.BOUNDARY));
    }

    public static <T> l merge(p pVar) {
        p5.b.e(pVar, "sources is null");
        return c6.a.o(new s0(pVar, p5.a.i(), false, Integer.MAX_VALUE, bufferSize()));
    }

    public static <T> l mergeDelayError(p pVar) {
        p5.b.e(pVar, "sources is null");
        return c6.a.o(new s0(pVar, p5.a.i(), true, Integer.MAX_VALUE, bufferSize()));
    }

    public static <T> l switchOnNext(p pVar) {
        return switchOnNext(pVar, bufferSize());
    }

    public static <T, R> l zip(p pVar, n5.n nVar) {
        p5.b.e(nVar, "zipper is null");
        p5.b.e(pVar, "sources is null");
        return c6.a.o(new s3(pVar, 16).flatMap(k1.q(nVar)));
    }

    public final void blockingSubscribe(n5.f fVar, n5.f fVar2, n5.a aVar) {
        t5.k.c(this, fVar, fVar2, aVar);
    }

    public final l debounce(long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new a0(this, j7, timeUnit, sVar));
    }

    public final l delay(long j7, TimeUnit timeUnit, boolean z7) {
        return delay(j7, timeUnit, d6.a.a(), z7);
    }

    public final l delaySubscription(long j7, TimeUnit timeUnit, s sVar) {
        return delaySubscription(timer(j7, timeUnit, sVar));
    }

    public final l distinctUntilChanged(n5.d dVar) {
        p5.b.e(dVar, "comparer is null");
        return c6.a.o(new h0(this, p5.a.i(), dVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l flatMap(n5.n nVar, boolean z7, int i7, int i8) {
        p5.b.e(nVar, "mapper is null");
        p5.b.f(i7, "maxConcurrency");
        p5.b.f(i8, "bufferSize");
        if (this instanceof q5.d) {
            Object objCall = ((q5.d) this).call();
            if (objCall == null) {
                return empty();
            }
            return q2.a(objCall, nVar);
        }
        return c6.a.o(new s0(this, nVar, z7, i7, i8));
    }

    public final <K, V> l groupBy(n5.n nVar, n5.n nVar2, boolean z7) {
        return groupBy(nVar, nVar2, z7, bufferSize());
    }

    public final <R> l replay(n5.n nVar, int i7) {
        p5.b.e(nVar, "selector is null");
        p5.b.f(i7, "bufferSize");
        return k2.k(k1.i(this, i7), nVar);
    }

    public final l retry(long j7) {
        return retry(j7, p5.a.c());
    }

    public final l skip(long j7, TimeUnit timeUnit, s sVar) {
        return skipUntil(timer(j7, timeUnit, sVar));
    }

    public final l skipLast(long j7, TimeUnit timeUnit) {
        return skipLast(j7, timeUnit, d6.a.c(), false, bufferSize());
    }

    public final l startWith(Object obj) {
        p5.b.e(obj, "item is null");
        return concatArray(just(obj), this);
    }

    public final l5.b subscribe(n5.f fVar, n5.f fVar2, n5.a aVar) {
        return subscribe(fVar, fVar2, aVar, p5.a.g());
    }

    public final l take(long j7, TimeUnit timeUnit, s sVar) {
        return takeUntil(timer(j7, timeUnit, sVar));
    }

    public final l timeInterval(TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new o3(this, timeUnit, sVar));
    }

    public final l timeout(long j7, TimeUnit timeUnit) {
        return b(j7, timeUnit, null, d6.a.a());
    }

    public final l timestamp(TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return map(p5.a.u(timeUnit, sVar));
    }

    public final <U extends Collection<Object>> t toList(Callable<U> callable) {
        p5.b.e(callable, "collectionSupplier is null");
        return c6.a.p(new t3(this, callable));
    }

    public final t toSortedList(Comparator<Object> comparator, int i7) {
        p5.b.e(comparator, "comparator is null");
        return toList(i7).d(p5.a.m(comparator));
    }

    public final <T1, T2, R> l withLatestFrom(p pVar, p pVar2, n5.g gVar) {
        p5.b.e(pVar, "o1 is null");
        p5.b.e(pVar2, "o2 is null");
        p5.b.e(gVar, "combiner is null");
        return withLatestFrom(new p[]{pVar, pVar2}, p5.a.w(gVar));
    }

    public final <U, R> l zipWith(p pVar, n5.c cVar) {
        p5.b.e(pVar, "other is null");
        return zip(this, pVar, cVar);
    }

    public static <T> l concatEager(Iterable<? extends p> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    public static <T, S> l generate(Callable<S> callable, n5.b bVar, n5.f fVar) {
        p5.b.e(bVar, "generator  is null");
        return generate(callable, k1.m(bVar), fVar);
    }

    public static l interval(long j7, TimeUnit timeUnit) {
        return interval(j7, j7, timeUnit, d6.a.a());
    }

    public final Object blockingFirst(Object obj) {
        r5.e eVar = new r5.e();
        subscribe(eVar);
        Object objA = eVar.a();
        return objA != null ? objA : obj;
    }

    public final Object blockingLast(Object obj) {
        r5.f fVar = new r5.f();
        subscribe(fVar);
        Object objA = fVar.a();
        return objA != null ? objA : obj;
    }

    public final void blockingSubscribe(r rVar) {
        t5.k.b(this, rVar);
    }

    public final l delay(long j7, TimeUnit timeUnit, s sVar) {
        return delay(j7, timeUnit, sVar, false);
    }

    public final <K, V> l groupBy(n5.n nVar, n5.n nVar2, boolean z7, int i7) {
        p5.b.e(nVar, "keySelector is null");
        p5.b.e(nVar2, "valueSelector is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new f1(this, nVar, nVar2, i7, z7));
    }

    public final l retry(long j7, n5.p pVar) {
        if (j7 >= 0) {
            p5.b.e(pVar, "predicate is null");
            return c6.a.o(new m2(this, j7, pVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j7);
    }

    public final l skipLast(long j7, TimeUnit timeUnit, boolean z7) {
        return skipLast(j7, timeUnit, d6.a.c(), z7, bufferSize());
    }

    public final l5.b subscribe(n5.f fVar, n5.f fVar2, n5.a aVar, n5.f fVar3) {
        p5.b.e(fVar, "onNext is null");
        p5.b.e(fVar2, "onError is null");
        p5.b.e(aVar, "onComplete is null");
        p5.b.e(fVar3, "onSubscribe is null");
        r5.p pVar = new r5.p(fVar, fVar2, aVar, fVar3);
        subscribe(pVar);
        return pVar;
    }

    public final l takeLast(long j7, long j8, TimeUnit timeUnit) {
        return takeLast(j7, j8, timeUnit, d6.a.c(), false, bufferSize());
    }

    public final l timeout(long j7, TimeUnit timeUnit, p pVar) {
        p5.b.e(pVar, "other is null");
        return b(j7, timeUnit, pVar, d6.a.a());
    }

    public final <K, V> t toMultimap(n5.n nVar, n5.n nVar2) {
        return toMultimap(nVar, nVar2, z5.l.a(), z5.b.c());
    }

    public static <T> l concatEager(Iterable<? extends p> iterable, int i7, int i8) {
        p5.b.e(Integer.valueOf(i7), "maxConcurrency is null");
        p5.b.e(Integer.valueOf(i8), "prefetch is null");
        return fromIterable(iterable).concatMapEagerDelayError(p5.a.i(), i7, i8, false);
    }

    public static <T> l fromFuture(Future<? extends T> future, long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(sVar, "scheduler is null");
        return fromFuture(future, j7, timeUnit).subscribeOn(sVar);
    }

    public static l interval(long j7, TimeUnit timeUnit, s sVar) {
        return interval(j7, j7, timeUnit, sVar);
    }

    public static <T> l just(T t7, T t8, T t9) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        return fromArray(t7, t8, t9);
    }

    public static <T> l merge(p pVar, int i7) {
        p5.b.e(pVar, "sources is null");
        p5.b.f(i7, "maxConcurrency");
        return c6.a.o(new s0(pVar, p5.a.i(), false, i7, bufferSize()));
    }

    public static <T> l mergeDelayError(p pVar, int i7) {
        p5.b.e(pVar, "sources is null");
        p5.b.f(i7, "maxConcurrency");
        return c6.a.o(new s0(pVar, p5.a.i(), true, i7, bufferSize()));
    }

    public final l delay(long j7, TimeUnit timeUnit, s sVar, boolean z7) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new c0(this, j7, timeUnit, sVar, z7));
    }

    public final l sample(long j7, TimeUnit timeUnit, s sVar, boolean z7) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return c6.a.o(new o2(this, j7, timeUnit, sVar, z7));
    }

    public final l skipLast(long j7, TimeUnit timeUnit, s sVar) {
        return skipLast(j7, timeUnit, sVar, false, bufferSize());
    }

    public final l takeLast(long j7, long j8, TimeUnit timeUnit, s sVar) {
        return takeLast(j7, j8, timeUnit, sVar, false, bufferSize());
    }

    public final <K, V> t toMap(n5.n nVar, n5.n nVar2, Callable<? extends Map<K, V>> callable) {
        p5.b.e(nVar, "keySelector is null");
        p5.b.e(nVar, "keySelector is null");
        p5.b.e(nVar2, "valueSelector is null");
        p5.b.e(callable, "mapSupplier is null");
        return collect(callable, p5.a.E(nVar, nVar2));
    }

    public final t toSortedList(int i7) {
        return toSortedList(p5.a.o(), i7);
    }

    public final <U, R> l zipWith(p pVar, n5.c cVar, boolean z7) {
        return zip(this, pVar, cVar, z7);
    }

    public static <T, R> l combineLatest(p[] pVarArr, n5.n nVar) {
        return combineLatest(pVarArr, nVar, bufferSize());
    }

    public static <T> l concat(p pVar, p pVar2) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return concatArray(pVar, pVar2);
    }

    public static <T, S> l generate(Callable<S> callable, n5.c cVar) {
        return generate(callable, cVar, p5.a.g());
    }

    public static <T1, T2, R> l zip(p pVar, p pVar2, n5.c cVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return zipArray(p5.a.v(cVar), false, bufferSize(), pVar, pVar2);
    }

    public final <U extends Collection<Object>> l buffer(int i7, Callable<U> callable) {
        return buffer(i7, i7, callable);
    }

    public final <R> l replay(n5.n nVar, int i7, long j7, TimeUnit timeUnit) {
        return replay(nVar, i7, j7, timeUnit, d6.a.a());
    }

    public final l skipLast(long j7, TimeUnit timeUnit, s sVar, boolean z7) {
        return skipLast(j7, timeUnit, sVar, z7, bufferSize());
    }

    public final l takeLast(long j7, long j8, TimeUnit timeUnit, s sVar, boolean z7, int i7) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        p5.b.f(i7, "bufferSize");
        if (j7 >= 0) {
            return c6.a.o(new j3(this, j7, j8, timeUnit, sVar, i7, z7));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j7);
    }

    public final l timeout(long j7, TimeUnit timeUnit, s sVar, p pVar) {
        p5.b.e(pVar, "other is null");
        return b(j7, timeUnit, pVar, sVar);
    }

    public final l window(long j7, long j8, TimeUnit timeUnit) {
        return window(j7, j8, timeUnit, d6.a.a(), bufferSize());
    }

    public final <U, R> l zipWith(p pVar, n5.c cVar, boolean z7, int i7) {
        return zip(this, pVar, cVar, z7, i7);
    }

    public static <T, R> l combineLatest(p[] pVarArr, n5.n nVar, int i7) {
        p5.b.e(pVarArr, "sources is null");
        if (pVarArr.length == 0) {
            return empty();
        }
        p5.b.e(nVar, "combiner is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new t5.t(pVarArr, null, nVar, i7 << 1, false));
    }

    public static <T, R> l combineLatestDelayError(Iterable<? extends p> iterable, n5.n nVar) {
        return combineLatestDelayError(iterable, nVar, bufferSize());
    }

    public static <T, S> l generate(Callable<S> callable, n5.c cVar, n5.f fVar) {
        p5.b.e(callable, "initialState is null");
        p5.b.e(cVar, "generator  is null");
        p5.b.e(fVar, "disposeState is null");
        return c6.a.o(new e1(callable, cVar, fVar));
    }

    public static <T> t sequenceEqual(p pVar, p pVar2, int i7) {
        return sequenceEqual(pVar, pVar2, p5.b.d(), i7);
    }

    public final l buffer(long j7, long j8, TimeUnit timeUnit) {
        return buffer(j7, j8, timeUnit, d6.a.a(), z5.b.b());
    }

    public final <R> l replay(n5.n nVar, int i7, long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(nVar, "selector is null");
        p5.b.f(i7, "bufferSize");
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return k2.k(k1.j(this, i7, j7, timeUnit, sVar), nVar);
    }

    public final l retry(n5.p pVar) {
        return retry(Long.MAX_VALUE, pVar);
    }

    public final l skipLast(long j7, TimeUnit timeUnit, s sVar, boolean z7, int i7) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new a3(this, j7, timeUnit, sVar, i7 << 1, z7));
    }

    public final <K, V> t toMultimap(n5.n nVar, n5.n nVar2, Callable<? extends Map<K, Collection<V>>> callable, n5.n nVar3) {
        p5.b.e(nVar, "keySelector is null");
        p5.b.e(nVar2, "valueSelector is null");
        p5.b.e(callable, "mapSupplier is null");
        p5.b.e(nVar3, "collectionFactory is null");
        return collect(callable, p5.a.F(nVar, nVar2, nVar3));
    }

    public final l window(long j7, long j8, TimeUnit timeUnit, s sVar) {
        return window(j7, j8, timeUnit, sVar, bufferSize());
    }

    public static <T, R> l combineLatestDelayError(Iterable<? extends p> iterable, n5.n nVar, int i7) {
        p5.b.e(iterable, "sources is null");
        p5.b.e(nVar, "combiner is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new t5.t(null, iterable, nVar, i7 << 1, true));
    }

    public static <T> l fromFuture(Future<? extends T> future, s sVar) {
        p5.b.e(sVar, "scheduler is null");
        return fromFuture(future).subscribeOn(sVar);
    }

    public static <T> l merge(p pVar, p pVar2) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return fromArray(pVar, pVar2).flatMap(p5.a.i(), false, 2);
    }

    public static <T> l mergeDelayError(p pVar, p pVar2) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return fromArray(pVar, pVar2).flatMap(p5.a.i(), true, 2);
    }

    public final l buffer(long j7, long j8, TimeUnit timeUnit, s sVar) {
        return buffer(j7, j8, timeUnit, sVar, z5.b.b());
    }

    public final <U, V> l delay(p pVar, n5.n nVar) {
        return delaySubscription(pVar).delay(nVar);
    }

    public final <U> l sample(p pVar) {
        p5.b.e(pVar, "sampler is null");
        return c6.a.o(new p2(this, pVar, false));
    }

    public final l timeout(long j7, TimeUnit timeUnit, s sVar) {
        return b(j7, timeUnit, null, sVar);
    }

    public final l window(long j7, long j8, TimeUnit timeUnit, s sVar, int i7) {
        p5.b.g(j7, "timespan");
        p5.b.g(j8, "timeskip");
        p5.b.f(i7, "bufferSize");
        p5.b.e(sVar, "scheduler is null");
        p5.b.e(timeUnit, "unit is null");
        return c6.a.o(new a4(this, j7, j8, timeUnit, sVar, Long.MAX_VALUE, i7, false));
    }

    public final <T1, T2, T3, R> l withLatestFrom(p pVar, p pVar2, p pVar3, n5.h hVar) {
        p5.b.e(pVar, "o1 is null");
        p5.b.e(pVar2, "o2 is null");
        p5.b.e(pVar3, "o3 is null");
        p5.b.e(hVar, "combiner is null");
        return withLatestFrom(new p[]{pVar, pVar2, pVar3}, p5.a.x(hVar));
    }

    public static <T> l concat(p pVar, p pVar2, p pVar3) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        return concatArray(pVar, pVar2, pVar3);
    }

    public static <T> l just(T t7, T t8, T t9, T t10) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        return fromArray(t7, t8, t9, t10);
    }

    public static <T1, T2, R> l zip(p pVar, p pVar2, n5.c cVar, boolean z7) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return zipArray(p5.a.v(cVar), z7, bufferSize(), pVar, pVar2);
    }

    public final <U extends Collection<Object>> l buffer(long j7, long j8, TimeUnit timeUnit, s sVar, Callable<U> callable) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        p5.b.e(callable, "bufferSupplier is null");
        return c6.a.o(new t5.p(this, j7, j8, timeUnit, sVar, callable, Integer.MAX_VALUE, false));
    }

    public final <U, V> l timeout(p pVar, n5.n nVar) {
        p5.b.e(pVar, "firstTimeoutIndicator is null");
        return c(pVar, nVar, null);
    }

    public final <U> l sample(p pVar, boolean z7) {
        p5.b.e(pVar, "sampler is null");
        return c6.a.o(new p2(this, pVar, z7));
    }

    @Override // i5.p
    public final void subscribe(r rVar) {
        p5.b.e(rVar, "observer is null");
        try {
            r rVarY = c6.a.y(this, rVar);
            p5.b.e(rVarY, "Plugin returned null Observer");
            subscribeActual(rVarY);
        } catch (NullPointerException e8) {
            throw e8;
        } catch (Throwable th) {
            m5.b.b(th);
            c6.a.s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public static <T> l merge(p pVar, p pVar2, p pVar3) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        return fromArray(pVar, pVar2, pVar3).flatMap(p5.a.i(), false, 3);
    }

    public static <T> l mergeDelayError(p pVar, p pVar2, p pVar3) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        return fromArray(pVar, pVar2, pVar3).flatMap(p5.a.i(), true, 3);
    }

    public final <R> l flatMap(n5.n nVar, n5.n nVar2, Callable<? extends p> callable) {
        p5.b.e(nVar, "onNextMapper is null");
        p5.b.e(nVar2, "onErrorMapper is null");
        p5.b.e(callable, "onCompleteSupplier is null");
        return merge(new t1(this, nVar, nVar2, callable));
    }

    public final l takeLast(long j7, TimeUnit timeUnit) {
        return takeLast(j7, timeUnit, d6.a.c(), false, bufferSize());
    }

    public final <U, V> l timeout(p pVar, n5.n nVar, p pVar2) {
        p5.b.e(pVar, "firstTimeoutIndicator is null");
        p5.b.e(pVar2, "other is null");
        return c(pVar, nVar, pVar2);
    }

    public static <T1, T2, R> l zip(p pVar, p pVar2, n5.c cVar, boolean z7, int i7) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return zipArray(p5.a.v(cVar), z7, i7, pVar, pVar2);
    }

    public final <R> l replay(n5.n nVar, int i7, s sVar) {
        p5.b.e(nVar, "selector is null");
        p5.b.e(sVar, "scheduler is null");
        p5.b.f(i7, "bufferSize");
        return k2.k(k1.i(this, i7), k1.l(nVar, sVar));
    }

    public final l takeLast(long j7, TimeUnit timeUnit, boolean z7) {
        return takeLast(j7, timeUnit, d6.a.c(), z7, bufferSize());
    }

    public final <K, V> t toMultimap(n5.n nVar, n5.n nVar2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(nVar, nVar2, callable, z5.b.c());
    }

    public static <T1, T2, R> l combineLatest(p pVar, p pVar2, n5.c cVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        return combineLatest(p5.a.v(cVar), bufferSize(), pVar, pVar2);
    }

    public static <T> l concat(p pVar, p pVar2, p pVar3, p pVar4) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        return concatArray(pVar, pVar2, pVar3, pVar4);
    }

    public final l buffer(long j7, TimeUnit timeUnit) {
        return buffer(j7, timeUnit, d6.a.a(), Integer.MAX_VALUE);
    }

    public final l takeLast(long j7, TimeUnit timeUnit, s sVar) {
        return takeLast(j7, timeUnit, sVar, false, bufferSize());
    }

    public static <T> l just(T t7, T t8, T t9, T t10, T t11) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        p5.b.e(t11, "The fifth item is null");
        return fromArray(t7, t8, t9, t10, t11);
    }

    public final l buffer(long j7, TimeUnit timeUnit, int i7) {
        return buffer(j7, timeUnit, d6.a.a(), i7);
    }

    public final l takeLast(long j7, TimeUnit timeUnit, s sVar, boolean z7) {
        return takeLast(j7, timeUnit, sVar, z7, bufferSize());
    }

    public final l window(long j7, TimeUnit timeUnit) {
        return window(j7, timeUnit, d6.a.a(), Long.MAX_VALUE, false);
    }

    public final <T1, T2, T3, T4, R> l withLatestFrom(p pVar, p pVar2, p pVar3, p pVar4, n5.i iVar) {
        p5.b.e(pVar, "o1 is null");
        p5.b.e(pVar2, "o2 is null");
        p5.b.e(pVar3, "o3 is null");
        p5.b.e(pVar4, "o4 is null");
        p5.b.e(iVar, "combiner is null");
        return withLatestFrom(new p[]{pVar, pVar2, pVar3, pVar4}, p5.a.y(iVar));
    }

    public static <T> l merge(p pVar, p pVar2, p pVar3, p pVar4) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        return fromArray(pVar, pVar2, pVar3, pVar4).flatMap(p5.a.i(), false, 4);
    }

    public static <T> l mergeDelayError(p pVar, p pVar2, p pVar3, p pVar4) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        return fromArray(pVar, pVar2, pVar3, pVar4).flatMap(p5.a.i(), true, 4);
    }

    public static <T1, T2, T3, R> l zip(p pVar, p pVar2, p pVar3, n5.g gVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        return zipArray(p5.a.w(gVar), false, bufferSize(), pVar, pVar2, pVar3);
    }

    public final l buffer(long j7, TimeUnit timeUnit, s sVar, int i7) {
        return buffer(j7, timeUnit, sVar, i7, z5.b.b(), false);
    }

    public final <R> l flatMap(n5.n nVar, n5.n nVar2, Callable<? extends p> callable, int i7) {
        p5.b.e(nVar, "onNextMapper is null");
        p5.b.e(nVar2, "onErrorMapper is null");
        p5.b.e(callable, "onCompleteSupplier is null");
        return merge(new t1(this, nVar, nVar2, callable), i7);
    }

    public final l takeLast(long j7, TimeUnit timeUnit, s sVar, boolean z7, int i7) {
        return takeLast(Long.MAX_VALUE, j7, timeUnit, sVar, z7, i7);
    }

    public final l window(long j7, TimeUnit timeUnit, long j8) {
        return window(j7, timeUnit, d6.a.a(), j8, false);
    }

    public static <T1, T2, T3, R> l combineLatest(p pVar, p pVar2, p pVar3, n5.g gVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        return combineLatest(p5.a.w(gVar), bufferSize(), pVar, pVar2, pVar3);
    }

    public final <U extends Collection<Object>> l buffer(long j7, TimeUnit timeUnit, s sVar, int i7, Callable<U> callable, boolean z7) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        p5.b.e(callable, "bufferSupplier is null");
        p5.b.f(i7, "count");
        return c6.a.o(new t5.p(this, j7, j7, timeUnit, sVar, callable, i7, z7));
    }

    public final <R> l replay(n5.n nVar, long j7, TimeUnit timeUnit) {
        return replay(nVar, j7, timeUnit, d6.a.a());
    }

    public final l window(long j7, TimeUnit timeUnit, long j8, boolean z7) {
        return window(j7, timeUnit, d6.a.a(), j8, z7);
    }

    public final <R> l replay(n5.n nVar, long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(nVar, "selector is null");
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return k2.k(k1.k(this, j7, timeUnit, sVar), nVar);
    }

    public final l window(long j7, TimeUnit timeUnit, s sVar) {
        return window(j7, timeUnit, sVar, Long.MAX_VALUE, false);
    }

    public final l window(long j7, TimeUnit timeUnit, s sVar, long j8) {
        return window(j7, timeUnit, sVar, j8, false);
    }

    public static <T1, T2, T3, T4, R> l zip(p pVar, p pVar2, p pVar3, p pVar4, n5.h hVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        return zipArray(p5.a.x(hVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4);
    }

    public final <R> l flatMap(n5.n nVar, int i7) {
        return flatMap(nVar, false, i7, bufferSize());
    }

    public final l window(long j7, TimeUnit timeUnit, s sVar, long j8, boolean z7) {
        return window(j7, timeUnit, sVar, j8, z7, bufferSize());
    }

    public static <T1, T2, T3, T4, R> l combineLatest(p pVar, p pVar2, p pVar3, p pVar4, n5.h hVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        return combineLatest(p5.a.x(hVar), bufferSize(), pVar, pVar2, pVar3, pVar4);
    }

    public static <T> l just(T t7, T t8, T t9, T t10, T t11, T t12) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        p5.b.e(t11, "The fifth item is null");
        p5.b.e(t12, "The sixth item is null");
        return fromArray(t7, t8, t9, t10, t11, t12);
    }

    public final <U, R> l flatMap(n5.n nVar, n5.c cVar) {
        return flatMap(nVar, cVar, false, bufferSize(), bufferSize());
    }

    public final l window(long j7, TimeUnit timeUnit, s sVar, long j8, boolean z7, int i7) {
        p5.b.f(i7, "bufferSize");
        p5.b.e(sVar, "scheduler is null");
        p5.b.e(timeUnit, "unit is null");
        p5.b.g(j8, "count");
        return c6.a.o(new a4(this, j7, j7, timeUnit, sVar, j8, i7, z7));
    }

    public final l buffer(long j7, TimeUnit timeUnit, s sVar) {
        return buffer(j7, timeUnit, sVar, Integer.MAX_VALUE, z5.b.b(), false);
    }

    public final <U, R> l flatMap(n5.n nVar, n5.c cVar, boolean z7) {
        return flatMap(nVar, cVar, z7, bufferSize(), bufferSize());
    }

    public final <R> l replay(n5.n nVar, s sVar) {
        p5.b.e(nVar, "selector is null");
        p5.b.e(sVar, "scheduler is null");
        return k2.k(k1.h(this), k1.l(nVar, sVar));
    }

    public final <R> l withLatestFrom(p[] pVarArr, n5.n nVar) {
        p5.b.e(pVarArr, "others is null");
        p5.b.e(nVar, "combiner is null");
        return c6.a.o(new c4(this, pVarArr, nVar));
    }

    public final <TOpening, TClosing> l buffer(p pVar, n5.n nVar) {
        return buffer(pVar, nVar, z5.b.b());
    }

    public final <U, R> l flatMap(n5.n nVar, n5.c cVar, boolean z7, int i7) {
        return flatMap(nVar, cVar, z7, i7, bufferSize());
    }

    public final <TOpening, TClosing, U extends Collection<Object>> l buffer(p pVar, n5.n nVar, Callable<U> callable) {
        p5.b.e(pVar, "openingIndicator is null");
        p5.b.e(nVar, "closingIndicator is null");
        p5.b.e(callable, "bufferSupplier is null");
        return c6.a.o(new t5.m(this, pVar, nVar, callable));
    }

    public final <U, R> l flatMap(n5.n nVar, n5.c cVar, boolean z7, int i7, int i8) {
        p5.b.e(nVar, "mapper is null");
        p5.b.e(cVar, "combiner is null");
        return flatMap(k1.c(nVar, cVar), z7, i7, i8);
    }

    public static <T1, T2, T3, T4, T5, R> l zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, n5.i iVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        return zipArray(p5.a.y(iVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5);
    }

    public final a6.a replay(int i7) {
        p5.b.f(i7, "bufferSize");
        return k2.f(this, i7);
    }

    public final <R> l withLatestFrom(Iterable<? extends p> iterable, n5.n nVar) {
        p5.b.e(iterable, "others is null");
        p5.b.e(nVar, "combiner is null");
        return c6.a.o(new c4(this, iterable, nVar));
    }

    public static <T1, T2, T3, T4, T5, R> l combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, n5.i iVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        return combineLatest(p5.a.y(iVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5);
    }

    public final <B> l window(p pVar) {
        return window(pVar, bufferSize());
    }

    public final <U, R> l flatMap(n5.n nVar, n5.c cVar, int i7) {
        return flatMap(nVar, cVar, false, i7, bufferSize());
    }

    public final a6.a replay(int i7, long j7, TimeUnit timeUnit) {
        return replay(i7, j7, timeUnit, d6.a.a());
    }

    public final <B> l window(p pVar, int i7) {
        p5.b.e(pVar, "boundary is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new x3(this, pVar, i7));
    }

    public static <T> l just(T t7, T t8, T t9, T t10, T t11, T t12, T t13) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        p5.b.e(t11, "The fifth item is null");
        p5.b.e(t12, "The sixth item is null");
        p5.b.e(t13, "The seventh item is null");
        return fromArray(t7, t8, t9, t10, t11, t12, t13);
    }

    public final <B> l buffer(p pVar) {
        return buffer(pVar, z5.b.b());
    }

    public final a6.a replay(int i7, long j7, TimeUnit timeUnit, s sVar) {
        p5.b.f(i7, "bufferSize");
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return k2.h(this, j7, timeUnit, sVar, i7);
    }

    public final <B> l buffer(p pVar, int i7) {
        p5.b.f(i7, "initialCapacity");
        return buffer(pVar, p5.a.e(i7));
    }

    public final <U, V> l window(p pVar, n5.n nVar) {
        return window(pVar, nVar, bufferSize());
    }

    public static <T1, T2, T3, T4, T5, T6, R> l zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, n5.j jVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        return zipArray(p5.a.z(jVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6);
    }

    public final <B, U extends Collection<Object>> l buffer(p pVar, Callable<U> callable) {
        p5.b.e(pVar, "boundary is null");
        p5.b.e(callable, "bufferSupplier is null");
        return c6.a.o(new t5.o(this, pVar, callable));
    }

    public final <U, V> l window(p pVar, n5.n nVar, int i7) {
        p5.b.e(pVar, "openingIndicator is null");
        p5.b.e(nVar, "closingIndicator is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new y3(this, pVar, nVar, i7));
    }

    public static <T1, T2, T3, T4, T5, T6, R> l combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, n5.j jVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        return combineLatest(p5.a.z(jVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6);
    }

    public final a6.a replay(int i7, s sVar) {
        p5.b.f(i7, "bufferSize");
        return k2.l(replay(i7), sVar);
    }

    public final <B> l buffer(Callable<? extends p> callable) {
        return buffer(callable, z5.b.b());
    }

    public final a6.a replay(long j7, TimeUnit timeUnit) {
        return replay(j7, timeUnit, d6.a.a());
    }

    public final <B, U extends Collection<Object>> l buffer(Callable<? extends p> callable, Callable<U> callable2) {
        p5.b.e(callable, "boundarySupplier is null");
        p5.b.e(callable2, "bufferSupplier is null");
        return c6.a.o(new t5.n(this, callable, callable2));
    }

    public final a6.a replay(long j7, TimeUnit timeUnit, s sVar) {
        p5.b.e(timeUnit, "unit is null");
        p5.b.e(sVar, "scheduler is null");
        return k2.g(this, j7, timeUnit, sVar);
    }

    public final <B> l window(Callable<? extends p> callable) {
        return window(callable, bufferSize());
    }

    public static <T> l just(T t7, T t8, T t9, T t10, T t11, T t12, T t13, T t14) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        p5.b.e(t11, "The fifth item is null");
        p5.b.e(t12, "The sixth item is null");
        p5.b.e(t13, "The seventh item is null");
        p5.b.e(t14, "The eighth item is null");
        return fromArray(t7, t8, t9, t10, t11, t12, t13, t14);
    }

    public final <B> l window(Callable<? extends p> callable, int i7) {
        p5.b.e(callable, "boundary is null");
        p5.b.f(i7, "bufferSize");
        return c6.a.o(new z3(this, callable, i7));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> l zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, n5.k kVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        p5.b.e(pVar7, "source7 is null");
        return zipArray(p5.a.A(kVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7);
    }

    public final a6.a replay(s sVar) {
        p5.b.e(sVar, "scheduler is null");
        return k2.l(replay(), sVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> l combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, n5.k kVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        p5.b.e(pVar7, "source7 is null");
        return combineLatest(p5.a.A(kVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7);
    }

    public static <T> l just(T t7, T t8, T t9, T t10, T t11, T t12, T t13, T t14, T t15) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        p5.b.e(t11, "The fifth item is null");
        p5.b.e(t12, "The sixth item is null");
        p5.b.e(t13, "The seventh item is null");
        p5.b.e(t14, "The eighth item is null");
        p5.b.e(t15, "The ninth item is null");
        return fromArray(t7, t8, t9, t10, t11, t12, t13, t14, t15);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> l zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, n5.l lVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        p5.b.e(pVar7, "source7 is null");
        p5.b.e(pVar8, "source8 is null");
        return zipArray(p5.a.B(lVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> l combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, n5.l lVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        p5.b.e(pVar7, "source7 is null");
        p5.b.e(pVar8, "source8 is null");
        return combineLatest(p5.a.B(lVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8);
    }

    public static <T> l just(T t7, T t8, T t9, T t10, T t11, T t12, T t13, T t14, T t15, T t16) {
        p5.b.e(t7, "The first item is null");
        p5.b.e(t8, "The second item is null");
        p5.b.e(t9, "The third item is null");
        p5.b.e(t10, "The fourth item is null");
        p5.b.e(t11, "The fifth item is null");
        p5.b.e(t12, "The sixth item is null");
        p5.b.e(t13, "The seventh item is null");
        p5.b.e(t14, "The eighth item is null");
        p5.b.e(t15, "The ninth item is null");
        p5.b.e(t16, "The tenth item is null");
        return fromArray(t7, t8, t9, t10, t11, t12, t13, t14, t15, t16);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> l zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, n5.m mVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        p5.b.e(pVar7, "source7 is null");
        p5.b.e(pVar8, "source8 is null");
        p5.b.e(pVar9, "source9 is null");
        return zipArray(p5.a.C(mVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> l combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, n5.m mVar) {
        p5.b.e(pVar, "source1 is null");
        p5.b.e(pVar2, "source2 is null");
        p5.b.e(pVar3, "source3 is null");
        p5.b.e(pVar4, "source4 is null");
        p5.b.e(pVar5, "source5 is null");
        p5.b.e(pVar6, "source6 is null");
        p5.b.e(pVar7, "source7 is null");
        p5.b.e(pVar8, "source8 is null");
        p5.b.e(pVar9, "source9 is null");
        return combineLatest(p5.a.C(mVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9);
    }
}
