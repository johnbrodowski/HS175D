package t5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class m extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i5.p f11543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final n5.n f11544d;

    static final class a extends r5.q implements l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final i5.p f11545g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final n5.n f11546h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final Callable f11547i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final l5.a f11548j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        l5.b f11549k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final List f11550l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicInteger f11551m;

        a(i5.r rVar, i5.p pVar, n5.n nVar, Callable callable) {
            super(rVar, new v5.a());
            this.f11551m = new AtomicInteger();
            this.f11545g = pVar;
            this.f11546h = nVar;
            this.f11547i = callable;
            this.f11550l = new LinkedList();
            this.f11548j = new l5.a();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f10419d) {
                return;
            }
            this.f10419d = true;
            this.f11548j.dispose();
        }

        @Override // r5.q, z5.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void c(i5.r rVar, Collection collection) {
            rVar.onNext(collection);
        }

        void j(Collection collection, l5.b bVar) {
            boolean zRemove;
            synchronized (this) {
                zRemove = this.f11550l.remove(collection);
            }
            if (zRemove) {
                h(collection, false, this);
            }
            if (this.f11548j.a(bVar) && this.f11551m.decrementAndGet() == 0) {
                k();
            }
        }

        void k() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f11550l);
                this.f11550l.clear();
            }
            q5.e eVar = this.f10418c;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.offer((Collection) it.next());
            }
            this.f10420e = true;
            if (e()) {
                z5.r.c(eVar, this.f10417b, false, this, this);
            }
        }

        void l(Object obj) {
            if (this.f10419d) {
                return;
            }
            try {
                Collection collection = (Collection) p5.b.e(this.f11547i.call(), "The buffer supplied is null");
                try {
                    i5.p pVar = (i5.p) p5.b.e(this.f11546h.apply(obj), "The buffer closing Observable is null");
                    if (this.f10419d) {
                        return;
                    }
                    synchronized (this) {
                        try {
                            if (this.f10419d) {
                                return;
                            }
                            this.f11550l.add(collection);
                            b bVar = new b(collection, this);
                            this.f11548j.c(bVar);
                            this.f11551m.getAndIncrement();
                            pVar.subscribe(bVar);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    onError(th2);
                }
            } catch (Throwable th3) {
                m5.b.b(th3);
                onError(th3);
            }
        }

        void m(l5.b bVar) {
            if (this.f11548j.a(bVar) && this.f11551m.decrementAndGet() == 0) {
                k();
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11551m.decrementAndGet() == 0) {
                k();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            dispose();
            this.f10419d = true;
            synchronized (this) {
                this.f11550l.clear();
            }
            this.f10417b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Iterator it = this.f11550l.iterator();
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
            if (o5.d.h(this.f11549k, bVar)) {
                this.f11549k = bVar;
                c cVar = new c(this);
                this.f11548j.c(cVar);
                this.f10417b.onSubscribe(this);
                this.f11551m.lazySet(1);
                this.f11545g.subscribe(cVar);
            }
        }
    }

    static final class b extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f11552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Collection f11553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11554d;

        b(Collection collection, a aVar) {
            this.f11552b = aVar;
            this.f11553c = collection;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11554d) {
                return;
            }
            this.f11554d = true;
            this.f11552b.j(this.f11553c, this);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11554d) {
                c6.a.s(th);
            } else {
                this.f11552b.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            onComplete();
        }
    }

    static final class c extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f11555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11556c;

        c(a aVar) {
            this.f11555b = aVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11556c) {
                return;
            }
            this.f11556c = true;
            this.f11555b.m(this);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11556c) {
                c6.a.s(th);
            } else {
                this.f11556c = true;
                this.f11555b.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11556c) {
                return;
            }
            this.f11555b.l(obj);
        }
    }

    public m(i5.p pVar, i5.p pVar2, n5.n nVar, Callable callable) {
        super(pVar);
        this.f11543c = pVar2;
        this.f11544d = nVar;
        this.f11542b = callable;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(new b6.e(rVar), this.f11543c, this.f11544d, this.f11542b));
    }
}
