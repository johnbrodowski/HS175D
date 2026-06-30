package s5;

import i5.g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f extends s5.a {

    static final class a extends AtomicInteger implements g, b7.c {
        private static final long serialVersionUID = 163080509307634843L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b7.b f10594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b7.c f10595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f10596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f10597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f10598e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f10599f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference f10600g = new AtomicReference();

        a(b7.b bVar) {
            this.f10594a = bVar;
        }

        boolean a(boolean z7, boolean z8, b7.b bVar, AtomicReference atomicReference) {
            if (this.f10598e) {
                atomicReference.lazySet(null);
                return true;
            }
            if (!z7) {
                return false;
            }
            Throwable th = this.f10597d;
            if (th != null) {
                atomicReference.lazySet(null);
                bVar.onError(th);
                return true;
            }
            if (!z8) {
                return false;
            }
            bVar.onComplete();
            return true;
        }

        @Override // b7.b
        public void b(b7.c cVar) {
            if (y5.b.g(this.f10595b, cVar)) {
                this.f10595b = cVar;
                this.f10594a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
        
            if (r7 != r1.get()) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        
            r9 = r13.f10596c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
        
            if (r2.get() != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
        
            r10 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
        
            if (a(r9, r10, r0, r2) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
        
            if (r7 == 0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        
            z5.d.c(r1, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
        
            r4 = addAndGet(-r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void c() {
            /*
                r13 = this;
                int r0 = r13.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                b7.b r0 = r13.f10594a
                java.util.concurrent.atomic.AtomicLong r1 = r13.f10599f
                java.util.concurrent.atomic.AtomicReference r2 = r13.f10600g
                r3 = 1
                r4 = r3
            Lf:
                r5 = 0
                r7 = r5
            L12:
                long r9 = r1.get()
                int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                r10 = 0
                if (r9 == 0) goto L38
                boolean r9 = r13.f10596c
                r11 = 0
                java.lang.Object r11 = r2.getAndSet(r11)
                if (r11 != 0) goto L26
                r12 = r3
                goto L27
            L26:
                r12 = r10
            L27:
                boolean r9 = r13.a(r9, r12, r0, r2)
                if (r9 == 0) goto L2e
                return
            L2e:
                if (r12 == 0) goto L31
                goto L38
            L31:
                r0.onNext(r11)
                r9 = 1
                long r7 = r7 + r9
                goto L12
            L38:
                long r11 = r1.get()
                int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r9 != 0) goto L50
                boolean r9 = r13.f10596c
                java.lang.Object r11 = r2.get()
                if (r11 != 0) goto L49
                r10 = r3
            L49:
                boolean r9 = r13.a(r9, r10, r0, r2)
                if (r9 == 0) goto L50
                return
            L50:
                int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r5 == 0) goto L57
                z5.d.c(r1, r7)
            L57:
                int r4 = -r4
                int r4 = r13.addAndGet(r4)
                if (r4 != 0) goto Lf
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: s5.f.a.c():void");
        }

        @Override // b7.c
        public void cancel() {
            if (this.f10598e) {
                return;
            }
            this.f10598e = true;
            this.f10595b.cancel();
            if (getAndIncrement() == 0) {
                this.f10600g.lazySet(null);
            }
        }

        @Override // b7.b
        public void onComplete() {
            this.f10596c = true;
            c();
        }

        @Override // b7.b
        public void onError(Throwable th) {
            this.f10597d = th;
            this.f10596c = true;
            c();
        }

        @Override // b7.b
        public void onNext(Object obj) {
            this.f10600g.lazySet(obj);
            c();
        }

        @Override // b7.c
        public void request(long j7) {
            if (y5.b.f(j7)) {
                z5.d.a(this.f10599f, j7);
                c();
            }
        }
    }

    public f(i5.f fVar) {
        super(fVar);
    }

    @Override // i5.f
    protected void h(b7.b bVar) {
        this.f10568b.g(new a(bVar));
    }
}
