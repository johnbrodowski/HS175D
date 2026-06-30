package f1;

/* JADX INFO: loaded from: classes.dex */
public class g implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f8122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f8123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f8124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8125d;

    public g(b bVar) {
        this.f8124c = bVar;
    }

    private boolean h() {
        b bVar = this.f8124c;
        return bVar == null || bVar.b(this);
    }

    private boolean i() {
        b bVar = this.f8124c;
        return bVar == null || bVar.c(this);
    }

    private boolean j() {
        b bVar = this.f8124c;
        return bVar != null && bVar.d();
    }

    @Override // f1.a
    public void a() {
        this.f8125d = true;
        if (!this.f8123b.isRunning()) {
            this.f8123b.a();
        }
        if (!this.f8125d || this.f8122a.isRunning()) {
            return;
        }
        this.f8122a.a();
    }

    @Override // f1.b
    public boolean b(a aVar) {
        return h() && aVar.equals(this.f8122a) && !d();
    }

    @Override // f1.b
    public boolean c(a aVar) {
        return i() && (aVar.equals(this.f8122a) || !this.f8122a.f());
    }

    @Override // f1.a
    public void clear() {
        this.f8125d = false;
        this.f8123b.clear();
        this.f8122a.clear();
    }

    @Override // f1.b
    public boolean d() {
        return j() || f();
    }

    @Override // f1.b
    public void e(a aVar) {
        if (aVar.equals(this.f8123b)) {
            return;
        }
        b bVar = this.f8124c;
        if (bVar != null) {
            bVar.e(this);
        }
        if (this.f8123b.g()) {
            return;
        }
        this.f8123b.clear();
    }

    @Override // f1.a
    public boolean f() {
        return this.f8122a.f() || this.f8123b.f();
    }

    @Override // f1.a
    public boolean g() {
        return this.f8122a.g() || this.f8123b.g();
    }

    @Override // f1.a
    public boolean isCancelled() {
        return this.f8122a.isCancelled();
    }

    @Override // f1.a
    public boolean isRunning() {
        return this.f8122a.isRunning();
    }

    public void k(a aVar, a aVar2) {
        this.f8122a = aVar;
        this.f8123b = aVar2;
    }

    @Override // f1.a
    public void pause() {
        this.f8125d = false;
        this.f8122a.pause();
        this.f8123b.pause();
    }

    @Override // f1.a
    public void recycle() {
        this.f8122a.recycle();
        this.f8123b.recycle();
    }
}
