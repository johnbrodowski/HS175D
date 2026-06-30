package f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static int a(float f7) {
        return Float.floatToIntBits(f7);
    }

    public static int b(float f7) {
        return Float.floatToRawIntBits(f7);
    }

    public static float c(int i7) {
        return Float.intBitsToFloat(i7 & (-16777217));
    }
}
