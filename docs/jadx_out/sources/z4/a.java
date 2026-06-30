package z4;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f13270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FragmentManager f13271b;

    /* JADX INFO: renamed from: z4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0170a {
        void a(Map map);
    }

    public a(FragmentActivity fragmentActivity) {
        try {
            b(fragmentActivity.getSupportFragmentManager());
        } catch (Exception e8) {
            c(fragmentActivity, e8);
        }
    }

    private void b(FragmentManager fragmentManager) {
        this.f13271b = fragmentManager;
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("DynamicPermissionFragment");
        if (fragmentFindFragmentByTag != null) {
            this.f13270a = (c) fragmentFindFragmentByTag;
        } else {
            this.f13270a = c.h();
            fragmentManager.beginTransaction().add(this.f13270a, "DynamicPermissionFragment").commitNow();
        }
    }

    private void c(FragmentActivity fragmentActivity, Exception exc) {
        List<Fragment> fragments;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (supportFragmentManager == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        for (int i7 = 0; i7 < fragments.size(); i7++) {
            Fragment fragment = fragments.get(i7);
            if (!"DynamicPermissionEmitter".equals(fragment.getTag())) {
                try {
                    b(fragment.getChildFragmentManager());
                    return;
                } catch (Exception unused) {
                    Log.e("DynamicPermissionEmitter", "DynamicPermissionEmitter activity", exc);
                    return;
                }
            }
        }
    }

    public void a(InterfaceC0170a interfaceC0170a, String... strArr) {
        FragmentManager fragmentManager;
        if (strArr == null || strArr.length == 0) {
            throw new NullPointerException("permissions no nulls allowed...");
        }
        try {
            if (this.f13270a == null && (fragmentManager = this.f13271b) != null) {
                b(fragmentManager);
            }
            c cVar = this.f13270a;
            if (cVar != null) {
                cVar.d(strArr);
                this.f13270a.i(interfaceC0170a);
                this.f13270a.e(strArr);
            }
        } catch (Exception e8) {
            Log.e("DynamicPermissionEmitter", "emitterPermission", e8);
        }
    }
}
