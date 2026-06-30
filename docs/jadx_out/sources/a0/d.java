package a0;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Random f41a = new g();

    public static boolean a(float f7, float f8) {
        return Math.abs(f7 - f8) <= 1.0E-6f;
    }

    public static boolean b(float f7, float f8, float f9) {
        return Math.abs(f7 - f8) <= f9;
    }

    public static boolean c(int i7) {
        return i7 != 0 && (i7 & (i7 + (-1))) == 0;
    }

    public static int d(int i7) {
        if (i7 == 0) {
            return 1;
        }
        int i8 = i7 - 1;
        int i9 = i8 | (i8 >> 1);
        int i10 = i9 | (i9 >> 2);
        int i11 = i10 | (i10 >> 4);
        int i12 = i11 | (i11 >> 8);
        return (i12 | (i12 >> 16)) + 1;
    }

    public static int e(int i7) {
        return f41a.nextInt(i7 + 1);
    }
}
