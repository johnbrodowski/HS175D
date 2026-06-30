package z5;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static int a(int i7) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i7 - 1));
    }
}
