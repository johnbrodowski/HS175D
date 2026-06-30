package s5;

import i5.g;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class e extends s5.a {

    static final class a extends AtomicLong implements g, b7.c {
        private static final long serialVersionUID = -3176480756392482682L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b7.b f10591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b7.c f10592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f10593c;

        a(b7.b bVar) {
            this.f10591a = bVar;
        }

        @Override // b7.b
        public void b(b7.c cVar) {
            if (y5.b.g(this.f10592b, cVar)) {
                this.f10592b = cVar;
                this.f10591a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // b7.c
        public void cancel() {
            this.f10592b.cancel();
        }

        @Override // b7.b
        public void onComplete() {
            if (this.f10593c) {
                return;
            }
            this.f10593c = true;
            this.f10591a.onComplete();
        }

        @Override // b7.b
        public void onError(Throwable th) {
            if (this.f10593c) {
                c6.a.s(th);
            } else {
                this.f10593c = true;
                this.f10591a.onError(th);
            }
        }

        @Override // b7.b
        public void onNext(Object obj) {
            if (this.f10593c) {
                return;
            }
            if (get() == 0) {
                onError(new m5.c("could not emit value due to lack of requests"));
            } else {
                this.f10591a.onNext(obj);
                z5.d.c(this, 1L);
            }
        }

        @Override // b7.c
        public void request(long j7) {
            if (y5.b.f(j7)) {
                z5.d.a(this, j7);
            }
        }
    }

    public e(i5.f fVar) {
        super(fVar);
    }

    @Override // i5.f
    protected void h(b7.b bVar) {
        this.f10568b.g(new a(bVar));
    }
}
