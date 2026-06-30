package e4;

import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static int a(int i7) {
        return b(i7);
    }

    private static int b(int i7) {
        return (i7 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
    }
}
