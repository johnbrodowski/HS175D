package t5;

/* JADX INFO: loaded from: classes.dex */
public final class w2 extends i5.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f12062a;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.i f12063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f12064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12066d;

        a(i5.i iVar) {
            this.f12063a = iVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12064b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12066d) {
                return;
            }
            this.f12066d = true;
            Object obj = this.f12065c;
            this.f12065c = null;
            if (obj == null) {
                this.f12063a.onComplete();
            } else {
                this.f12063a.a(obj);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12066d) {
                c6.a.s(th);
            } else {
                this.f12066d = true;
                this.f12063a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12066d) {
                return;
            }
            if (this.f12065c == null) {
                this.f12065c = obj;
                return;
            }
            this.f12066d = true;
            this.f12064b.dispose();
            this.f12063a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12064b, bVar)) {
                this.f12064b = bVar;
                this.f12063a.onSubscribe(this);
            }
        }
    }

    public w2(i5.p pVar) {
        this.f12062a = pVar;
    }

    @Override // i5.h
    public void d(i5.i iVar) {
        this.f12062a.subscribe(new a(iVar));
    }
}
