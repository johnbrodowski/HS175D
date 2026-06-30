package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class s extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.b f11822c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.b f11824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f11825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11827e;

        a(i5.u uVar, Object obj, n5.b bVar) {
            this.f11823a = uVar;
            this.f11824b = bVar;
            this.f11825c = obj;
        }

        @Override // l5.b
        public void dispose() {
            this.f11826d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11827e) {
                return;
            }
            this.f11827e = true;
            this.f11823a.a(this.f11825c);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11827e) {
                c6.a.s(th);
            } else {
                this.f11827e = true;
                this.f11823a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11827e) {
                return;
            }
            try {
                this.f11824b.a(this.f11825c, obj);
            } catch (Throwable th) {
                this.f11826d.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11826d, bVar)) {
                this.f11826d = bVar;
                this.f11823a.onSubscribe(this);
            }
        }
    }

    public s(i5.p pVar, Callable callable, n5.b bVar) {
        this.f11820a = pVar;
        this.f11821b = callable;
        this.f11822c = bVar;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new r(this.f11820a, this.f11821b, this.f11822c));
    }

    @Override // i5.t
    protected void e(i5.u uVar) {
        try {
            this.f11820a.subscribe(new a(uVar, p5.b.e(this.f11821b.call(), "The initialSupplier returned a null value"), this.f11822c));
        } catch (Throwable th) {
            o5.e.d(th, uVar);
        }
    }
}
