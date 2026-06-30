package l5;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static b a() {
        return o5.e.INSTANCE;
    }

    public static b b(Runnable runnable) {
        p5.b.e(runnable, "run is null");
        return new e(runnable);
    }
}
