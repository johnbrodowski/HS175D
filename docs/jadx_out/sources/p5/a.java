package p5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final n5.n f10073a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f10074b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n5.a f10075c = new n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n5.f f10076d = new o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n5.f f10077e = new s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n5.f f10078f = new f0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n5.o f10079g = new p();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final n5.p f10080h = new k0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final n5.p f10081i = new t();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Callable f10082j = new e0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Comparator f10083k = new a0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n5.f f10084l = new y();

    /* JADX INFO: renamed from: p5.a$a, reason: collision with other inner class name */
    static final class C0101a implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.a f10085a;

        C0101a(n5.a aVar) {
            this.f10085a = aVar;
        }

        @Override // n5.f
        public void accept(Object obj) {
            this.f10085a.run();
        }
    }

    static final class a0 implements Comparator {
        a0() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class b implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.c f10086a;

        b(n5.c cVar) {
            this.f10086a = cVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.f10086a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    static final class b0 implements n5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.f f10087a;

        b0(n5.f fVar) {
            this.f10087a = fVar;
        }

        @Override // n5.a
        public void run() {
            this.f10087a.accept(i5.k.a());
        }
    }

    static final class c implements n5.n {
        c(n5.g gVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 3) {
                throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            throw null;
        }
    }

    static final class c0 implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.f f10088a;

        c0(n5.f fVar) {
            this.f10088a = fVar;
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            this.f10088a.accept(i5.k.b(th));
        }
    }

    static final class d implements n5.n {
        d(n5.h hVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            throw null;
        }
    }

    static final class d0 implements n5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n5.f f10089a;

        d0(n5.f fVar) {
            this.f10089a = fVar;
        }

        @Override // n5.f
        public void accept(Object obj) {
            this.f10089a.accept(i5.k.c(obj));
        }
    }

    static final class e implements n5.n {
        e(n5.i iVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 5) {
                throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            Object obj5 = objArr[4];
            throw null;
        }
    }

    static final class e0 implements Callable {
        e0() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    static final class f implements n5.n {
        f(n5.j jVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 6) {
                throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            Object obj5 = objArr[4];
            Object obj6 = objArr[5];
            throw null;
        }
    }

    static final class f0 implements n5.f {
        f0() {
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            c6.a.s(new m5.d(th));
        }
    }

    static final class g implements n5.n {
        g(n5.k kVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 7) {
                throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            Object obj5 = objArr[4];
            Object obj6 = objArr[5];
            Object obj7 = objArr[6];
            throw null;
        }
    }

    static final class g0 implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TimeUnit f10090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.s f10091b;

        g0(TimeUnit timeUnit, i5.s sVar) {
            this.f10090a = timeUnit;
            this.f10091b = sVar;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d6.b apply(Object obj) {
            return new d6.b(obj, this.f10091b.b(this.f10090a), this.f10090a);
        }
    }

    static final class h implements n5.n {
        h(n5.l lVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 8) {
                throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            Object obj5 = objArr[4];
            Object obj6 = objArr[5];
            Object obj7 = objArr[6];
            Object obj8 = objArr[7];
            throw null;
        }
    }

    static final class h0 implements n5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.n f10092a;

        h0(n5.n nVar) {
            this.f10092a = nVar;
        }

        @Override // n5.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map, Object obj) {
            map.put(this.f10092a.apply(obj), obj);
        }
    }

    static final class i implements n5.n {
        i(n5.m mVar) {
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length != 9) {
                throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            Object obj5 = objArr[4];
            Object obj6 = objArr[5];
            Object obj7 = objArr[6];
            Object obj8 = objArr[7];
            Object obj9 = objArr[8];
            throw null;
        }
    }

    static final class i0 implements n5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.n f10093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n5.n f10094b;

        i0(n5.n nVar, n5.n nVar2) {
            this.f10093a = nVar;
            this.f10094b = nVar2;
        }

        @Override // n5.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map, Object obj) {
            map.put(this.f10094b.apply(obj), this.f10093a.apply(obj));
        }
    }

    static final class j implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f10095a;

        j(int i7) {
            this.f10095a = i7;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            return new ArrayList(this.f10095a);
        }
    }

    static final class j0 implements n5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n5.n f10096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n5.n f10097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n5.n f10098c;

        j0(n5.n nVar, n5.n nVar2, n5.n nVar3) {
            this.f10096a = nVar;
            this.f10097b = nVar2;
            this.f10098c = nVar3;
        }

        @Override // n5.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map, Object obj) {
            Object objApply = this.f10098c.apply(obj);
            Collection collection = (Collection) map.get(objApply);
            if (collection == null) {
                collection = (Collection) this.f10096a.apply(objApply);
                map.put(objApply, collection);
            }
            collection.add(this.f10097b.apply(obj));
        }
    }

    static final class k implements n5.p {
        k(n5.e eVar) {
        }

        @Override // n5.p
        public boolean test(Object obj) {
            throw null;
        }
    }

    static final class k0 implements n5.p {
        k0() {
        }

        @Override // n5.p
        public boolean test(Object obj) {
            return true;
        }
    }

    static final class l implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f10099a;

        l(Class cls) {
            this.f10099a = cls;
        }

        @Override // n5.n
        public Object apply(Object obj) {
            return this.f10099a.cast(obj);
        }
    }

    static final class m implements n5.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f10100a;

        m(Class cls) {
            this.f10100a = cls;
        }

        @Override // n5.p
        public boolean test(Object obj) {
            return this.f10100a.isInstance(obj);
        }
    }

    static final class p implements n5.o {
        p() {
        }
    }

    static final class r implements n5.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10101a;

        r(Object obj) {
            this.f10101a = obj;
        }

        @Override // n5.p
        public boolean test(Object obj) {
            return p5.b.c(obj, this.f10101a);
        }
    }

    static final class s implements n5.f {
        s() {
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            c6.a.s(th);
        }
    }

    static final class t implements n5.p {
        t() {
        }

        @Override // n5.p
        public boolean test(Object obj) {
            return false;
        }
    }

    enum u implements Callable {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set call() {
            return new HashSet();
        }
    }

    static final class w implements Callable, n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f10104a;

        w(Object obj) {
            this.f10104a = obj;
        }

        @Override // n5.n
        public Object apply(Object obj) {
            return this.f10104a;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return this.f10104a;
        }
    }

    static final class x implements n5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Comparator f10105a;

        x(Comparator comparator) {
            this.f10105a = comparator;
        }

        @Override // n5.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List apply(List list) {
            Collections.sort(list, this.f10105a);
            return list;
        }
    }

    static final class y implements n5.f {
        y() {
        }

        @Override // n5.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(b7.c cVar) {
            cVar.request(Long.MAX_VALUE);
        }
    }

    enum z implements Comparator {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static n5.n A(n5.k kVar) {
        p5.b.e(kVar, "f is null");
        return new g(kVar);
    }

    public static n5.n B(n5.l lVar) {
        p5.b.e(lVar, "f is null");
        return new h(lVar);
    }

    public static n5.n C(n5.m mVar) {
        p5.b.e(mVar, "f is null");
        return new i(mVar);
    }

    public static n5.b D(n5.n nVar) {
        return new h0(nVar);
    }

    public static n5.b E(n5.n nVar, n5.n nVar2) {
        return new i0(nVar2, nVar);
    }

    public static n5.b F(n5.n nVar, n5.n nVar2, n5.n nVar3) {
        return new j0(nVar3, nVar2, nVar);
    }

    public static n5.f a(n5.a aVar) {
        return new C0101a(aVar);
    }

    public static n5.p b() {
        return f10081i;
    }

    public static n5.p c() {
        return f10080h;
    }

    public static n5.n d(Class cls) {
        return new l(cls);
    }

    public static Callable e(int i7) {
        return new j(i7);
    }

    public static Callable f() {
        return u.INSTANCE;
    }

    public static n5.f g() {
        return f10076d;
    }

    public static n5.p h(Object obj) {
        return new r(obj);
    }

    public static n5.n i() {
        return f10073a;
    }

    public static n5.p j(Class cls) {
        return new m(cls);
    }

    public static Callable k(Object obj) {
        return new w(obj);
    }

    public static n5.n l(Object obj) {
        return new w(obj);
    }

    public static n5.n m(Comparator comparator) {
        return new x(comparator);
    }

    public static Comparator n() {
        return z.INSTANCE;
    }

    public static Comparator o() {
        return f10083k;
    }

    public static n5.a p(n5.f fVar) {
        return new b0(fVar);
    }

    public static n5.f q(n5.f fVar) {
        return new c0(fVar);
    }

    public static n5.f r(n5.f fVar) {
        return new d0(fVar);
    }

    public static Callable s() {
        return f10082j;
    }

    public static n5.p t(n5.e eVar) {
        return new k(eVar);
    }

    public static n5.n u(TimeUnit timeUnit, i5.s sVar) {
        return new g0(timeUnit, sVar);
    }

    public static n5.n v(n5.c cVar) {
        p5.b.e(cVar, "f is null");
        return new b(cVar);
    }

    public static n5.n w(n5.g gVar) {
        p5.b.e(gVar, "f is null");
        return new c(gVar);
    }

    public static n5.n x(n5.h hVar) {
        p5.b.e(hVar, "f is null");
        return new d(hVar);
    }

    public static n5.n y(n5.i iVar) {
        p5.b.e(iVar, "f is null");
        return new e(iVar);
    }

    public static n5.n z(n5.j jVar) {
        p5.b.e(jVar, "f is null");
        return new f(jVar);
    }

    static final class n implements n5.a {
        n() {
        }

        public String toString() {
            return "EmptyAction";
        }

        @Override // n5.a
        public void run() {
        }
    }

    static final class q implements Runnable {
        q() {
        }

        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static final class o implements n5.f {
        o() {
        }

        public String toString() {
            return "EmptyConsumer";
        }

        @Override // n5.f
        public void accept(Object obj) {
        }
    }

    static final class v implements n5.n {
        v() {
        }

        public String toString() {
            return "IdentityFunction";
        }

        @Override // n5.n
        public Object apply(Object obj) {
            return obj;
        }
    }
}
