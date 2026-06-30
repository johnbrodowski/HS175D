package t5;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends i5.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f11767b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f11769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f11771d;

        a(i5.u uVar, Object obj) {
            this.f11768a = uVar;
            this.f11769b = obj;
        }

        @Override // l5.b
        public void dispose() {
            this.f11770c.dispose();
            this.f11770c = o5.d.DISPOSED;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11770c = o5.d.DISPOSED;
            Object obj = this.f11771d;
            if (obj != null) {
                this.f11771d = null;
                this.f11768a.a(obj);
                return;
            }
            Object obj2 = this.f11769b;
            if (obj2 != null) {
                this.f11768a.a(obj2);
            } else {
                this.f11768a.onError(new NoSuchElementException());
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11770c = o5.d.DISPOSED;
            this.f11771d = null;
            this.f11768a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11771d = obj;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11770c, bVar)) {
                this.f11770c = bVar;
                this.f11768a.onSubscribe(this);
            }
        }
    }

    public q1(i5.p pVar, Object obj) {
        this.f11766a = pVar;
        this.f11767b = obj;
    }

    @Override // i5.t
    protected void e(i5.u uVar) {
        this.f11766a.subscribe(new a(uVar, this.f11767b));
    }
}
