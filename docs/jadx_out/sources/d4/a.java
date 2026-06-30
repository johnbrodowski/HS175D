package d4;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.hy.syma.activity.BaseActivity;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected BaseActivity f7287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected u4.b f7288b;

    public void b() {
        this.f7288b.f12316a.f(null);
    }

    public a.InterfaceC0156a c() {
        return this.f7288b.f12316a.a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        u4.b bVar = new u4.b(getChildFragmentManager(), bundle);
        this.f7288b = bVar;
        bVar.a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof BaseActivity) {
            this.f7287a = (BaseActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f7288b.f12316a.e(bundle);
    }
}
