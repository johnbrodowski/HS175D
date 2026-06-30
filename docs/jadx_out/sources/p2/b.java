package p2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f10035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10036b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10037c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f10035a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f10035a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).dispatchDependentViewsChanged(this.f10035a);
        }
    }

    public int b() {
        return this.f10037c;
    }

    public boolean c() {
        return this.f10036b;
    }

    public void d(Bundle bundle) {
        this.f10036b = bundle.getBoolean("expanded", false);
        this.f10037c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f10036b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f10036b);
        bundle.putInt("expandedComponentIdHint", this.f10037c);
        return bundle;
    }

    public void f(int i7) {
        this.f10037c = i7;
    }
}
