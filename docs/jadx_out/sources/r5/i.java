package r5;

/* JADX INFO: loaded from: classes.dex */
public class i extends b {
    private static final long serialVersionUID = -5502432239815349361L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i5.r f10393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f10394b;

    public i(i5.r rVar) {
        this.f10393a = rVar;
    }

    @Override // q5.c
    public final int a(int i7) {
        if ((i7 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final void b(Object obj) {
        int i7 = get();
        if ((i7 & 54) != 0) {
            return;
        }
        if (i7 == 8) {
            this.f10394b = obj;
            lazySet(16);
        } else {
            lazySet(2);
        }
        i5.r rVar = this.f10393a;
        rVar.onNext(obj);
        if (get() != 4) {
            rVar.onComplete();
        }
    }

    public final boolean c() {
        return get() == 4;
    }

    @Override // q5.f
    public final void clear() {
        lazySet(32);
        this.f10394b = null;
    }

    @Override // l5.b
    public void dispose() {
        set(4);
        this.f10394b = null;
    }

    @Override // q5.f
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // q5.f
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.f10394b;
        this.f10394b = null;
        lazySet(32);
        return obj;
    }
}
