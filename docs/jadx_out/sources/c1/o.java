package c1;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class o extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1.a f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i0.j f425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Fragment f426f;

    private class a implements m {
        a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        this(new c1.a());
    }

    private void b(o oVar) {
        this.f423c.add(oVar);
    }

    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f426f;
    }

    private void g(FragmentActivity fragmentActivity) {
        k();
        o oVarH = i0.c.b(fragmentActivity).j().h(fragmentActivity.getSupportFragmentManager(), null);
        this.f424d = oVarH;
        if (oVarH != this) {
            oVarH.b(this);
        }
    }

    private void h(o oVar) {
        this.f423c.remove(oVar);
    }

    private void k() {
        o oVar = this.f424d;
        if (oVar != null) {
            oVar.h(this);
            this.f424d = null;
        }
    }

    c1.a c() {
        return this.f421a;
    }

    public i0.j e() {
        return this.f425e;
    }

    public m f() {
        return this.f422b;
    }

    void i(Fragment fragment) {
        this.f426f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        g(fragment.getActivity());
    }

    public void j(i0.j jVar) {
        this.f425e = jVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            g(getActivity());
        } catch (IllegalStateException e8) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root", e8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f421a.c();
        k();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f426f = null;
        k();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        i0.j jVar = this.f425e;
        if (jVar != null) {
            jVar.p();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f421a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f421a.e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    public o(c1.a aVar) {
        this.f422b = new a();
        this.f423c = new HashSet();
        this.f421a = aVar;
    }
}
