package k1;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: k1.b$b, reason: collision with other inner class name */
    private static class C0081b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f8731a;

        C0081b() {
            super();
        }

        @Override // k1.b
        public void b(boolean z7) {
            this.f8731a = z7;
        }

        @Override // k1.b
        public void c() {
            if (this.f8731a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    private b() {
    }

    public static b a() {
        return new C0081b();
    }

    abstract void b(boolean z7);

    public abstract void c();
}
