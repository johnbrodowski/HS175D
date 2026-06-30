package s5;

import i5.g;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class d extends s5.a implements n5.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.f f10586c;

    static final class a extends AtomicLong implements g, b7.c {
        private static final long serialVersionUID = -6246093802440953054L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b7.b f10587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.f f10588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        b7.c f10589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f10590d;

        a(b7.b bVar, n5.f fVar) {
            this.f10587a = bVar;
            this.f10588b = fVar;
        }

        @Override // b7.b
        public void b(b7.c cVar) {
            if (y5.b.g(this.f10589c, cVar)) {
                this.f10589c = cVar;
                this.f10587a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // b7.c
        public void cancel() {
            this.f10589c.cancel();
        }

        @Override // b7.b
        public void onComplete() {
            if (this.f10590d) {
                return;
            }
            this.f10590d = true;
            this.f10587a.onComplete();
        }

        @Override // b7.b
        public void onError(Throwable th) {
            if (this.f10590d) {
                c6.a.s(th);
            } else {
                this.f10590d = true;
                this.f10587a.onError(th);
            }
        }

        @Override // b7.b
        public void onNext(Object obj) {
            if (this.f10590d) {
                return;
            }
            if (get() != 0) {
                this.f10587a.onNext(obj);
                z5.d.c(this, 1L);
                return;
            }
            try {
                this.f10588b.accept(obj);
            } catch (Throwable th) {
                m5.b.b(th);
                cancel();
                onError(th);
            }
        }

        @Override // b7.c
        public void request(long j7) {
            if (y5.b.f(j7)) {
                z5.d.a(this, j7);
            }
        }
    }

    public d(i5.f fVar) {
        super(fVar);
        this.f10586c = this;
    }

    @Override // i5.f
    protected void h(b7.b bVar) {
        this.f10568b.g(new a(bVar, this.f10586c));
    }

    @Override // n5.f
    public void accept(Object obj) {
    }
}
