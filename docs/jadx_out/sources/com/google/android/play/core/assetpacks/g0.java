package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static boolean a(int i7) {
        return i7 == 1 || i7 == 7 || i7 == 2 || i7 == 9 || i7 == 3;
    }

    public static boolean b(int i7) {
        return i7 == 2 || i7 == 7 || i7 == 3;
    }

    static boolean c(int i7, int i8) {
        if (i7 == 5) {
            if (i8 != 5) {
                return true;
            }
            i7 = 5;
        }
        if (i7 == 6) {
            if (i8 != 6 && i8 != 5) {
                return true;
            }
            i7 = 6;
        }
        if (i7 == 4 && i8 != 4) {
            return true;
        }
        if (i7 == 3 && (i8 == 2 || i8 == 7 || i8 == 1 || i8 == 8)) {
            return true;
        }
        if (i7 == 2) {
            return i8 == 1 || i8 == 8;
        }
        return false;
    }

    public static boolean d(int i7) {
        return i7 == 5 || i7 == 6 || i7 == 4;
    }
}
