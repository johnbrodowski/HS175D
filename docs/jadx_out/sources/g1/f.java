package g1;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8224c;

    public f() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // g1.h
    public final void i(g gVar) {
        if (j1.i.l(this.f8223b, this.f8224c)) {
            gVar.d(this.f8223b, this.f8224c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f8223b + " and height: " + this.f8224c + ", either provide dimensions in the constructor or call override()");
    }

    public f(int i7, int i8) {
        this.f8223b = i7;
        this.f8224c = i8;
    }

    @Override // g1.h
    public void b(g gVar) {
    }
}
