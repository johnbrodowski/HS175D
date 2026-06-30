package f0;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static d0 f7872c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h0 f7873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f7874b;

    public static d0 a() {
        if (f7872c == null) {
            f7872c = new d0();
        }
        return f7872c;
    }

    public void b(Object[] objArr, int i7, int i8) {
        if (this.f7874b == null) {
            this.f7874b = new e();
        }
        this.f7874b.c(objArr, i7, i8);
    }

    public void c(Object[] objArr, Comparator comparator, int i7, int i8) {
        if (this.f7873a == null) {
            this.f7873a = new h0();
        }
        this.f7873a.c(objArr, comparator, i7, i8);
    }
}
