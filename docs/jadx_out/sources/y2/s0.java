package y2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
final class s0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t0 f13171a;

    /* synthetic */ s0(t0 t0Var, r0 r0Var) {
        this.f13171a = t0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f13171a.f13174b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f13171a.c().post(new p0(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f13171a.f13174b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f13171a.c().post(new q0(this));
    }
}
