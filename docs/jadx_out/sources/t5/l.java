package t5;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class l extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f11507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f11508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable f11509d;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Callable f11512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Collection f11513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11515f;

        a(i5.r rVar, int i7, Callable callable) {
            this.f11510a = rVar;
            this.f11511b = i7;
            this.f11512c = callable;
        }

        boolean a() {
            try {
                this.f11513d = (Collection) p5.b.e(this.f11512c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11513d = null;
                l5.b bVar = this.f11515f;
                if (bVar == null) {
                    o5.e.c(th, this.f11510a);
                    return false;
                }
                bVar.dispose();
                this.f11510a.onError(th);
                return false;
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f11515f.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            Collection collection = this.f11513d;
            this.f11513d = null;
            if (collection != null && !collection.isEmpty()) {
                this.f11510a.onNext(collection);
            }
            this.f11510a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11513d = null;
            this.f11510a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            Collection collection = this.f11513d;
            if (collection != null) {
                collection.add(obj);
                int i7 = this.f11514e + 1;
                this.f11514e = i7;
                if (i7 >= this.f11511b) {
                    this.f11510a.onNext(collection);
                    this.f11514e = 0;
                    a();
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11515f, bVar)) {
                this.f11515f = bVar;
                this.f11510a.onSubscribe(this);
            }
        }
    }

    static final class b extends AtomicBoolean implements i5.r, l5.b {
        private static final long serialVersionUID = -8223395059921494546L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Callable f11519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final ArrayDeque f11521f = new ArrayDeque();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f11522g;

        b(i5.r rVar, int i7, int i8, Callable callable) {
            this.f11516a = rVar;
            this.f11517b = i7;
            this.f11518c = i8;
            this.f11519d = callable;
        }

        @Override // l5.b
        public void dispose() {
            this.f11520e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            while (!this.f11521f.isEmpty()) {
                this.f11516a.onNext(this.f11521f.poll());
            }
            this.f11516a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11521f.clear();
            this.f11516a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            long j7 = this.f11522g;
            this.f11522g = 1 + j7;
            if (j7 % ((long) this.f11518c) == 0) {
                try {
                    this.f11521f.offer((Collection) p5.b.e(this.f11519d.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."));
                } catch (Throwable th) {
                    this.f11521f.clear();
                    this.f11520e.dispose();
                    this.f11516a.onError(th);
                    return;
                }
            }
            Iterator it = this.f11521f.iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) it.next();
                collection.add(obj);
                if (this.f11517b <= collection.size()) {
                    it.remove();
                    this.f11516a.onNext(collection);
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11520e, bVar)) {
                this.f11520e = bVar;
                this.f11516a.onSubscribe(this);
            }
        }
    }

    public l(i5.p pVar, int i7, int i8, Callable callable) {
        super(pVar);
        this.f11507b = i7;
        this.f11508c = i8;
        this.f11509d = callable;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        int i7 = this.f11508c;
        int i8 = this.f11507b;
        if (i7 != i8) {
            this.f10983a.subscribe(new b(rVar, this.f11507b, this.f11508c, this.f11509d));
            return;
        }
        a aVar = new a(rVar, i8, this.f11509d);
        if (aVar.a()) {
            this.f10983a.subscribe(aVar);
        }
    }
}
