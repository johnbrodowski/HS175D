package c1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import c1.c;

/* JADX INFO: loaded from: classes.dex */
class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c.a f397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f400e = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z7 = eVar.f398c;
            eVar.f398c = eVar.j(context);
            e eVar2 = e.this;
            boolean z8 = eVar2.f398c;
            if (z7 != z8) {
                eVar2.f397b.a(z8);
            }
        }
    }

    public e(Context context, c.a aVar) {
        this.f396a = context.getApplicationContext();
        this.f397b = aVar;
    }

    private void k() {
        if (this.f399d) {
            return;
        }
        this.f398c = j(this.f396a);
        this.f396a.registerReceiver(this.f400e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f399d = true;
    }

    private void l() {
        if (this.f399d) {
            this.f396a.unregisterReceiver(this.f400e);
            this.f399d = false;
        }
    }

    boolean j(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // c1.i
    public void onStart() {
        k();
    }

    @Override // c1.i
    public void onStop() {
        l();
    }

    @Override // c1.i
    public void a() {
    }
}
