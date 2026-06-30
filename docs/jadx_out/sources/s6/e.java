package s6;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
abstract class e {
    public static final void a(boolean z7, Number step) {
        j.e(step, "step");
        if (z7) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }
}
