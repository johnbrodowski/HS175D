package y0;

import android.graphics.drawable.Drawable;
import j1.h;
import o0.p;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements s, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Drawable f13133a;

    public a(Drawable drawable) {
        this.f13133a = (Drawable) h.d(drawable);
    }

    @Override // o0.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        return this.f13133a.getConstantState().newDrawable();
    }
}
