package y2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i0 f13145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f13146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f13147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Set f13148d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f13149e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f13150f = false;

    protected h0(i0 i0Var, IntentFilter intentFilter, Context context) {
        this.f13145a = i0Var;
        this.f13146b = intentFilter;
        this.f13147c = f.a(context);
    }

    private final void a() {
        f0 f0Var;
        if ((this.f13150f || !this.f13148d.isEmpty()) && this.f13149e == null) {
            f0 f0Var2 = new f0(this, null);
            this.f13149e = f0Var2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f13147c.registerReceiver(f0Var2, this.f13146b, 2);
            } else {
                this.f13147c.registerReceiver(f0Var2, this.f13146b);
            }
        }
        if (this.f13150f || !this.f13148d.isEmpty() || (f0Var = this.f13149e) == null) {
            return;
        }
        this.f13147c.unregisterReceiver(f0Var);
        this.f13149e = null;
    }

    protected abstract void b(Context context, Intent intent);

    public final synchronized void c(boolean z7) {
        this.f13150f = z7;
        a();
    }

    public final synchronized void d(Object obj) {
        Iterator it = new HashSet(this.f13148d).iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    public final synchronized boolean e() {
        return this.f13149e != null;
    }
}
