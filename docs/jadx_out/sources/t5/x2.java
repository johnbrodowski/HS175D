package t5;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends i5.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f12103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f12104b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f12105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f12106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f12107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f12108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f12109e;

        a(i5.u uVar, Object obj) {
            this.f12105a = uVar;
            this.f12106b = obj;
        }

        @Override // l5.b
        public void dispose() {
            this.f12107c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12109e) {
                return;
            }
            this.f12109e = true;
            Object obj = this.f12108d;
            this.f12108d = null;
            if (obj == null) {
                obj = this.f12106b;
            }
            if (obj != null) {
                this.f12105a.a(obj);
            } else {
                this.f12105a.onError(new NoSuchElementException());
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12109e) {
                c6.a.s(th);
            } else {
                this.f12109e = true;
                this.f12105a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12109e) {
                return;
            }
            if (this.f12108d == null) {
                this.f12108d = obj;
                return;
            }
            this.f12109e = true;
            this.f12107c.dispose();
            this.f12105a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12107c, bVar)) {
                this.f12107c = bVar;
                this.f12105a.onSubscribe(this);
            }
        }
    }

    public x2(i5.p pVar, Object obj) {
        this.f12103a = pVar;
        this.f12104b = obj;
    }

    @Override // i5.t
    public void e(i5.u uVar) {
        this.f12103a.subscribe(new a(uVar, this.f12104b));
    }
}
