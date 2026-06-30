package g1;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends g1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f8225d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Integer f8226e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f8227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8228c;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f8229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f8230b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0072a f8231c;

        /* JADX INFO: renamed from: g1.i$a$a, reason: collision with other inner class name */
        private static class ViewTreeObserverOnPreDrawListenerC0072a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f8232a;

            ViewTreeObserverOnPreDrawListenerC0072a(a aVar) {
                this.f8232a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called listener=" + this);
                }
                a aVar = (a) this.f8232a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f8229a = view;
        }

        private int d(int i7, int i8, int i9) {
            int i10 = i7 - i9;
            if (g(i10)) {
                return i10;
            }
            if (i8 == 0) {
                return 0;
            }
            if (i8 == -2) {
                return Integer.MIN_VALUE;
            }
            if (i8 > 0) {
                return i8 - i9;
            }
            return 0;
        }

        private int e() {
            int paddingTop = this.f8229a.getPaddingTop() + this.f8229a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f8229a.getLayoutParams();
            return d(this.f8229a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int f() {
            int paddingLeft = this.f8229a.getPaddingLeft() + this.f8229a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f8229a.getLayoutParams();
            return d(this.f8229a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean g(int i7) {
            return i7 > 0 || i7 == Integer.MIN_VALUE;
        }

        private boolean h(int i7, int i8) {
            return i() && g(i7) && g(i8);
        }

        private boolean i() {
            if (this.f8229a.getLayoutParams() == null || this.f8229a.getLayoutParams().width <= 0 || this.f8229a.getLayoutParams().height <= 0) {
                return this.f8229a.isLaidOut();
            }
            return true;
        }

        private void j(int i7, int i8) {
            Iterator it = this.f8230b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).d(i7, i8);
            }
        }

        void a() {
            if (this.f8230b.isEmpty()) {
                return;
            }
            int iF = f();
            int iE = e();
            if (h(iF, iE)) {
                j(iF, iE);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f8229a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f8231c);
            }
            this.f8231c = null;
            this.f8230b.clear();
        }

        void c(g gVar) {
            int iF = f();
            int iE = e();
            if (h(iF, iE)) {
                gVar.d(iF, iE);
                return;
            }
            if (!this.f8230b.contains(gVar)) {
                this.f8230b.add(gVar);
            }
            if (this.f8231c == null) {
                ViewTreeObserver viewTreeObserver = this.f8229a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0072a viewTreeObserverOnPreDrawListenerC0072a = new ViewTreeObserverOnPreDrawListenerC0072a(this);
                this.f8231c = viewTreeObserverOnPreDrawListenerC0072a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0072a);
            }
        }

        void k(g gVar) {
            this.f8230b.remove(gVar);
        }
    }

    public i(View view) {
        this.f8227b = (View) j1.h.d(view);
        this.f8228c = new a(view);
    }

    private Object j() {
        Integer num = f8226e;
        return num == null ? this.f8227b.getTag() : this.f8227b.getTag(num.intValue());
    }

    private void k(Object obj) {
        Integer num = f8226e;
        if (num != null) {
            this.f8227b.setTag(num.intValue(), obj);
        } else {
            f8225d = true;
            this.f8227b.setTag(obj);
        }
    }

    @Override // g1.h
    public void b(g gVar) {
        this.f8228c.k(gVar);
    }

    @Override // g1.a, g1.h
    public void e(f1.a aVar) {
        k(aVar);
    }

    @Override // g1.a, g1.h
    public f1.a g() {
        Object objJ = j();
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof f1.a) {
            return (f1.a) objJ;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // g1.a, g1.h
    public void h(Drawable drawable) {
        super.h(drawable);
        this.f8228c.b();
    }

    @Override // g1.h
    public void i(g gVar) {
        this.f8228c.c(gVar);
    }

    public String toString() {
        return "Target for: " + this.f8227b;
    }
}
