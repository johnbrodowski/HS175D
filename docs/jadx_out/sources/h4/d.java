package h4;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8348d;

    public d(String str, String str2, String str3) {
        this.f8346b = str;
        this.f8347c = str2;
        this.f8348d = str3;
    }

    public String a() {
        return this.f8346b;
    }

    public String b() {
        return this.f8347c;
    }

    public String c() {
        return this.f8348d;
    }

    public String toString() {
        return "UserInfo{id=" + this.f8345a + ", name='" + this.f8346b + "', password='" + this.f8347c + "', platform='" + this.f8348d + "'}";
    }
}
