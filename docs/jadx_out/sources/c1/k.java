package c1;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class k extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1.a f402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i0.j f405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Fragment f407f;

    private class a implements m {
        a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        this(new c1.a());
    }

    private void a(k kVar) {
        this.f404c.add(kVar);
    }

    private Fragment c() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f407f;
    }

    private void f(Activity activity) {
        j();
        k kVarG = i0.c.b(activity).j().g(activity.getFragmentManager(), null);
        this.f406e = kVarG;
        if (kVarG != this) {
            kVarG.a(this);
        }
    }

    private void g(k kVar) {
        this.f404c.remove(kVar);
    }

    private void j() {
        k kVar = this.f406e;
        if (kVar != null) {
            kVar.g(this);
            this.f406e = null;
        }
    }

    c1.a b() {
        return this.f402a;
    }

    public i0.j d() {
        return this.f405d;
    }

    public m e() {
        return this.f403b;
    }

    void h(Fragment fragment) {
        this.f407f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        f(fragment.getActivity());
    }

    public void i(i0.j jVar) {
        this.f405d = jVar;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            f(activity);
        } catch (IllegalStateException e8) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e8);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f402a.c();
        j();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        j();
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        i0.j jVar = this.f405d;
        if (jVar != null) {
            jVar.p();
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f402a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f402a.e();
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        i0.j jVar = this.f405d;
        if (jVar != null) {
            jVar.q(i7);
        }
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + c() + "}";
    }

    k(c1.a aVar) {
        this.f403b = new a();
        this.f404c = new HashSet();
        this.f402a = aVar;
    }
}
