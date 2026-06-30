package v2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final v2.c f12398m = new k(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f12399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f12400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f12401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f12402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    v2.c f12403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    v2.c f12404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    v2.c f12405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    v2.c f12406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f12407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f12408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f12409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f12410l;

    public interface c {
        v2.c a(v2.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i7, int i8) {
        return c(context, i7, i8, 0);
    }

    private static b c(Context context, int i7, int i8, int i9) {
        return d(context, i7, i8, new v2.a(i9));
    }

    private static b d(Context context, int i7, int i8, v2.c cVar) {
        if (i8 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i7);
            i7 = i8;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.ShapeAppearance);
        try {
            int i9 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i9);
            int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i9);
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i9);
            int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i9);
            v2.c cVarM = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, cVar);
            v2.c cVarM2 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, cVarM);
            v2.c cVarM3 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, cVarM);
            v2.c cVarM4 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, cVarM);
            return new b().C(i10, cVarM2).G(i11, cVarM3).x(i12, cVarM4).t(i13, m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i7, int i8) {
        return f(context, attributeSet, i7, i8, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i7, int i8, int i9) {
        return g(context, attributeSet, i7, i8, new v2.a(i9));
    }

    public static b g(Context context, AttributeSet attributeSet, int i7, int i8, v2.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i7, i8);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static v2.c m(TypedArray typedArray, int i7, v2.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i7);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i8 = typedValuePeekValue.type;
        return i8 == 5 ? new v2.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i8 == 6 ? new k(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.f12409k;
    }

    public d i() {
        return this.f12402d;
    }

    public v2.c j() {
        return this.f12406h;
    }

    public d k() {
        return this.f12401c;
    }

    public v2.c l() {
        return this.f12405g;
    }

    public f n() {
        return this.f12410l;
    }

    public f o() {
        return this.f12408j;
    }

    public f p() {
        return this.f12407i;
    }

    public d q() {
        return this.f12399a;
    }

    public v2.c r() {
        return this.f12403e;
    }

    public d s() {
        return this.f12400b;
    }

    public v2.c t() {
        return this.f12404f;
    }

    public boolean u(RectF rectF) {
        boolean z7 = this.f12410l.getClass().equals(f.class) && this.f12408j.getClass().equals(f.class) && this.f12407i.getClass().equals(f.class) && this.f12409k.getClass().equals(f.class);
        float fA = this.f12403e.a(rectF);
        return z7 && ((this.f12404f.a(rectF) > fA ? 1 : (this.f12404f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f12406h.a(rectF) > fA ? 1 : (this.f12406h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f12405g.a(rectF) > fA ? 1 : (this.f12405g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f12400b instanceof l) && (this.f12399a instanceof l) && (this.f12401c instanceof l) && (this.f12402d instanceof l));
    }

    public b v() {
        return new b(this);
    }

    public m w(float f7) {
        return v().o(f7).m();
    }

    public m x(v2.c cVar) {
        return v().p(cVar).m();
    }

    public m y(c cVar) {
        return v().F(cVar.a(r())).J(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }

    private m(b bVar) {
        this.f12399a = bVar.f12411a;
        this.f12400b = bVar.f12412b;
        this.f12401c = bVar.f12413c;
        this.f12402d = bVar.f12414d;
        this.f12403e = bVar.f12415e;
        this.f12404f = bVar.f12416f;
        this.f12405g = bVar.f12417g;
        this.f12406h = bVar.f12418h;
        this.f12407i = bVar.f12419i;
        this.f12408j = bVar.f12420j;
        this.f12409k = bVar.f12421k;
        this.f12410l = bVar.f12422l;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f12411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f12412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f12413c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f12414d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v2.c f12415e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v2.c f12416f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private v2.c f12417g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private v2.c f12418h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f12419i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f12420j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f12421k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f12422l;

        public b() {
            this.f12411a = i.b();
            this.f12412b = i.b();
            this.f12413c = i.b();
            this.f12414d = i.b();
            this.f12415e = new v2.a(0.0f);
            this.f12416f = new v2.a(0.0f);
            this.f12417g = new v2.a(0.0f);
            this.f12418h = new v2.a(0.0f);
            this.f12419i = i.c();
            this.f12420j = i.c();
            this.f12421k = i.c();
            this.f12422l = i.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof l) {
                return ((l) dVar).f12397a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f12343a;
            }
            return -1.0f;
        }

        public b A(v2.c cVar) {
            this.f12417g = cVar;
            return this;
        }

        public b B(f fVar) {
            this.f12419i = fVar;
            return this;
        }

        public b C(int i7, v2.c cVar) {
            return D(i.a(i7)).F(cVar);
        }

        public b D(d dVar) {
            this.f12411a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f7) {
            this.f12415e = new v2.a(f7);
            return this;
        }

        public b F(v2.c cVar) {
            this.f12415e = cVar;
            return this;
        }

        public b G(int i7, v2.c cVar) {
            return H(i.a(i7)).J(cVar);
        }

        public b H(d dVar) {
            this.f12412b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                I(fN);
            }
            return this;
        }

        public b I(float f7) {
            this.f12416f = new v2.a(f7);
            return this;
        }

        public b J(v2.c cVar) {
            this.f12416f = cVar;
            return this;
        }

        public m m() {
            return new m(this);
        }

        public b o(float f7) {
            return E(f7).I(f7).z(f7).v(f7);
        }

        public b p(v2.c cVar) {
            return F(cVar).J(cVar).A(cVar).w(cVar);
        }

        public b q(int i7, float f7) {
            return r(i.a(i7)).o(f7);
        }

        public b r(d dVar) {
            return D(dVar).H(dVar).y(dVar).u(dVar);
        }

        public b s(f fVar) {
            this.f12421k = fVar;
            return this;
        }

        public b t(int i7, v2.c cVar) {
            return u(i.a(i7)).w(cVar);
        }

        public b u(d dVar) {
            this.f12414d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                v(fN);
            }
            return this;
        }

        public b v(float f7) {
            this.f12418h = new v2.a(f7);
            return this;
        }

        public b w(v2.c cVar) {
            this.f12418h = cVar;
            return this;
        }

        public b x(int i7, v2.c cVar) {
            return y(i.a(i7)).A(cVar);
        }

        public b y(d dVar) {
            this.f12413c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                z(fN);
            }
            return this;
        }

        public b z(float f7) {
            this.f12417g = new v2.a(f7);
            return this;
        }

        public b(m mVar) {
            this.f12411a = i.b();
            this.f12412b = i.b();
            this.f12413c = i.b();
            this.f12414d = i.b();
            this.f12415e = new v2.a(0.0f);
            this.f12416f = new v2.a(0.0f);
            this.f12417g = new v2.a(0.0f);
            this.f12418h = new v2.a(0.0f);
            this.f12419i = i.c();
            this.f12420j = i.c();
            this.f12421k = i.c();
            this.f12422l = i.c();
            this.f12411a = mVar.f12399a;
            this.f12412b = mVar.f12400b;
            this.f12413c = mVar.f12401c;
            this.f12414d = mVar.f12402d;
            this.f12415e = mVar.f12403e;
            this.f12416f = mVar.f12404f;
            this.f12417g = mVar.f12405g;
            this.f12418h = mVar.f12406h;
            this.f12419i = mVar.f12407i;
            this.f12420j = mVar.f12408j;
            this.f12421k = mVar.f12409k;
            this.f12422l = mVar.f12410l;
        }
    }

    public m() {
        this.f12399a = i.b();
        this.f12400b = i.b();
        this.f12401c = i.b();
        this.f12402d = i.b();
        this.f12403e = new v2.a(0.0f);
        this.f12404f = new v2.a(0.0f);
        this.f12405g = new v2.a(0.0f);
        this.f12406h = new v2.a(0.0f);
        this.f12407i = i.c();
        this.f12408j = i.c();
        this.f12409k = i.c();
        this.f12410l = i.c();
    }
}
