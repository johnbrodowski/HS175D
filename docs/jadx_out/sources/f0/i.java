package f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f7900a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f7901b;

    public static synchronized void a() {
        if (f7901b) {
            return;
        }
        f7901b = true;
        if (f7900a) {
            return;
        }
        new a0().d("gdx");
    }
}
