package t5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class y extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.n f12121a;

    static final class a extends AtomicReference implements i5.m, l5.b {
        private static final long serialVersionUID = -3434801548987643227L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12122a;

        a(i5.r rVar) {
            this.f12122a = rVar;
        }

        public boolean a() {
            return o5.d.b((l5.b) get());
        }

        public void b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (a()) {
                c6.a.s(th);
                return;
            }
            try {
                this.f12122a.onError(th);
            } finally {
                dispose();
            }
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // i5.e
        public void onComplete() {
            if (a()) {
                return;
            }
            try {
                this.f12122a.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // i5.e
        public void onNext(Object obj) {
            if (obj == null) {
                b(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (a()) {
                    return;
                }
                this.f12122a.onNext(obj);
            }
        }
    }

    public y(i5.n nVar) {
        this.f12121a = nVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar);
        rVar.onSubscribe(aVar);
        try {
            this.f12121a.a(aVar);
        } catch (Throwable th) {
            m5.b.b(th);
            aVar.b(th);
        }
    }
}
