package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3157a = new HashMap();

    m1() {
    }

    final synchronized double a(String str) {
        Double d8 = (Double) this.f3157a.get(str);
        if (d8 == null) {
            return 0.0d;
        }
        return d8.doubleValue();
    }

    final synchronized double b(String str, d2 d2Var) {
        double d8;
        int i7 = ((c1) d2Var).f2985i;
        d8 = (((double) ((c1) d2Var).f2984h) + 1.0d) / ((double) i7);
        this.f3157a.put(str, Double.valueOf(d8));
        return d8;
    }

    final synchronized void c(String str) {
        this.f3157a.put(str, Double.valueOf(0.0d));
    }
}
