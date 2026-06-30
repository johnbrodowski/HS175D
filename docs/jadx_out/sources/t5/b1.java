package t5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable f11073a;

    static final class a extends r5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator f11075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f11076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11077d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11078e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f11079f;

        a(i5.r rVar, Iterator it) {
            this.f11074a = rVar;
            this.f11075b = it;
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 1) == 0) {
                return 0;
            }
            this.f11077d = true;
            return 1;
        }

        public boolean b() {
            return this.f11076c;
        }

        void c() {
            while (!b()) {
                try {
                    this.f11074a.onNext(p5.b.e(this.f11075b.next(), "The iterator returned a null value"));
                    if (b()) {
                        return;
                    }
                    try {
                        if (!this.f11075b.hasNext()) {
                            if (b()) {
                                return;
                            }
                            this.f11074a.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        m5.b.b(th);
                        this.f11074a.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    this.f11074a.onError(th2);
                    return;
                }
            }
        }

        @Override // q5.f
        public void clear() {
            this.f11078e = true;
        }

        @Override // l5.b
        public void dispose() {
            this.f11076c = true;
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f11078e;
        }

        @Override // q5.f
        public Object poll() {
            if (this.f11078e) {
                return null;
            }
            if (!this.f11079f) {
                this.f11079f = true;
            } else if (!this.f11075b.hasNext()) {
                this.f11078e = true;
                return null;
            }
            return p5.b.e(this.f11075b.next(), "The iterator returned a null value");
        }
    }

    public b1(Iterable iterable) {
        this.f11073a = iterable;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            Iterator it = this.f11073a.iterator();
            try {
                if (!it.hasNext()) {
                    o5.e.b(rVar);
                    return;
                }
                a aVar = new a(rVar, it);
                rVar.onSubscribe(aVar);
                if (aVar.f11077d) {
                    return;
                }
                aVar.c();
            } catch (Throwable th) {
                m5.b.b(th);
                o5.e.c(th, rVar);
            }
        } catch (Throwable th2) {
            m5.b.b(th2);
            o5.e.c(th2, rVar);
        }
    }
}
