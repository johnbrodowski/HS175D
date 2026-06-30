package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f2268n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f2269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f2270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2271c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2273e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2280l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2272d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f2274f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2275g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f2276h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f2277i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2278j = f2268n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2279k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f2281m = null;

    static class a extends Exception {
    }

    private i(CharSequence charSequence, TextPaint textPaint, int i7) {
        this.f2269a = charSequence;
        this.f2270b = textPaint;
        this.f2271c = i7;
        this.f2273e = charSequence.length();
    }

    public static i b(CharSequence charSequence, TextPaint textPaint, int i7) {
        return new i(charSequence, textPaint, i7);
    }

    public StaticLayout a() {
        if (this.f2269a == null) {
            this.f2269a = "";
        }
        int iMax = Math.max(0, this.f2271c);
        CharSequence charSequenceEllipsize = this.f2269a;
        if (this.f2275g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f2270b, iMax, this.f2281m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f2273e);
        this.f2273e = iMin;
        if (this.f2280l && this.f2275g == 1) {
            this.f2274f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f2272d, iMin, this.f2270b, iMax);
        builderObtain.setAlignment(this.f2274f);
        builderObtain.setIncludePad(this.f2279k);
        builderObtain.setTextDirection(this.f2280l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f2281m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f2275g);
        float f7 = this.f2276h;
        if (f7 != 0.0f || this.f2277i != 1.0f) {
            builderObtain.setLineSpacing(f7, this.f2277i);
        }
        if (this.f2275g > 1) {
            builderObtain.setHyphenationFrequency(this.f2278j);
        }
        return builderObtain.build();
    }

    public i c(Layout.Alignment alignment) {
        this.f2274f = alignment;
        return this;
    }

    public i d(TextUtils.TruncateAt truncateAt) {
        this.f2281m = truncateAt;
        return this;
    }

    public i e(int i7) {
        this.f2278j = i7;
        return this;
    }

    public i f(boolean z7) {
        this.f2279k = z7;
        return this;
    }

    public i g(boolean z7) {
        this.f2280l = z7;
        return this;
    }

    public i h(float f7, float f8) {
        this.f2276h = f7;
        this.f2277i = f8;
        return this;
    }

    public i i(int i7) {
        this.f2275g = i7;
        return this;
    }
}
