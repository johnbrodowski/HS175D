package s2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f10491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f10492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f10493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f10494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f10500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f10501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f10503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f10505o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10506p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f10507q;

    class a extends ResourcesCompat.FontCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f10508a;

        a(f fVar) {
            this.f10508a = fVar;
        }

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        public void onFontRetrievalFailed(int i7) {
            d.this.f10506p = true;
            this.f10508a.a(i7);
        }

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        public void onFontRetrieved(Typeface typeface) {
            d dVar = d.this;
            dVar.f10507q = Typeface.create(typeface, dVar.f10496f);
            d.this.f10506p = true;
            this.f10508a.b(d.this.f10507q, false);
        }
    }

    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextPaint f10510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f10511b;

        b(TextPaint textPaint, f fVar) {
            this.f10510a = textPaint;
            this.f10511b = fVar;
        }

        @Override // s2.f
        public void a(int i7) {
            this.f10511b.a(i7);
        }

        @Override // s2.f
        public void b(Typeface typeface, boolean z7) {
            d.this.l(this.f10510a, typeface);
            this.f10511b.b(typeface, z7);
        }
    }

    public d(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.TextAppearance);
        this.f10504n = typedArrayObtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f);
        this.f10491a = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColor);
        this.f10492b = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        this.f10493c = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.f10496f = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.f10497g = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, R$styleable.TextAppearance_fontFamily, R$styleable.TextAppearance_android_fontFamily);
        this.f10505o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f10495e = typedArrayObtainStyledAttributes.getString(iE);
        this.f10498h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.f10494d = c.a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.f10499i = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f10500j = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f10501k = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i7, R$styleable.MaterialTextAppearance);
        int i8 = R$styleable.MaterialTextAppearance_android_letterSpacing;
        this.f10502l = typedArrayObtainStyledAttributes2.hasValue(i8);
        this.f10503m = typedArrayObtainStyledAttributes2.getFloat(i8, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f10507q == null && (str = this.f10495e) != null) {
            this.f10507q = Typeface.create(str, this.f10496f);
        }
        if (this.f10507q == null) {
            int i7 = this.f10497g;
            if (i7 == 1) {
                this.f10507q = Typeface.SANS_SERIF;
            } else if (i7 == 2) {
                this.f10507q = Typeface.SERIF;
            } else if (i7 != 3) {
                this.f10507q = Typeface.DEFAULT;
            } else {
                this.f10507q = Typeface.MONOSPACE;
            }
            this.f10507q = Typeface.create(this.f10507q, this.f10496f);
        }
    }

    private boolean i(Context context) {
        if (e.a()) {
            return true;
        }
        int i7 = this.f10505o;
        return (i7 != 0 ? ResourcesCompat.getCachedFont(context, i7) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f10507q;
    }

    public Typeface f(Context context) {
        if (this.f10506p) {
            return this.f10507q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface font = ResourcesCompat.getFont(context, this.f10505o);
                this.f10507q = font;
                if (font != null) {
                    this.f10507q = Typeface.create(font, this.f10496f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e8) {
                Log.d("TextAppearance", "Error loading font " + this.f10495e, e8);
            }
        }
        d();
        this.f10506p = true;
        return this.f10507q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        l(textPaint, e());
        h(context, new b(textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (i(context)) {
            f(context);
        } else {
            d();
        }
        int i7 = this.f10505o;
        if (i7 == 0) {
            this.f10506p = true;
        }
        if (this.f10506p) {
            fVar.b(this.f10507q, true);
            return;
        }
        try {
            ResourcesCompat.getFont(context, i7, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f10506p = true;
            fVar.a(1);
        } catch (Exception e8) {
            Log.d("TextAppearance", "Error loading font " + this.f10495e, e8);
            this.f10506p = true;
            fVar.a(-3);
        }
    }

    public void j(Context context, TextPaint textPaint, f fVar) {
        k(context, textPaint, fVar);
        ColorStateList colorStateList = this.f10491a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : ViewCompat.MEASURED_STATE_MASK);
        float f7 = this.f10501k;
        float f8 = this.f10499i;
        float f9 = this.f10500j;
        ColorStateList colorStateList2 = this.f10494d;
        textPaint.setShadowLayer(f7, f8, f9, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void k(Context context, TextPaint textPaint, f fVar) {
        if (i(context)) {
            l(textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void l(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i7 = (~typeface.getStyle()) & this.f10496f;
        textPaint.setFakeBoldText((i7 & 1) != 0);
        textPaint.setTextSkewX((i7 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f10504n);
        if (this.f10502l) {
            textPaint.setLetterSpacing(this.f10503m);
        }
    }
}
