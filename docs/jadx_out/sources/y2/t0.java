package y2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f13172o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f13174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f13175c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f13180h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f13184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f13185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.assetpacks.e f13186n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f13176d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f13177e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f13178f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f13182j = new IBinder.DeathRecipient() { // from class: y2.k0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t0.j(this.f13153a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f13183k = new AtomicInteger(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f13181i = new WeakReference(null);

    public t0(Context context, i0 i0Var, String str, Intent intent, com.google.android.play.core.assetpacks.e eVar, o0 o0Var) {
        this.f13173a = context;
        this.f13174b = i0Var;
        this.f13175c = str;
        this.f13180h = intent;
        this.f13186n = eVar;
    }

    public static /* synthetic */ void j(t0 t0Var) {
        t0Var.f13174b.d("reportBinderDeath", new Object[0]);
        h.c.a(t0Var.f13181i.get());
        t0Var.f13174b.d("%s : Binder has died.", t0Var.f13175c);
        Iterator it = t0Var.f13176d.iterator();
        while (it.hasNext()) {
            ((j0) it.next()).c(t0Var.v());
        }
        t0Var.f13176d.clear();
        synchronized (t0Var.f13178f) {
            t0Var.w();
        }
    }

    static /* bridge */ /* synthetic */ void n(final t0 t0Var, final i2.h hVar) {
        t0Var.f13177e.add(hVar);
        hVar.a().b(new i2.c() { // from class: y2.l0
            @Override // i2.c
            public final void a(i2.g gVar) {
                this.f13154a.t(hVar, gVar);
            }
        });
    }

    static /* bridge */ /* synthetic */ void p(t0 t0Var, j0 j0Var) {
        if (t0Var.f13185m != null || t0Var.f13179g) {
            if (!t0Var.f13179g) {
                j0Var.run();
                return;
            } else {
                t0Var.f13174b.d("Waiting to bind to the service.", new Object[0]);
                t0Var.f13176d.add(j0Var);
                return;
            }
        }
        t0Var.f13174b.d("Initiate binding to the service.", new Object[0]);
        t0Var.f13176d.add(j0Var);
        s0 s0Var = new s0(t0Var, null);
        t0Var.f13184l = s0Var;
        t0Var.f13179g = true;
        if (t0Var.f13173a.bindService(t0Var.f13180h, s0Var, 1)) {
            return;
        }
        t0Var.f13174b.d("Failed to bind to the service.", new Object[0]);
        t0Var.f13179g = false;
        Iterator it = t0Var.f13176d.iterator();
        while (it.hasNext()) {
            ((j0) it.next()).c(new b());
        }
        t0Var.f13176d.clear();
    }

    static /* bridge */ /* synthetic */ void q(t0 t0Var) {
        t0Var.f13174b.d("linkToDeath", new Object[0]);
        try {
            t0Var.f13185m.asBinder().linkToDeath(t0Var.f13182j, 0);
        } catch (RemoteException e8) {
            t0Var.f13174b.c(e8, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void r(t0 t0Var) {
        t0Var.f13174b.d("unlinkToDeath", new Object[0]);
        t0Var.f13185m.asBinder().unlinkToDeath(t0Var.f13182j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f13175c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.f13177e.iterator();
        while (it.hasNext()) {
            ((i2.h) it.next()).d(v());
        }
        this.f13177e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f13172o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f13175c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f13175c, 10);
                    handlerThread.start();
                    map.put(this.f13175c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f13175c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f13185m;
    }

    public final void s(j0 j0Var, i2.h hVar) {
        c().post(new m0(this, j0Var.b(), hVar, j0Var));
    }

    final /* synthetic */ void t(i2.h hVar, i2.g gVar) {
        synchronized (this.f13178f) {
            this.f13177e.remove(hVar);
        }
    }

    public final void u(i2.h hVar) {
        synchronized (this.f13178f) {
            this.f13177e.remove(hVar);
        }
        c().post(new n0(this));
    }
}
