package zendesk.commonui;

import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f13538a = new HashMap();

    public static a b(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("CacheFragment");
        if (fragmentFindFragmentByTag instanceof a) {
            return (a) fragmentFindFragmentByTag;
        }
        a aVar = new a();
        aVar.setRetainInstance(true);
        supportFragmentManager.beginTransaction().add(aVar, "CacheFragment").commit();
        return aVar;
    }

    public Object c(String str) {
        try {
            return this.f13538a.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public void d(String str, Object obj) {
        this.f13538a.put(str, obj);
    }
}
