package o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f9674a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f9675b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f9676c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f9677d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f9678e = new e();

    static class a extends h {
        a() {
        }

        @Override // o0.h
        public boolean a() {
            return true;
        }

        @Override // o0.h
        public boolean b() {
            return true;
        }

        @Override // o0.h
        public boolean c(l0.a aVar) {
            return aVar == l0.a.REMOTE;
        }

        @Override // o0.h
        public boolean d(boolean z7, l0.a aVar, l0.c cVar) {
            return (aVar == l0.a.RESOURCE_DISK_CACHE || aVar == l0.a.MEMORY_CACHE) ? false : true;
        }
    }

    static class b extends h {
        b() {
        }

        @Override // o0.h
        public boolean a() {
            return false;
        }

        @Override // o0.h
        public boolean b() {
            return false;
        }

        @Override // o0.h
        public boolean c(l0.a aVar) {
            return false;
        }

        @Override // o0.h
        public boolean d(boolean z7, l0.a aVar, l0.c cVar) {
            return false;
        }
    }

    static class c extends h {
        c() {
        }

        @Override // o0.h
        public boolean a() {
            return true;
        }

        @Override // o0.h
        public boolean b() {
            return false;
        }

        @Override // o0.h
        public boolean c(l0.a aVar) {
            return (aVar == l0.a.DATA_DISK_CACHE || aVar == l0.a.MEMORY_CACHE) ? false : true;
        }

        @Override // o0.h
        public boolean d(boolean z7, l0.a aVar, l0.c cVar) {
            return false;
        }
    }

    static class d extends h {
        d() {
        }

        @Override // o0.h
        public boolean a() {
            return false;
        }

        @Override // o0.h
        public boolean b() {
            return true;
        }

        @Override // o0.h
        public boolean c(l0.a aVar) {
            return false;
        }

        @Override // o0.h
        public boolean d(boolean z7, l0.a aVar, l0.c cVar) {
            return (aVar == l0.a.RESOURCE_DISK_CACHE || aVar == l0.a.MEMORY_CACHE) ? false : true;
        }
    }

    static class e extends h {
        e() {
        }

        @Override // o0.h
        public boolean a() {
            return true;
        }

        @Override // o0.h
        public boolean b() {
            return true;
        }

        @Override // o0.h
        public boolean c(l0.a aVar) {
            return aVar == l0.a.REMOTE;
        }

        @Override // o0.h
        public boolean d(boolean z7, l0.a aVar, l0.c cVar) {
            return ((z7 && aVar == l0.a.DATA_DISK_CACHE) || aVar == l0.a.LOCAL) && cVar == l0.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(l0.a aVar);

    public abstract boolean d(boolean z7, l0.a aVar, l0.c cVar);
}
