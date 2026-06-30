package t5;

import i5.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f11683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final i5.s f11684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Callable f11685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f11686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f11687h;

    static final class a extends r5.q implements Runnable, l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable f11688g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final long f11689h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final TimeUnit f11690i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f11691j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final boolean f11692k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final s.c f11693l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Collection f11694m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        l5.b f11695n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        l5.b f11696o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        long f11697p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f11698q;

        a(i5.r rVar, Callable callable, long j7, TimeUnit timeUnit, int i7, boolean z7, s.c cVar) {
            super(rVar, new v5.a());
            this.f11688g = callable;
            this.f11689h = j7;
            this.f11690i = timeUnit;
            this.f11691j = i7;
            this.f11692k = z7;
            this.f11693l = cVar;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f10419d) {
                return;
            }
            this.f10419d = true;
            this.f11696o.dispose();
            this.f11693l.dispose();
            synchronized (this) {
                this.f11694m = null;
            }
        }

        @Override // r5.q, z5.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void c(i5.r rVar, Collection collection) {
            rVar.onNext(collection);
        }

        @Override // i5.r
        public void onComplete() {
            Collection collection;
            this.f11693l.dispose();
            synchronized (this) {
                collection = this.f11694m;
                this.f11694m = null;
            }
            this.f10418c.offer(collection);
            this.f10420e = true;
            if (e()) {
                z5.r.c(this.f10418c, this.f10417b, false, this, this);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            synchronized (this) {
                this.f11694m = null;
            }
            this.f10417b.onError(th);
            this.f11693l.dispose();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f11694m;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                    if (collection.size() < this.f11691j) {
                        return;
                    }
                    if (this.f11692k) {
                        this.f11694m = null;
                        this.f11697p++;
                        this.f11695n.dispose();
                    }
                    h(collection, false, this);
                    try {
                        Collection collection2 = (Collection) p5.b.e(this.f11688g.call(), "The buffer supplied is null");
                        if (!this.f11692k) {
                            synchronized (this) {
                                this.f11694m = collection2;
                            }
                            return;
                        }
                        synchronized (this) {
                            this.f11694m = collection2;
                            this.f11698q++;
                        }
                        s.c cVar = this.f11693l;
                        long j7 = this.f11689h;
                        this.f11695n = cVar.d(this, j7, j7, this.f11690i);
                    } catch (Throwable th) {
                        m5.b.b(th);
                        this.f10417b.onError(th);
                        dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11696o, bVar)) {
                this.f11696o = bVar;
                try {
                    this.f11694m = (Collection) p5.b.e(this.f11688g.call(), "The buffer supplied is null");
                    this.f10417b.onSubscribe(this);
                    s.c cVar = this.f11693l;
                    long j7 = this.f11689h;
                    this.f11695n = cVar.d(this, j7, j7, this.f11690i);
                } catch (Throwable th) {
                    m5.b.b(th);
                    bVar.dispose();
                    o5.e.c(th, this.f10417b);
                    this.f11693l.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Collection collection = (Collection) p5.b.e(this.f11688g.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    Collection collection2 = this.f11694m;
                    if (collection2 != null && this.f11697p == this.f11698q) {
                        this.f11694m = collection;
                        h(collection2, false, this);
                    }
                }
            } catch (Throwable th) {
                m5.b.b(th);
                dispose();
                this.f10417b.onError(th);
            }
        }
    }

    static final class b extends r5.q implements Runnable, l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable f11699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final long f11700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final TimeUnit f11701i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final i5.s f11702j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        l5.b f11703k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Collection f11704l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicReference f11705m;

        b(i5.r rVar, Callable callable, long j7, TimeUnit timeUnit, i5.s sVar) {
            super(rVar, new v5.a());
            this.f11705m = new AtomicReference();
            this.f11699g = callable;
            this.f11700h = j7;
            this.f11701i = timeUnit;
            this.f11702j = sVar;
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11705m);
            this.f11703k.dispose();
        }

        @Override // r5.q, z5.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void c(i5.r rVar, Collection collection) {
            this.f10417b.onNext(collection);
        }

        @Override // i5.r
        public void onComplete() {
            Collection collection;
            synchronized (this) {
                collection = this.f11704l;
                this.f11704l = null;
            }
            if (collection != null) {
                this.f10418c.offer(collection);
                this.f10420e = true;
                if (e()) {
                    z5.r.c(this.f10418c, this.f10417b, false, this, this);
                }
            }
            o5.d.a(this.f11705m);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            synchronized (this) {
                this.f11704l = null;
            }
            this.f10417b.onError(th);
            o5.d.a(this.f11705m);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f11704l;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11703k, bVar)) {
                this.f11703k = bVar;
                try {
                    this.f11704l = (Collection) p5.b.e(this.f11699g.call(), "The buffer supplied is null");
                    this.f10417b.onSubscribe(this);
                    if (this.f10419d) {
                        return;
                    }
                    i5.s sVar = this.f11702j;
                    long j7 = this.f11700h;
                    l5.b bVarE = sVar.e(this, j7, j7, this.f11701i);
                    if (o5.c.a(this.f11705m, null, bVarE)) {
                        return;
                    }
                    bVarE.dispose();
                } catch (Throwable th) {
                    m5.b.b(th);
                    dispose();
                    o5.e.c(th, this.f10417b);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Collection collection;
            try {
                Collection collection2 = (Collection) p5.b.e(this.f11699g.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        collection = this.f11704l;
                        if (collection != null) {
                            this.f11704l = collection2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (collection == null) {
                    o5.d.a(this.f11705m);
                } else {
                    g(collection, false, this);
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f10417b.onError(th2);
                dispose();
            }
        }
    }

    static final class c extends r5.q implements Runnable, l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable f11706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final long f11707h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final long f11708i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final TimeUnit f11709j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final s.c f11710k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final List f11711l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        l5.b f11712m;

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Collection f11713a;

            a(Collection collection) {
                this.f11713a = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f11711l.remove(this.f11713a);
                }
                c cVar = c.this;
                cVar.h(this.f11713a, false, cVar.f11710k);
            }
        }

        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Collection f11715a;

            b(Collection collection) {
                this.f11715a = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f11711l.remove(this.f11715a);
                }
                c cVar = c.this;
                cVar.h(this.f11715a, false, cVar.f11710k);
            }
        }

        c(i5.r rVar, Callable callable, long j7, long j8, TimeUnit timeUnit, s.c cVar) {
            super(rVar, new v5.a());
            this.f11706g = callable;
            this.f11707h = j7;
            this.f11708i = j8;
            this.f11709j = timeUnit;
            this.f11710k = cVar;
            this.f11711l = new LinkedList();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f10419d) {
                return;
            }
            this.f10419d = true;
            l();
            this.f11712m.dispose();
            this.f11710k.dispose();
        }

        @Override // r5.q, z5.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void c(i5.r rVar, Collection collection) {
            rVar.onNext(collection);
        }

        void l() {
            synchronized (this) {
                this.f11711l.clear();
            }
        }

        @Override // i5.r
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f11711l);
                this.f11711l.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f10418c.offer((Collection) it.next());
            }
            this.f10420e = true;
            if (e()) {
                z5.r.c(this.f10418c, this.f10417b, false, this.f11710k, this);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f10420e = true;
            l();
            this.f10417b.onError(th);
            this.f11710k.dispose();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Iterator it = this.f11711l.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11712m, bVar)) {
                this.f11712m = bVar;
                try {
                    Collection collection = (Collection) p5.b.e(this.f11706g.call(), "The buffer supplied is null");
                    this.f11711l.add(collection);
                    this.f10417b.onSubscribe(this);
                    s.c cVar = this.f11710k;
                    long j7 = this.f11708i;
                    cVar.d(this, j7, j7, this.f11709j);
                    this.f11710k.c(new b(collection), this.f11707h, this.f11709j);
                } catch (Throwable th) {
                    m5.b.b(th);
                    bVar.dispose();
                    o5.e.c(th, this.f10417b);
                    this.f11710k.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10419d) {
                return;
            }
            try {
                Collection collection = (Collection) p5.b.e(this.f11706g.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        if (this.f10419d) {
                            return;
                        }
                        this.f11711l.add(collection);
                        this.f11710k.c(new a(collection), this.f11707h, this.f11709j);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f10417b.onError(th2);
                dispose();
            }
        }
    }

    public p(i5.p pVar, long j7, long j8, TimeUnit timeUnit, i5.s sVar, Callable callable, int i7, boolean z7) {
        super(pVar);
        this.f11681b = j7;
        this.f11682c = j8;
        this.f11683d = timeUnit;
        this.f11684e = sVar;
        this.f11685f = callable;
        this.f11686g = i7;
        this.f11687h = z7;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        if (this.f11681b == this.f11682c && this.f11686g == Integer.MAX_VALUE) {
            this.f10983a.subscribe(new b(new b6.e(rVar), this.f11685f, this.f11681b, this.f11683d, this.f11684e));
            return;
        }
        s.c cVarA = this.f11684e.a();
        if (this.f11681b == this.f11682c) {
            this.f10983a.subscribe(new a(new b6.e(rVar), this.f11685f, this.f11681b, this.f11683d, this.f11686g, this.f11687h, cVarA));
        } else {
            this.f10983a.subscribe(new c(new b6.e(rVar), this.f11685f, this.f11681b, this.f11682c, this.f11683d, cVarA));
        }
    }
}
