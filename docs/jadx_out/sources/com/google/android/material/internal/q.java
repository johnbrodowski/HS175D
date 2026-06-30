package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2294a;

        a(View view) {
            this.f2294a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f2294a.getContext().getSystemService("input_method")).showSoftInput(this.f2294a, 1);
        }
    }

    static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f2297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f2298d;

        b(boolean z7, boolean z8, boolean z9, e eVar) {
            this.f2295a = z7;
            this.f2296b = z8;
            this.f2297c = z9;
            this.f2298d = eVar;
        }

        @Override // com.google.android.material.internal.q.e
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, f fVar) {
            if (this.f2295a) {
                fVar.f2304d += windowInsetsCompat.getSystemWindowInsetBottom();
            }
            boolean zH = q.h(view);
            if (this.f2296b) {
                if (zH) {
                    fVar.f2303c += windowInsetsCompat.getSystemWindowInsetLeft();
                } else {
                    fVar.f2301a += windowInsetsCompat.getSystemWindowInsetLeft();
                }
            }
            if (this.f2297c) {
                if (zH) {
                    fVar.f2301a += windowInsetsCompat.getSystemWindowInsetRight();
                } else {
                    fVar.f2303c += windowInsetsCompat.getSystemWindowInsetRight();
                }
            }
            fVar.a(view);
            e eVar = this.f2298d;
            return eVar != null ? eVar.a(view, windowInsetsCompat, fVar) : windowInsetsCompat;
        }
    }

    static class c implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f2299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f2300b;

        c(e eVar, f fVar) {
            this.f2299a = eVar;
            this.f2300b = fVar;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f2299a.a(view, windowInsetsCompat, new f(this.f2300b));
        }
    }

    static class d implements View.OnAttachStateChangeListener {
        d() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            ViewCompat.requestApplyInsets(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface e {
        WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, f fVar);
    }

    public static void a(View view, AttributeSet attributeSet, int i7, int i8, e eVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, R$styleable.Insets, i7, i8);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Insets_paddingBottomSystemWindowInsets, false);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Insets_paddingLeftSystemWindowInsets, false);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Insets_paddingRightSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        b(view, new b(z7, z8, z9, eVar));
    }

    public static void b(View view, e eVar) {
        ViewCompat.setOnApplyWindowInsetsListener(view, new c(eVar, new f(ViewCompat.getPaddingStart(view), view.getPaddingTop(), ViewCompat.getPaddingEnd(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(Context context, int i7) {
        return TypedValue.applyDimension(1, i7, context.getResources().getDisplayMetrics());
    }

    public static ViewGroup d(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static p e(View view) {
        return f(d(view));
    }

    public static p f(View view) {
        if (view == null) {
            return null;
        }
        return new o(view);
    }

    public static float g(View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ViewCompat.getElevation((View) parent);
        }
        return elevation;
    }

    public static boolean h(View view) {
        return ViewCompat.getLayoutDirection(view) == 1;
    }

    public static PorterDuff.Mode i(int i7, PorterDuff.Mode mode) {
        if (i7 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i7 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i7 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i7) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void j(View view) {
        if (ViewCompat.isAttachedToWindow(view)) {
            ViewCompat.requestApplyInsets(view);
        } else {
            view.addOnAttachStateChangeListener(new d());
        }
    }

    public static void k(View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2304d;

        public f(int i7, int i8, int i9, int i10) {
            this.f2301a = i7;
            this.f2302b = i8;
            this.f2303c = i9;
            this.f2304d = i10;
        }

        public void a(View view) {
            ViewCompat.setPaddingRelative(view, this.f2301a, this.f2302b, this.f2303c, this.f2304d);
        }

        public f(f fVar) {
            this.f2301a = fVar.f2301a;
            this.f2302b = fVar.f2302b;
            this.f2303c = fVar.f2303c;
            this.f2304d = fVar.f2304d;
        }
    }
}
