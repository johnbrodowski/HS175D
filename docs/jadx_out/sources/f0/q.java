package f0;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7979b;

    public q(String str, int i7) {
        this.f7978a = str;
        this.f7979b = i7;
    }

    public void a(String str) {
        if (this.f7979b >= 3) {
            f.f.f7817a.d(this.f7978a, str);
        }
    }

    public void b(String str) {
        if (this.f7979b >= 1) {
            f.f.f7817a.f(this.f7978a, str);
        }
    }

    public void c(String str, Throwable th) {
        if (this.f7979b >= 1) {
            f.f.f7817a.g(this.f7978a, str, th);
        }
    }

    public int d() {
        return this.f7979b;
    }

    public void e(String str) {
        if (this.f7979b >= 2) {
            f.f.f7817a.e(this.f7978a, str);
        }
    }
}
