package o2;

import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R$attr;
import s2.b;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f9789d;

    public a(Context context) {
        this.f9786a = b.b(context, R$attr.elevationOverlayEnabled, false);
        this.f9787b = l2.a.b(context, R$attr.elevationOverlayColor, 0);
        this.f9788c = l2.a.b(context, R$attr.colorSurface, 0);
        this.f9789d = context.getResources().getDisplayMetrics().density;
    }

    private boolean f(int i7) {
        return ColorUtils.setAlphaComponent(i7, 255) == this.f9788c;
    }

    public float a(float f7) {
        if (this.f9789d <= 0.0f || f7 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f7 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i7, float f7) {
        float fA = a(f7);
        return ColorUtils.setAlphaComponent(l2.a.h(ColorUtils.setAlphaComponent(i7, 255), this.f9787b, fA), Color.alpha(i7));
    }

    public int c(int i7, float f7) {
        return (this.f9786a && f(i7)) ? b(i7, f7) : i7;
    }

    public int d(float f7) {
        return c(this.f9788c, f7);
    }

    public boolean e() {
        return this.f9786a;
    }
}
