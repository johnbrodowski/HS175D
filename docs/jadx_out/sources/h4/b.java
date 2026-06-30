package h4;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8340b = "HS GPS V5";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8341c = "2.0";

    public b(String str) {
        this.f8339a = str;
    }

    public String a() {
        return this.f8339a;
    }

    public String b() {
        return this.f8340b;
    }

    public String c() {
        return this.f8341c;
    }

    public String toString() {
        return "MessageInfo{id='" + this.f8339a + "', sign='" + this.f8340b + "', ver='" + this.f8341c + "'}";
    }
}
