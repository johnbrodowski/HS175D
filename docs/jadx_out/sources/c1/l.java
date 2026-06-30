package c1;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class l implements Handler.Callback {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f409i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile i0.j f410a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f414e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f411b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f412c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayMap f415f = new ArrayMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayMap f416g = new ArrayMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Bundle f417h = new Bundle();

    static class a implements b {
        a() {
        }

        @Override // c1.l.b
        public i0.j a(i0.c cVar, h hVar, m mVar) {
            return new i0.j(cVar, hVar, mVar);
        }
    }

    public interface b {
        i0.j a(i0.c cVar, h hVar, m mVar);
    }

    public l(b bVar) {
        this.f414e = bVar == null ? f409i : bVar;
        this.f413d = new Handler(Looper.getMainLooper(), this);
    }

    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private i0.j b(Context context, FragmentManager fragmentManager, Fragment fragment) {
        k kVarG = g(fragmentManager, fragment);
        i0.j jVarD = kVarG.d();
        if (jVarD != null) {
            return jVarD;
        }
        i0.j jVarA = this.f414e.a(i0.c.b(context), kVarG.b(), kVarG.e());
        kVarG.i(jVarA);
        return jVarA;
    }

    private i0.j f(Context context) {
        if (this.f410a == null) {
            synchronized (this) {
                try {
                    if (this.f410a == null) {
                        this.f410a = this.f414e.a(i0.c.b(context), new c1.b(), new g());
                    }
                } finally {
                }
            }
        }
        return this.f410a;
    }

    private i0.j i(Context context, androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        o oVarH = h(fragmentManager, fragment);
        i0.j jVarE = oVarH.e();
        if (jVarE != null) {
            return jVarE;
        }
        i0.j jVarA = this.f414e.a(i0.c.b(context), oVarH.c(), oVarH.f());
        oVarH.j(jVarA);
        return jVarA;
    }

    public i0.j c(Activity activity) {
        if (j1.i.i()) {
            return d(activity.getApplicationContext());
        }
        a(activity);
        return b(activity, activity.getFragmentManager(), null);
    }

    public i0.j d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (j1.i.j() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return e((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return c((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                return d(((ContextWrapper) context).getBaseContext());
            }
        }
        return f(context);
    }

    public i0.j e(FragmentActivity fragmentActivity) {
        if (j1.i.i()) {
            return d(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        return i(fragmentActivity, fragmentActivity.getSupportFragmentManager(), null);
    }

    k g(FragmentManager fragmentManager, Fragment fragment) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = (k) this.f411b.get(fragmentManager);
        if (kVar2 != null) {
            return kVar2;
        }
        k kVar3 = new k();
        kVar3.h(fragment);
        this.f411b.put(fragmentManager, kVar3);
        fragmentManager.beginTransaction().add(kVar3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f413d.obtainMessage(1, fragmentManager).sendToTarget();
        return kVar3;
    }

    o h(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        o oVar = (o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = (o) this.f412c.get(fragmentManager);
        if (oVar2 != null) {
            return oVar2;
        }
        o oVar3 = new o();
        oVar3.i(fragment);
        this.f412c.put(fragmentManager, oVar3);
        fragmentManager.beginTransaction().add(oVar3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f413d.obtainMessage(2, fragmentManager).sendToTarget();
        return oVar3;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Object objRemove;
        Object obj2;
        Object obj3;
        int i7 = message.what;
        boolean z7 = true;
        if (i7 == 1) {
            obj = (FragmentManager) message.obj;
            objRemove = this.f411b.remove(obj);
        } else {
            if (i7 != 2) {
                obj3 = null;
                z7 = false;
                obj2 = null;
                if (z7 && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z7;
            }
            obj = (androidx.fragment.app.FragmentManager) message.obj;
            objRemove = this.f412c.remove(obj);
        }
        Object obj4 = objRemove;
        obj2 = obj;
        obj3 = obj4;
        if (z7) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z7;
    }
}
