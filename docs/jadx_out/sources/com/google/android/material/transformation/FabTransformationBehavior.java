package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.circularreveal.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import j2.h;
import j2.i;
import j2.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f2909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f2910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f2911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f2912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f2914h;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f2917c;

        a(boolean z7, View view, View view2) {
            this.f2915a = z7;
            this.f2916b = view;
            this.f2917c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f2915a) {
                return;
            }
            this.f2916b.setVisibility(4);
            this.f2917c.setAlpha(1.0f);
            this.f2917c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f2915a) {
                this.f2916b.setVisibility(0);
                this.f2917c.setAlpha(0.0f);
                this.f2917c.setVisibility(4);
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2919a;

        b(View view) {
            this.f2919a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f2919a.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.circularreveal.c f2921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f2922b;

        c(com.google.android.material.circularreveal.c cVar, Drawable drawable) {
            this.f2921a = cVar;
            this.f2922b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2921a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f2921a.setCircularRevealOverlayDrawable(this.f2922b);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.circularreveal.c f2924a;

        d(com.google.android.material.circularreveal.c cVar) {
            this.f2924a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.e revealInfo = this.f2924a.getRevealInfo();
            revealInfo.f1848c = Float.MAX_VALUE;
            this.f2924a.setRevealInfo(revealInfo);
        }
    }

    protected static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f2926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j f2927b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
        this.f2909c = new Rect();
        this.f2910d = new RectF();
        this.f2911e = new RectF();
        this.f2912f = new int[2];
    }

    private ViewGroup B(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    private ViewGroup g(View view) {
        View viewFindViewById = view.findViewById(R$id.mtrl_child_content_container);
        return viewFindViewById != null ? B(viewFindViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? B(((ViewGroup) view).getChildAt(0)) : B(view);
    }

    private void h(View view, e eVar, i iVar, i iVar2, float f7, float f8, float f9, float f10, RectF rectF) {
        float fO = o(eVar, iVar, f7, f9);
        float fO2 = o(eVar, iVar2, f8, f10);
        Rect rect = this.f2909c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f2910d;
        rectF2.set(rect);
        RectF rectF3 = this.f2911e;
        p(view, rectF3);
        rectF3.offset(fO, fO2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void i(View view, RectF rectF) {
        p(view, rectF);
        rectF.offset(this.f2913g, this.f2914h);
    }

    private Pair j(float f7, float f8, boolean z7, e eVar) {
        i iVarH;
        i iVarH2;
        if (f7 == 0.0f || f8 == 0.0f) {
            iVarH = eVar.f2926a.h("translationXLinear");
            iVarH2 = eVar.f2926a.h("translationYLinear");
        } else if ((!z7 || f8 >= 0.0f) && (z7 || f8 <= 0.0f)) {
            iVarH = eVar.f2926a.h("translationXCurveDownwards");
            iVarH2 = eVar.f2926a.h("translationYCurveDownwards");
        } else {
            iVarH = eVar.f2926a.h("translationXCurveUpwards");
            iVarH2 = eVar.f2926a.h("translationYCurveUpwards");
        }
        return new Pair(iVarH, iVarH2);
    }

    private float k(View view, View view2, j jVar) {
        RectF rectF = this.f2910d;
        RectF rectF2 = this.f2911e;
        i(view, rectF);
        p(view2, rectF2);
        rectF2.offset(-m(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float l(View view, View view2, j jVar) {
        RectF rectF = this.f2910d;
        RectF rectF2 = this.f2911e;
        i(view, rectF);
        p(view2, rectF2);
        rectF2.offset(0.0f, -n(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float m(View view, View view2, j jVar) {
        float fCenterX;
        float fCenterX2;
        float f7;
        RectF rectF = this.f2910d;
        RectF rectF2 = this.f2911e;
        i(view, rectF);
        p(view2, rectF2);
        int i7 = jVar.f8620a & 7;
        if (i7 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i7 == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i7 != 5) {
                f7 = 0.0f;
                return f7 + jVar.f8621b;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f7 = fCenterX - fCenterX2;
        return f7 + jVar.f8621b;
    }

    private float n(View view, View view2, j jVar) {
        float fCenterY;
        float fCenterY2;
        float f7;
        RectF rectF = this.f2910d;
        RectF rectF2 = this.f2911e;
        i(view, rectF);
        p(view2, rectF2);
        int i7 = jVar.f8620a & 112;
        if (i7 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i7 == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i7 != 80) {
                f7 = 0.0f;
                return f7 + jVar.f8622c;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f7 = fCenterY - fCenterY2;
        return f7 + jVar.f8622c;
    }

    private float o(e eVar, i iVar, float f7, float f8) {
        long jC = iVar.c();
        long jD = iVar.d();
        i iVarH = eVar.f2926a.h("expansion");
        return j2.a.a(f7, f8, iVar.e().getInterpolation((((iVarH.c() + iVarH.d()) + 17) - jC) / jD));
    }

    private void p(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f2912f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void q(View view, View view2, boolean z7, boolean z8, e eVar, List list, List list2) {
        ViewGroup viewGroupG;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof com.google.android.material.circularreveal.c) && com.google.android.material.circularreveal.b.f1832j == 0) || (viewGroupG = g(view2)) == null) {
                return;
            }
            if (z7) {
                if (!z8) {
                    j2.d.f8606a.set(viewGroupG, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupG, (Property<ViewGroup, Float>) j2.d.f8606a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupG, (Property<ViewGroup, Float>) j2.d.f8606a, 0.0f);
            }
            eVar.f2926a.h("contentFade").a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(View view, View view2, boolean z7, boolean z8, e eVar, List list, List list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            int iZ = z(view);
            int i7 = 16777215 & iZ;
            if (z7) {
                if (!z8) {
                    cVar.setCircularRevealScrimColor(iZ);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, (Property<com.google.android.material.circularreveal.c, Integer>) c.d.f1845a, i7);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, (Property<com.google.android.material.circularreveal.c, Integer>) c.d.f1845a, iZ);
            }
            objectAnimatorOfInt.setEvaluator(j2.c.b());
            eVar.f2926a.h("color").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    private void s(View view, View view2, boolean z7, e eVar, List list) {
        float fM = m(view, view2, eVar.f2927b);
        float fN = n(view, view2, eVar.f2927b);
        Pair pairJ = j(fM, fN, z7, eVar);
        i iVar = (i) pairJ.first;
        i iVar2 = (i) pairJ.second;
        Property property = View.TRANSLATION_X;
        if (!z7) {
            fM = this.f2913g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM);
        Property property2 = View.TRANSLATION_Y;
        if (!z7) {
            fN = this.f2914h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fN);
        iVar.a(objectAnimatorOfFloat);
        iVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private void t(View view, View view2, boolean z7, boolean z8, e eVar, List list, List list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float elevation = ViewCompat.getElevation(view2) - ViewCompat.getElevation(view);
        if (z7) {
            if (!z8) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        eVar.f2926a.h("elevation").a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(View view, View view2, boolean z7, boolean z8, e eVar, float f7, float f8, List list, List list2) {
        Animator animatorA;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            float fK = k(view, view2, eVar.f2927b);
            float fL = l(view, view2, eVar.f2927b);
            ((FloatingActionButton) view).i(this.f2909c);
            float fWidth = this.f2909c.width() / 2.0f;
            i iVarH = eVar.f2926a.h("expansion");
            if (z7) {
                if (!z8) {
                    cVar.setRevealInfo(new c.e(fK, fL, fWidth));
                }
                if (z8) {
                    fWidth = cVar.getRevealInfo().f1848c;
                }
                animatorA = com.google.android.material.circularreveal.a.a(cVar, fK, fL, q2.a.b(fK, fL, 0.0f, 0.0f, f7, f8));
                animatorA.addListener(new d(cVar));
                x(view2, iVarH.c(), (int) fK, (int) fL, fWidth, list);
            } else {
                float f9 = cVar.getRevealInfo().f1848c;
                Animator animatorA2 = com.google.android.material.circularreveal.a.a(cVar, fK, fL, fWidth);
                int i7 = (int) fK;
                int i8 = (int) fL;
                x(view2, iVarH.c(), i7, i8, f9, list);
                w(view2, iVarH.c(), iVarH.d(), eVar.f2926a.i(), i7, i8, fWidth, list);
                animatorA = animatorA2;
            }
            iVarH.a(animatorA);
            list.add(animatorA);
            list2.add(com.google.android.material.circularreveal.a.b(cVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(View view, View view2, boolean z7, boolean z8, e eVar, List list, List list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof com.google.android.material.circularreveal.c) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z7) {
                if (!z8) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) j2.e.f8607b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) j2.e.f8607b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new b(view2));
            eVar.f2926a.h("iconFade").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new c(cVar, drawable));
        }
    }

    private void w(View view, long j7, long j8, long j9, int i7, int i8, float f7, List list) {
        long j10 = j7 + j8;
        if (j10 < j9) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i7, i8, f7, f7);
            animatorCreateCircularReveal.setStartDelay(j10);
            animatorCreateCircularReveal.setDuration(j9 - j10);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void x(View view, long j7, int i7, int i8, float f7, List list) {
        if (j7 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i7, i8, f7, f7);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j7);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void y(View view, View view2, boolean z7, boolean z8, e eVar, List list, List list2, RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM = m(view, view2, eVar.f2927b);
        float fN = n(view, view2, eVar.f2927b);
        Pair pairJ = j(fM, fN, z7, eVar);
        i iVar = (i) pairJ.first;
        i iVar2 = (i) pairJ.second;
        if (z7) {
            if (!z8) {
                view2.setTranslationX(-fM);
                view2.setTranslationY(-fN);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            h(view2, eVar, iVar, iVar2, -fM, -fN, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fN);
        }
        iVar.a(objectAnimatorOfFloat);
        iVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private int z(View view) {
        ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(view);
        if (backgroundTintList != null) {
            return backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor());
        }
        return 0;
    }

    protected abstract e A(Context context, boolean z7);

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet f(View view, View view2, boolean z7, boolean z8) {
        e eVarA = A(view2.getContext(), z7);
        if (z7) {
            this.f2913g = view.getTranslationX();
            this.f2914h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        t(view, view2, z7, z8, eVarA, arrayList, arrayList2);
        RectF rectF = this.f2910d;
        y(view, view2, z7, z8, eVarA, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        s(view, view2, z7, eVarA, arrayList);
        v(view, view2, z7, z8, eVarA, arrayList, arrayList2);
        u(view, view2, z7, z8, eVarA, fWidth, fHeight, arrayList, arrayList2);
        r(view, view2, z7, z8, eVarA, arrayList, arrayList2);
        q(view, view2, z7, z8, eVarA, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        j2.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z7, view2, view));
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i7));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        if (layoutParams.dodgeInsetEdges == 0) {
            layoutParams.dodgeInsetEdges = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2909c = new Rect();
        this.f2910d = new RectF();
        this.f2911e = new RectF();
        this.f2912f = new int[2];
    }
}
