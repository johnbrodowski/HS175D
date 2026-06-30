package t5;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class q2 {

    public static final class a extends AtomicInteger implements q5.b, Runnable {
        private static final long serialVersionUID = 3880992722410194083L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f11773b;

        public a(i5.r rVar, Object obj) {
            this.f11772a = rVar;
            this.f11773b = obj;
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // q5.f
        public void clear() {
            lazySet(3);
        }

        @Override // l5.b
        public void dispose() {
            set(3);
        }

        @Override // q5.f
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // q5.f
        public boolean offer(Object obj) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // q5.f
        public Object poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f11773b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f11772a.onNext(this.f11773b);
                if (get() == 2) {
                    lazySet(3);
                    this.f11772a.onComplete();
                }
            }
        }
    }

    static final class b extends i5.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f11774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11775b;

        b(Object obj, n5.n nVar) {
            this.f11774a = obj;
            this.f11775b = nVar;
        }

        @Override // i5.l
        public void subscribeActual(i5.r rVar) {
            try {
                i5.p pVar = (i5.p) p5.b.e(this.f11775b.apply(this.f11774a), "The mapper returned a null ObservableSource");
                if (!(pVar instanceof Callable)) {
                    pVar.subscribe(rVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) pVar).call();
                    if (objCall == null) {
                        o5.e.b(rVar);
                        return;
                    }
                    a aVar = new a(rVar, objCall);
                    rVar.onSubscribe(aVar);
                    aVar.run();
                } catch (Throwable th) {
                    m5.b.b(th);
                    o5.e.c(th, rVar);
                }
            } catch (Throwable th2) {
                o5.e.c(th2, rVar);
            }
        }
    }

    public static i5.l a(Object obj, n5.n nVar) {
        return c6.a.o(new b(obj, nVar));
    }

    public static boolean b(i5.p pVar, i5.r rVar, n5.n nVar) {
        if (!(pVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) pVar).call();
            if (objCall == null) {
                o5.e.b(rVar);
                return true;
            }
            try {
                i5.p pVar2 = (i5.p) p5.b.e(nVar.apply(objCall), "The mapper returned a null ObservableSource");
                if (pVar2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) pVar2).call();
                        if (objCall2 == null) {
                            o5.e.b(rVar);
                            return true;
                        }
                        a aVar = new a(rVar, objCall2);
                        rVar.onSubscribe(aVar);
                        aVar.run();
                    } catch (Throwable th) {
                        m5.b.b(th);
                        o5.e.c(th, rVar);
                        return true;
                    }
                } else {
                    pVar2.subscribe(rVar);
                }
                return true;
            } catch (Throwable th2) {
                m5.b.b(th2);
                o5.e.c(th2, rVar);
                return true;
            }
        } catch (Throwable th3) {
            m5.b.b(th3);
            o5.e.c(th3, rVar);
            return true;
        }
    }
}
