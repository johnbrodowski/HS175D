package t5;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable f11589c;

    static final class a extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f11590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11591c;

        a(b bVar) {
            this.f11590b = bVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11591c) {
                return;
            }
            this.f11591c = true;
            this.f11590b.k();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11591c) {
                c6.a.s(th);
            } else {
                this.f11591c = true;
                this.f11590b.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11591c) {
                return;
            }
            this.f11591c = true;
            dispose();
            this.f11590b.k();
        }
    }

    static final class b extends r5.q implements i5.r, l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable f11592g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Callable f11593h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f11594i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference f11595j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Collection f11596k;

        b(i5.r rVar, Callable callable, Callable callable2) {
            super(rVar, new v5.a());
            this.f11595j = new AtomicReference();
            this.f11592g = callable;
            this.f11593h = callable2;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f10419d) {
                return;
            }
            this.f10419d = true;
            this.f11594i.dispose();
            j();
            if (e()) {
                this.f10418c.clear();
            }
        }

        @Override // r5.q, z5.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void c(i5.r rVar, Collection collection) {
            this.f10417b.onNext(collection);
        }

        void j() {
            o5.d.a(this.f11595j);
        }

        void k() {
            try {
                Collection collection = (Collection) p5.b.e(this.f11592g.call(), "The buffer supplied is null");
                try {
                    i5.p pVar = (i5.p) p5.b.e(this.f11593h.call(), "The boundary ObservableSource supplied is null");
                    a aVar = new a(this);
                    if (o5.c.a(this.f11595j, (l5.b) this.f11595j.get(), aVar)) {
                        synchronized (this) {
                            try {
                                Collection collection2 = this.f11596k;
                                if (collection2 == null) {
                                    return;
                                }
                                this.f11596k = collection;
                                pVar.subscribe(aVar);
                                g(collection2, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    this.f10419d = true;
                    this.f11594i.dispose();
                    this.f10417b.onError(th2);
                }
            } catch (Throwable th3) {
                m5.b.b(th3);
                dispose();
                this.f10417b.onError(th3);
            }
        }

        @Override // i5.r
        public void onComplete() {
            synchronized (this) {
                try {
                    Collection collection = this.f11596k;
                    if (collection == null) {
                        return;
                    }
                    this.f11596k = null;
                    this.f10418c.offer(collection);
                    this.f10420e = true;
                    if (e()) {
                        z5.r.c(this.f10418c, this.f10417b, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            dispose();
            this.f10417b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f11596k;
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
            if (o5.d.h(this.f11594i, bVar)) {
                this.f11594i = bVar;
                i5.r rVar = this.f10417b;
                try {
                    this.f11596k = (Collection) p5.b.e(this.f11592g.call(), "The buffer supplied is null");
                    try {
                        i5.p pVar = (i5.p) p5.b.e(this.f11593h.call(), "The boundary ObservableSource supplied is null");
                        a aVar = new a(this);
                        this.f11595j.set(aVar);
                        rVar.onSubscribe(this);
                        if (this.f10419d) {
                            return;
                        }
                        pVar.subscribe(aVar);
                    } catch (Throwable th) {
                        m5.b.b(th);
                        this.f10419d = true;
                        bVar.dispose();
                        o5.e.c(th, rVar);
                    }
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    this.f10419d = true;
                    bVar.dispose();
                    o5.e.c(th2, rVar);
                }
            }
        }
    }

    public n(i5.p pVar, Callable callable, Callable callable2) {
        super(pVar);
        this.f11588b = callable;
        this.f11589c = callable2;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new b(new b6.e(rVar), this.f11589c, this.f11588b));
    }
}
