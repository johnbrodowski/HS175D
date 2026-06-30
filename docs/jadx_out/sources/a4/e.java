package a4;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f174c;

    public e(boolean z7, boolean z8, int[] iArr) {
        this.f172a = z7;
        this.f173b = z8;
        this.f174c = (int[]) iArr.clone();
    }

    public int[] a() {
        return this.f174c;
    }

    public boolean b() {
        return this.f172a;
    }

    public boolean c() {
        return this.f173b;
    }
}
