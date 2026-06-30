package e6;

import i5.r;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C0067a[] f7780c = new C0067a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C0067a[] f7781d = new C0067a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference f7782a = new AtomicReference(f7781d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f7783b;

    /* JADX INFO: renamed from: e6.a$a, reason: collision with other inner class name */
    static final class C0067a extends AtomicBoolean implements l5.b {
        private static final long serialVersionUID = 3562861878281475070L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r f7784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f7785b;

        C0067a(r rVar, a aVar) {
            this.f7784a = rVar;
            this.f7785b = aVar;
        }

        public boolean a() {
            return get();
        }

        public void b() {
            if (get()) {
                return;
            }
            this.f7784a.onComplete();
        }

        public void c(Throwable th) {
            if (get()) {
                c6.a.s(th);
            } else {
                this.f7784a.onError(th);
            }
        }

        public void d(Object obj) {
            if (get()) {
                return;
            }
            this.f7784a.onNext(obj);
        }

        @Override // l5.b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f7785b.g(this);
            }
        }
    }

    a() {
    }

    public static a f() {
        return new a();
    }

    boolean e(C0067a c0067a) {
        C0067a[] c0067aArr;
        C0067a[] c0067aArr2;
        do {
            c0067aArr = (C0067a[]) this.f7782a.get();
            if (c0067aArr == f7780c) {
                return false;
            }
            int length = c0067aArr.length;
            c0067aArr2 = new C0067a[length + 1];
            System.arraycopy(c0067aArr, 0, c0067aArr2, 0, length);
            c0067aArr2[length] = c0067a;
        } while (!o5.c.a(this.f7782a, c0067aArr, c0067aArr2));
        return true;
    }

    void g(C0067a c0067a) {
        C0067a[] c0067aArr;
        C0067a[] c0067aArr2;
        do {
            c0067aArr = (C0067a[]) this.f7782a.get();
            if (c0067aArr == f7780c || c0067aArr == f7781d) {
                return;
            }
            int length = c0067aArr.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    i7 = -1;
                    break;
                } else if (c0067aArr[i7] == c0067a) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 < 0) {
                return;
            }
            if (length == 1) {
                c0067aArr2 = f7781d;
            } else {
                C0067a[] c0067aArr3 = new C0067a[length - 1];
                System.arraycopy(c0067aArr, 0, c0067aArr3, 0, i7);
                System.arraycopy(c0067aArr, i7 + 1, c0067aArr3, i7, (length - i7) - 1);
                c0067aArr2 = c0067aArr3;
            }
        } while (!o5.c.a(this.f7782a, c0067aArr, c0067aArr2));
    }

    @Override // i5.r
    public void onComplete() {
        Object obj = this.f7782a.get();
        Object obj2 = f7780c;
        if (obj == obj2) {
            return;
        }
        for (C0067a c0067a : (C0067a[]) this.f7782a.getAndSet(obj2)) {
            c0067a.b();
        }
    }

    @Override // i5.r
    public void onError(Throwable th) {
        Object obj = this.f7782a.get();
        Object obj2 = f7780c;
        if (obj == obj2) {
            c6.a.s(th);
            return;
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.f7783b = th;
        for (C0067a c0067a : (C0067a[]) this.f7782a.getAndSet(obj2)) {
            c0067a.c(th);
        }
    }

    @Override // i5.r
    public void onNext(Object obj) {
        if (this.f7782a.get() == f7780c) {
            return;
        }
        if (obj == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        for (C0067a c0067a : (C0067a[]) this.f7782a.get()) {
            c0067a.d(obj);
        }
    }

    @Override // i5.r
    public void onSubscribe(l5.b bVar) {
        if (this.f7782a.get() == f7780c) {
            bVar.dispose();
        }
    }

    @Override // i5.l
    public void subscribeActual(r rVar) {
        C0067a c0067a = new C0067a(rVar, this);
        rVar.onSubscribe(c0067a);
        if (e(c0067a)) {
            if (c0067a.a()) {
                g(c0067a);
            }
        } else {
            Throwable th = this.f7783b;
            if (th != null) {
                rVar.onError(th);
            } else {
                rVar.onComplete();
            }
        }
    }
}
