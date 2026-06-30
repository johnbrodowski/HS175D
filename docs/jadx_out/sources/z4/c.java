package z4;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.PermissionChecker;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import z4.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f13274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.InterfaceC0170a f13275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f13276c;

    private void b(String... strArr) {
        requestPermissions(strArr, 1000);
    }

    private Map c(Map map) {
        if (map != null) {
            try {
                if (map.size() != 0) {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        b bVar = (b) entry.getValue();
                        if (TextUtils.isEmpty(str) || bVar == null) {
                            it.remove();
                        }
                    }
                }
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
        return map;
    }

    private boolean g(String str) {
        return !ActivityCompat.shouldShowRequestPermissionRationale(this.f13274a, str);
    }

    public static c h() {
        return new c();
    }

    public void d(String... strArr) {
        PackageManager packageManager = this.f13274a.getPackageManager();
        if (packageManager != null) {
            try {
                String[] strArr2 = packageManager.getPackageInfo(this.f13274a.getPackageName(), 4096).requestedPermissions;
                if (strArr2 != null) {
                    if (!Arrays.asList(strArr2).containsAll(Arrays.asList(strArr))) {
                        throw new IllegalArgumentException("please register the permissions in manifest...");
                    }
                } else if (strArr.length != 0) {
                    throw new IllegalArgumentException("please register the permissions in manifest...");
                }
            } catch (PackageManager.NameNotFoundException e8) {
                Log.e("DynamicPermissionFragment", "haveRegisteredPermissionInManifest", e8);
            }
        }
    }

    public void e(String... strArr) {
        Map mapC;
        try {
            this.f13276c = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (f(str)) {
                    b bVar = new b();
                    bVar.b(str);
                    bVar.c(2);
                    this.f13276c.put(str, bVar);
                } else {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() != 0) {
                b((String[]) arrayList.toArray(new String[0]));
            } else {
                if (this.f13275b == null || (mapC = c(this.f13276c)) == null || mapC.size() == 0) {
                    return;
                }
                this.f13275b.a(mapC);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public boolean f(String str) {
        return PermissionChecker.checkSelfPermission(this.f13274a, str) == 0;
    }

    public void i(a.InterfaceC0170a interfaceC0170a) {
        this.f13275b = interfaceC0170a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f13274a = (Activity) context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        Map mapC;
        super.onRequestPermissionsResult(i7, strArr, iArr);
        try {
            Activity activity = this.f13274a;
            if (activity == null || activity.isFinishing() || 1000 != i7 || strArr.length != iArr.length) {
                return;
            }
            for (int i8 = 0; i8 < strArr.length; i8++) {
                String str = strArr[i8];
                int i9 = iArr[i8];
                b bVar = new b();
                bVar.b(str);
                if (i9 == 0) {
                    bVar.c(2);
                } else if (g(str)) {
                    bVar.c(3);
                } else {
                    bVar.c(1);
                }
                Map map = this.f13276c;
                if (map != null) {
                    map.put(str, bVar);
                }
            }
            if (this.f13275b == null || (mapC = c(this.f13276c)) == null || mapC.size() == 0) {
                return;
            }
            this.f13275b.a(mapC);
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }
}
