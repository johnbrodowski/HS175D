package z4;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f13272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13273b = 1;

    public boolean a() {
        int i7 = this.f13273b;
        return i7 == 2 || i7 == 4;
    }

    public void b(String str) {
        this.f13272a = str;
    }

    public void c(int i7) {
        this.f13273b = i7;
    }

    public String toString() {
        return "DynamicPermissionEntity{permissionName='" + this.f13272a + "', permissionState=" + this.f13273b + '}';
    }
}
