package q1;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f10264b = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10265a = 1;

    public a a(Object obj) {
        this.f10265a = (f10264b * this.f10265a) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f10265a;
    }

    public final a c(boolean z7) {
        this.f10265a = (f10264b * this.f10265a) + (z7 ? 1 : 0);
        return this;
    }
}
