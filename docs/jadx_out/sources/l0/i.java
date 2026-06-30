package l0;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f8882e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f8884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f8886d;

    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    i(String str, Object obj, b bVar) {
        this.f8885c = j1.h.b(str);
        this.f8883a = obj;
        this.f8884b = (b) j1.h.d(bVar);
    }

    public static i a(String str, Object obj, b bVar) {
        return new i(str, obj, bVar);
    }

    private static b b() {
        return f8882e;
    }

    private byte[] d() {
        if (this.f8886d == null) {
            this.f8886d = this.f8885c.getBytes(h.f8881a);
        }
        return this.f8886d;
    }

    public static i e(String str) {
        return new i(str, null, b());
    }

    public static i f(String str, Object obj) {
        return new i(str, obj, b());
    }

    public Object c() {
        return this.f8883a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f8885c.equals(((i) obj).f8885c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.f8884b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f8885c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f8885c + "'}";
    }

    static class a implements b {
        a() {
        }

        @Override // l0.i.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
