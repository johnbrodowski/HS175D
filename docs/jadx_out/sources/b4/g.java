package b4;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f344e;

    public byte[] a() {
        byte b8 = (byte) this.f340a.e().b();
        byte bE = (byte) this.f340a.e().e();
        byte bD = (byte) this.f340a.e().d();
        byte bC = (byte) this.f340a.e().c();
        byte bG = (byte) this.f340a.g();
        byte bF = (byte) this.f340a.f();
        byte bH = (byte) this.f340a.h();
        byte bI = (byte) this.f340a.i();
        byte bC2 = (byte) this.f340a.c();
        byte bD2 = (byte) this.f340a.d();
        byte b9 = (byte) this.f340a.b();
        int i7 = this.f341b;
        byte b10 = (byte) (i7 & 255);
        byte b11 = (byte) ((i7 >> 8) & 255);
        int i8 = this.f342c;
        byte b12 = (byte) (i8 & 255);
        byte b13 = (byte) ((i8 >> 8) & 255);
        int i9 = this.f343d;
        byte b14 = (byte) (i9 & 255);
        byte b15 = (byte) ((i9 >> 8) & 255);
        int i10 = this.f344e;
        return new byte[]{b8, bE, bD, bC, bG, bF, bH, bI, bC2, bD2, b9, b10, b11, b12, b13, b14, b15, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255)};
    }

    public void b(int i7) {
        this.f343d = i7;
    }

    public void c(int i7) {
        this.f344e = i7;
    }

    public void d(f fVar) {
        this.f340a = fVar;
    }

    public void e(int i7) {
        this.f341b = i7;
    }

    public void f(int i7) {
        this.f342c = i7;
    }
}
