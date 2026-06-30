package h5;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f8352b = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8353a;

    private c(Object obj) {
        this.f8353a = obj;
    }

    public static b a(Object obj) {
        return new c(d.c(obj, "instance cannot be null"));
    }

    @Override // f6.a
    public Object get() {
        return this.f8353a;
    }
}
