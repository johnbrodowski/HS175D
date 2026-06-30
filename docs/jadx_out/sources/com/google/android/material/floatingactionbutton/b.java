package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.core.util.Preconditions;
import j2.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExtendedFloatingActionButton f2063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f2064c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.floatingactionbutton.a f2065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f2066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f2067f;

    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(j2.a.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.D.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f2063b.D.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f7) {
            int colorForState = extendedFloatingActionButton.D.getColorForState(extendedFloatingActionButton.getDrawableState(), b.this.f2063b.D.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (j2.a.a(0.0f, Color.alpha(colorForState) / 255.0f, f7.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f7.floatValue() == 1.0f) {
                extendedFloatingActionButton.D(extendedFloatingActionButton.D);
            } else {
                extendedFloatingActionButton.D(colorStateListValueOf);
            }
        }
    }

    b(ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.a aVar) {
        this.f2063b = extendedFloatingActionButton;
        this.f2062a = extendedFloatingActionButton.getContext();
        this.f2065d = aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void a() {
        this.f2065d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void b() {
        this.f2065d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public h e() {
        return this.f2067f;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void f(h hVar) {
        this.f2067f = hVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public AnimatorSet g() {
        return l(m());
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final List h() {
        return this.f2064c;
    }

    AnimatorSet l(h hVar) {
        ArrayList arrayList = new ArrayList();
        if (hVar.j("opacity")) {
            arrayList.add(hVar.f("opacity", this.f2063b, View.ALPHA));
        }
        if (hVar.j("scale")) {
            arrayList.add(hVar.f("scale", this.f2063b, View.SCALE_Y));
            arrayList.add(hVar.f("scale", this.f2063b, View.SCALE_X));
        }
        if (hVar.j("width")) {
            arrayList.add(hVar.f("width", this.f2063b, ExtendedFloatingActionButton.F));
        }
        if (hVar.j("height")) {
            arrayList.add(hVar.f("height", this.f2063b, ExtendedFloatingActionButton.G));
        }
        if (hVar.j("paddingStart")) {
            arrayList.add(hVar.f("paddingStart", this.f2063b, ExtendedFloatingActionButton.H));
        }
        if (hVar.j("paddingEnd")) {
            arrayList.add(hVar.f("paddingEnd", this.f2063b, ExtendedFloatingActionButton.I));
        }
        if (hVar.j("labelOpacity")) {
            arrayList.add(hVar.f("labelOpacity", this.f2063b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        j2.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final h m() {
        h hVar = this.f2067f;
        if (hVar != null) {
            return hVar;
        }
        if (this.f2066e == null) {
            this.f2066e = h.d(this.f2062a, c());
        }
        return (h) Preconditions.checkNotNull(this.f2066e);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public void onAnimationStart(Animator animator) {
        this.f2065d.c(animator);
    }
}
