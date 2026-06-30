package x2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.j;
import com.google.android.material.internal.m;
import s2.c;
import s2.d;
import v2.f;
import v2.g;
import v2.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends h implements j.b {
    private static final int P = R$style.Widget_MaterialComponents_Tooltip;
    private static final int Q = R$attr.tooltipStyle;
    private final Paint.FontMetrics A;
    private final j B;
    private final View.OnLayoutChangeListener C;
    private final Rect D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private float K;
    private float L;
    private final float M;
    private float N;
    private float O;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f12796y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Context f12797z;

    /* JADX INFO: renamed from: x2.a$a, reason: collision with other inner class name */
    class ViewOnLayoutChangeListenerC0167a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0167a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            a.this.D0(view);
        }
    }

    private a(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.A = new Paint.FontMetrics();
        j jVar = new j(this);
        this.B = jVar;
        this.C = new ViewOnLayoutChangeListenerC0167a();
        this.D = new Rect();
        this.K = 1.0f;
        this.L = 1.0f;
        this.M = 0.5f;
        this.N = 0.5f;
        this.O = 1.0f;
        this.f12797z = context;
        jVar.e().density = context.getResources().getDisplayMetrics().density;
        jVar.e().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.J = iArr[0];
        view.getWindowVisibleDisplayFrame(this.D);
    }

    private float q0() {
        int i7;
        if (((this.D.right - getBounds().right) - this.J) - this.H < 0) {
            i7 = ((this.D.right - getBounds().right) - this.J) - this.H;
        } else {
            if (((this.D.left - getBounds().left) - this.J) + this.H <= 0) {
                return 0.0f;
            }
            i7 = ((this.D.left - getBounds().left) - this.J) + this.H;
        }
        return i7;
    }

    private float r0() {
        this.B.e().getFontMetrics(this.A);
        Paint.FontMetrics fontMetrics = this.A;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float s0(Rect rect) {
        return rect.centerY() - r0();
    }

    public static a t0(Context context, AttributeSet attributeSet, int i7, int i8) {
        a aVar = new a(context, attributeSet, i7, i8);
        aVar.y0(attributeSet, i7, i8);
        return aVar;
    }

    private f u0() {
        float f7 = -q0();
        float fWidth = ((float) (((double) getBounds().width()) - (((double) this.I) * Math.sqrt(2.0d)))) / 2.0f;
        return new v2.j(new g(this.I), Math.min(Math.max(f7, -fWidth), fWidth));
    }

    private void w0(Canvas canvas) {
        if (this.f12796y == null) {
            return;
        }
        int iS0 = (int) s0(getBounds());
        if (this.B.d() != null) {
            this.B.e().drawableState = getState();
            this.B.j(this.f12797z);
            this.B.e().setAlpha((int) (this.O * 255.0f));
        }
        CharSequence charSequence = this.f12796y;
        canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), iS0, this.B.e());
    }

    private float x0() {
        CharSequence charSequence = this.f12796y;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.B.f(charSequence.toString());
    }

    private void y0(AttributeSet attributeSet, int i7, int i8) {
        TypedArray typedArrayH = m.h(this.f12797z, attributeSet, R$styleable.Tooltip, i7, i8, new int[0]);
        this.I = this.f12797z.getResources().getDimensionPixelSize(R$dimen.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(D().v().s(u0()).m());
        B0(typedArrayH.getText(R$styleable.Tooltip_android_text));
        C0(c.f(this.f12797z, typedArrayH, R$styleable.Tooltip_android_textAppearance));
        a0(ColorStateList.valueOf(typedArrayH.getColor(R$styleable.Tooltip_backgroundTint, l2.a.g(ColorUtils.setAlphaComponent(l2.a.c(this.f12797z, R.attr.colorBackground, a.class.getCanonicalName()), 229), ColorUtils.setAlphaComponent(l2.a.c(this.f12797z, R$attr.colorOnBackground, a.class.getCanonicalName()), 153)))));
        k0(ColorStateList.valueOf(l2.a.c(this.f12797z, R$attr.colorSurface, a.class.getCanonicalName())));
        this.E = typedArrayH.getDimensionPixelSize(R$styleable.Tooltip_android_padding, 0);
        this.F = typedArrayH.getDimensionPixelSize(R$styleable.Tooltip_android_minWidth, 0);
        this.G = typedArrayH.getDimensionPixelSize(R$styleable.Tooltip_android_minHeight, 0);
        this.H = typedArrayH.getDimensionPixelSize(R$styleable.Tooltip_android_layout_margin, 0);
        typedArrayH.recycle();
    }

    public void A0(float f7) {
        this.N = 1.2f;
        this.K = f7;
        this.L = f7;
        this.O = j2.a.b(0.0f, 1.0f, 0.19f, 1.0f, f7);
        invalidateSelf();
    }

    public void B0(CharSequence charSequence) {
        if (TextUtils.equals(this.f12796y, charSequence)) {
            return;
        }
        this.f12796y = charSequence;
        this.B.i(true);
        invalidateSelf();
    }

    public void C0(d dVar) {
        this.B.h(dVar, this.f12797z);
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        invalidateSelf();
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fQ0 = q0();
        float f7 = (float) (-((((double) this.I) * Math.sqrt(2.0d)) - ((double) this.I)));
        canvas.scale(this.K, this.L, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.N));
        canvas.translate(fQ0, f7);
        super.draw(canvas);
        w0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.B.e().getTextSize(), this.G);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.E * 2) + x0(), this.F);
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(D().v().s(u0()).m());
    }

    @Override // v2.h, android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void v0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.C);
    }

    public void z0(View view) {
        if (view == null) {
            return;
        }
        D0(view);
        view.addOnLayoutChangeListener(this.C);
    }
}
