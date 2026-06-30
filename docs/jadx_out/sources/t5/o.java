package t5;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class o extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable f11646c;

    static final class a extends b6.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f11647b;

        a(b bVar) {
            this.f11647b = bVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11647b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11647b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11647b.j();
        }
    }

    static final class b extends r5.q implements i5.r, l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable f11648g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final i5.p f11649h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f11650i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        l5.b f11651j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Collection f11652k;

        b(i5.r rVar, Callable callable, i5.p pVar) {
            super(rVar, new v5.a());
            this.f11648g = callable;
            this.f11649h = pVar;
        }

        @Override // l5.b
        public void dispose() {
            if (this.f10419d) {
                return;
            }
            this.f10419d = true;
            this.f11651j.dispose();
            this.f11650i.dispose();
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
            try {
                Collection collection = (Collection) p5.b.e(this.f11648g.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        Collection collection2 = this.f11652k;
                        if (collection2 == null) {
                            return;
                        }
                        this.f11652k = collection;
                        g(collection2, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                dispose();
                this.f10417b.onError(th2);
            }
        }

        @Override // i5.r
        public void onComplete() {
            synchronized (this) {
                try {
                    Collection collection = this.f11652k;
                    if (collection == null) {
                        return;
                    }
                    this.f11652k = null;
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
                    Collection collection = this.f11652k;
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
            if (o5.d.h(this.f11650i, bVar)) {
                this.f11650i = bVar;
                try {
                    this.f11652k = (Collection) p5.b.e(this.f11648g.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.f11651j = aVar;
                    this.f10417b.onSubscribe(this);
                    if (this.f10419d) {
                        return;
                    }
                    this.f11649h.subscribe(aVar);
                } catch (Throwable th) {
                    m5.b.b(th);
                    this.f10419d = true;
                    bVar.dispose();
                    o5.e.c(th, this.f10417b);
                }
            }
        }
    }

    public o(i5.p pVar, i5.p pVar2, Callable callable) {
        super(pVar);
        this.f11645b = pVar2;
        this.f11646c = callable;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new b(new b6.e(rVar), this.f11646c, this.f11645b));
    }
}
