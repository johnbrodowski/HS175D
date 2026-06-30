package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2902a;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p2.a f2905c;

        a(View view, int i7, p2.a aVar) {
            this.f2903a = view;
            this.f2904b = i7;
            this.f2905c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f2903a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f2902a == this.f2904b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                p2.a aVar = this.f2905c;
                expandableBehavior.d((View) aVar, this.f2903a, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f2902a = 0;
    }

    private boolean b(boolean z7) {
        if (!z7) {
            return this.f2902a == 1;
        }
        int i7 = this.f2902a;
        return i7 == 0 || i7 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected p2.a c(CoordinatorLayout coordinatorLayout, View view) {
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = dependencies.get(i7);
            if (layoutDependsOn(coordinatorLayout, view, view2)) {
                return (p2.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean d(View view, View view2, boolean z7, boolean z8);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        p2.a aVar = (p2.a) view2;
        if (!b(aVar.a())) {
            return false;
        }
        this.f2902a = aVar.a() ? 1 : 2;
        return d((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        p2.a aVarC;
        if (ViewCompat.isLaidOut(view) || (aVarC = c(coordinatorLayout, view)) == null || !b(aVarC.a())) {
            return false;
        }
        int i8 = aVarC.a() ? 1 : 2;
        this.f2902a = i8;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i8, aVarC));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2902a = 0;
    }
}
