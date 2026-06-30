package p1;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static int a(float f7) {
        return ((int) (((double) f7) + 16384.999999999996d)) - 16384;
    }

    public static int b(float f7) {
        return ((int) (((double) f7) + 16384.0d)) - 16384;
    }

    public static float c(float f7, float f8, float f9) {
        return f7 <= f8 ? f8 : f7 >= f9 ? f9 : f7;
    }

    public static float d(float f7, float f8) {
        return f7 > f8 ? f8 : f7;
    }

    public static int e(int i7, int i8) {
        return i7 > i8 ? i8 : i7;
    }

    public static int f(int i7, int i8) {
        return i7 < i8 ? i8 : i7;
    }
}
