package t5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f11246e;

    public static final class a extends AtomicInteger implements i5.r, l5.b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final Object f11247i = new Object();
        private static final long serialVersionUID = -3688291656102519502L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f11251d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f11252e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        l5.b f11254g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicBoolean f11255h = new AtomicBoolean();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Map f11253f = new ConcurrentHashMap();

        public a(i5.r rVar, n5.n nVar, n5.n nVar2, int i7, boolean z7) {
            this.f11248a = rVar;
            this.f11249b = nVar;
            this.f11250c = nVar2;
            this.f11251d = i7;
            this.f11252e = z7;
            lazySet(1);
        }

        public void a(Object obj) {
            if (obj == null) {
                obj = f11247i;
            }
            this.f11253f.remove(obj);
            if (decrementAndGet() == 0) {
                this.f11254g.dispose();
            }
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11255h.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f11254g.dispose();
            }
        }

        @Override // i5.r
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.f11253f.values());
            this.f11253f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onComplete();
            }
            this.f11248a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.f11253f.values());
            this.f11253f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onError(th);
            }
            this.f11248a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            try {
                Object objApply = this.f11249b.apply(obj);
                Object obj2 = objApply != null ? objApply : f11247i;
                b bVarD = (b) this.f11253f.get(obj2);
                if (bVarD == null) {
                    if (this.f11255h.get()) {
                        return;
                    }
                    bVarD = b.d(objApply, this.f11251d, this, this.f11252e);
                    this.f11253f.put(obj2, bVarD);
                    getAndIncrement();
                    this.f11248a.onNext(bVarD);
                }
                try {
                    bVarD.onNext(p5.b.e(this.f11250c.apply(obj), "The value supplied is null"));
                } catch (Throwable th) {
                    m5.b.b(th);
                    this.f11254g.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f11254g.dispose();
                onError(th2);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11254g, bVar)) {
                this.f11254g = bVar;
                this.f11248a.onSubscribe(this);
            }
        }
    }

    static final class b extends a6.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f11256b;

        protected b(Object obj, c cVar) {
            super(obj);
            this.f11256b = cVar;
        }

        public static b d(Object obj, int i7, a aVar, boolean z7) {
            return new b(obj, new c(i7, aVar, obj, z7));
        }

        public void onComplete() {
            this.f11256b.c();
        }

        public void onError(Throwable th) {
            this.f11256b.d(th);
        }

        public void onNext(Object obj) {
            this.f11256b.e(obj);
        }

        @Override // i5.l
        protected void subscribeActual(i5.r rVar) {
            this.f11256b.subscribe(rVar);
        }
    }

    static final class c extends AtomicInteger implements l5.b, i5.p {
        private static final long serialVersionUID = -3852313036005250360L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f11257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v5.c f11258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a f11259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f11260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f11261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Throwable f11262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicBoolean f11263g = new AtomicBoolean();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicBoolean f11264h = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference f11265i = new AtomicReference();

        c(int i7, a aVar, Object obj, boolean z7) {
            this.f11258b = new v5.c(i7);
            this.f11259c = aVar;
            this.f11257a = obj;
            this.f11260d = z7;
        }

        boolean a(boolean z7, boolean z8, i5.r rVar, boolean z9) {
            if (this.f11263g.get()) {
                this.f11258b.clear();
                this.f11259c.a(this.f11257a);
                this.f11265i.lazySet(null);
                return true;
            }
            if (!z7) {
                return false;
            }
            if (z9) {
                if (!z8) {
                    return false;
                }
                Throwable th = this.f11262f;
                this.f11265i.lazySet(null);
                if (th != null) {
                    rVar.onError(th);
                } else {
                    rVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f11262f;
            if (th2 != null) {
                this.f11258b.clear();
                this.f11265i.lazySet(null);
                rVar.onError(th2);
                return true;
            }
            if (!z8) {
                return false;
            }
            this.f11265i.lazySet(null);
            rVar.onComplete();
            return true;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            v5.c cVar = this.f11258b;
            boolean z7 = this.f11260d;
            i5.r rVar = (i5.r) this.f11265i.get();
            int iAddAndGet = 1;
            while (true) {
                if (rVar != null) {
                    while (true) {
                        boolean z8 = this.f11261e;
                        Object objPoll = cVar.poll();
                        boolean z9 = objPoll == null;
                        if (a(z8, z9, rVar, z7)) {
                            return;
                        }
                        if (z9) {
                            break;
                        } else {
                            rVar.onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (rVar == null) {
                    rVar = (i5.r) this.f11265i.get();
                }
            }
        }

        public void c() {
            this.f11261e = true;
            b();
        }

        public void d(Throwable th) {
            this.f11262f = th;
            this.f11261e = true;
            b();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11263g.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f11265i.lazySet(null);
                this.f11259c.a(this.f11257a);
            }
        }

        public void e(Object obj) {
            this.f11258b.offer(obj);
            b();
        }

        @Override // i5.p
        public void subscribe(i5.r rVar) {
            if (!this.f11264h.compareAndSet(false, true)) {
                o5.e.c(new IllegalStateException("Only one Observer allowed!"), rVar);
                return;
            }
            rVar.onSubscribe(this);
            this.f11265i.lazySet(rVar);
            if (this.f11263g.get()) {
                this.f11265i.lazySet(null);
            } else {
                b();
            }
        }
    }

    public f1(i5.p pVar, n5.n nVar, n5.n nVar2, int i7, boolean z7) {
        super(pVar);
        this.f11243b = nVar;
        this.f11244c = nVar2;
        this.f11245d = i7;
        this.f11246e = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11243b, this.f11244c, this.f11245d, this.f11246e));
    }
}
