package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class Pow2 {
    private Pow2() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean isPowerOfTwo(int i7) {
        return (i7 & (i7 + (-1))) == 0;
    }

    public static int roundToPowerOfTwo(int i7) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i7 - 1));
    }
}
