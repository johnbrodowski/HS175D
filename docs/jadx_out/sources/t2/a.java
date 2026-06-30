package t2;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.TintAwareDrawable;
import v2.h;
import v2.m;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements p, TintAwareDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f10760a;

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f10760a = new b(this.f10760a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f10760a;
        if (bVar.f10762b) {
            bVar.f10761a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10760a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f10760a.f10761a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f10760a.f10761a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f10760a.f10761a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zE = t2.b.e(iArr);
        b bVar = this.f10760a;
        if (bVar.f10762b == zE) {
            return zOnStateChange;
        }
        bVar.f10762b = zE;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f10760a.f10761a.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10760a.f10761a.setColorFilter(colorFilter);
    }

    @Override // v2.p
    public void setShapeAppearanceModel(m mVar) {
        this.f10760a.f10761a.setShapeAppearanceModel(mVar);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i7) {
        this.f10760a.f10761a.setTint(i7);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10760a.f10761a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f10760a.f10761a.setTintMode(mode);
    }

    public a(m mVar) {
        this(new b(new h(mVar)));
    }

    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        h f10761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f10762b;

        public b(h hVar) {
            this.f10761a = hVar;
            this.f10762b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f10761a = (h) bVar.f10761a.getConstantState().newDrawable();
            this.f10762b = bVar.f10762b;
        }
    }

    private a(b bVar) {
        this.f10760a = bVar;
    }
}
