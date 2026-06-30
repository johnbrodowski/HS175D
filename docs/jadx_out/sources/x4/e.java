package x4;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f12873n;

    public e(int i7, boolean z7) {
        this(i7, 15, z7);
    }

    @Override // x4.p
    public int a(int i7) {
        d dVar = this.f13003j;
        if (dVar == null) {
            return -2;
        }
        int iJ = dVar.j(i7);
        if (iJ == 1) {
            this.f12873n = true;
        }
        return iJ;
    }

    public int n() {
        this.f12873n = true;
        d dVar = this.f13003j;
        if (dVar == null) {
            return -2;
        }
        int iK = dVar.k();
        this.f13003j = null;
        f();
        return iK;
    }

    public boolean o() {
        return this.f12873n;
    }

    public int p(int i7, int i8, boolean z7) {
        this.f12873n = false;
        d dVar = new d(this);
        this.f13003j = dVar;
        if (z7) {
            i8 = -i8;
        }
        return dVar.l(i7, i8);
    }

    public e(int i7, int i8, boolean z7) throws g {
        this.f12873n = false;
        int iP = p(i7, i8, z7);
        if (iP == 0) {
            return;
        }
        throw new g(String.valueOf(iP) + ": " + this.f13002i);
    }
}
