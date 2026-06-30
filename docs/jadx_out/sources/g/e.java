package g;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f8213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8214b = 1;

    public e(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Object must not be null");
        }
        this.f8213a = obj;
    }

    public void a() {
        this.f8214b--;
    }

    public Object b(Class cls) {
        return this.f8213a;
    }

    public int c() {
        return this.f8214b;
    }

    public void d() {
        this.f8214b++;
    }

    public void e(int i7) {
        this.f8214b = i7;
    }
}
