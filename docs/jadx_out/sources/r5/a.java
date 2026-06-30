package r5;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i5.r, q5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i5.r f10378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected l5.b f10379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected q5.b f10380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f10381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f10382e;

    public a(i5.r rVar) {
        this.f10378a = rVar;
    }

    protected boolean c() {
        return true;
    }

    @Override // q5.f
    public void clear() {
        this.f10380c.clear();
    }

    protected final void d(Throwable th) {
        m5.b.b(th);
        this.f10379b.dispose();
        onError(th);
    }

    @Override // l5.b
    public void dispose() {
        this.f10379b.dispose();
    }

    protected final int e(int i7) {
        q5.b bVar = this.f10380c;
        if (bVar == null || (i7 & 4) != 0) {
            return 0;
        }
        int iA = bVar.a(i7);
        if (iA != 0) {
            this.f10382e = iA;
        }
        return iA;
    }

    @Override // q5.f
    public boolean isEmpty() {
        return this.f10380c.isEmpty();
    }

    @Override // q5.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // i5.r
    public void onComplete() {
        if (this.f10381d) {
            return;
        }
        this.f10381d = true;
        this.f10378a.onComplete();
    }

    @Override // i5.r
    public void onError(Throwable th) {
        if (this.f10381d) {
            c6.a.s(th);
        } else {
            this.f10381d = true;
            this.f10378a.onError(th);
        }
    }

    @Override // i5.r
    public final void onSubscribe(l5.b bVar) {
        if (o5.d.h(this.f10379b, bVar)) {
            this.f10379b = bVar;
            if (bVar instanceof q5.b) {
                this.f10380c = (q5.b) bVar;
            }
            if (c()) {
                this.f10378a.onSubscribe(this);
                b();
            }
        }
    }

    protected void b() {
    }
}
