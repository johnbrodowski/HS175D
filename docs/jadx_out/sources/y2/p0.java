package y2;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class p0 extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f13167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ s0 f13168c;

    p0(s0 s0Var, IBinder iBinder) {
        this.f13167b = iBinder;
        this.f13168c = s0Var;
    }

    @Override // y2.j0
    public final void a() {
        this.f13168c.f13171a.f13185m = x.u0(this.f13167b);
        t0.q(this.f13168c.f13171a);
        this.f13168c.f13171a.f13179g = false;
        Iterator it = this.f13168c.f13171a.f13176d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f13168c.f13171a.f13176d.clear();
    }
}
