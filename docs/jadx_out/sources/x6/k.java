package x6;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f13052a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f13053b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f13054c = new c();

    static class a implements j {
        a() {
        }

        @Override // x6.j
        public boolean a(g gVar) {
            return true;
        }
    }

    static class b implements j {
        b() {
        }

        @Override // x6.j
        public boolean a(g gVar) {
            return gVar != null;
        }
    }

    static class c implements j {
        c() {
        }

        @Override // x6.j
        public boolean a(g gVar) {
            return gVar != null && gVar.e();
        }
    }
}
