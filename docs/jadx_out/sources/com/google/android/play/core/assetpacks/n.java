package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class n extends y2.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i2.h f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ v f3163b;

    n(v vVar, i2.h hVar) {
        this.f3163b = vVar;
        this.f3162a = hVar;
    }

    @Override // y2.a0
    public void C(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3266e.u(this.f3162a);
        v.f3260g.d("onKeepAlive(%b)", Boolean.valueOf(bundle.getBoolean("keep_alive")));
    }

    @Override // y2.a0
    public void D(int i7, Bundle bundle) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onStartDownload(%d)", Integer.valueOf(i7));
    }

    @Override // y2.a0
    public void F(Bundle bundle) {
        this.f3163b.f3265d.u(this.f3162a);
        int i7 = bundle.getInt("error_code");
        v.f3260g.b("onError(%d)", Integer.valueOf(i7));
        this.f3162a.d(new a(i7));
    }

    @Override // y2.a0
    public void H(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onRequestDownloadInfo()", new Object[0]);
    }

    @Override // y2.a0
    public void L(List list) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onGetSessionStates", new Object[0]);
    }

    @Override // y2.a0
    public final void M(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onNotifyChunkTransferred(%s, %s, %d, session=%d)", bundle.getString("module_name"), bundle.getString("slice_id"), Integer.valueOf(bundle.getInt("chunk_number")), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // y2.a0
    public void T(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onGetChunkFileDescriptor", new Object[0]);
    }

    @Override // y2.a0
    public final void V(Bundle bundle) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onCancelDownloads()", new Object[0]);
    }

    @Override // y2.a0
    public final void i(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onNotifySessionFailed(%d)", Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // y2.a0
    public final void i0(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onNotifyModuleCompleted(%s, sessionId=%d)", bundle.getString("module_name"), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // y2.a0
    public final void j(int i7, Bundle bundle) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onGetSession(%d)", Integer.valueOf(i7));
    }

    @Override // y2.a0
    public final void l(int i7, Bundle bundle) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onCancelDownload(%d)", Integer.valueOf(i7));
    }

    @Override // y2.a0
    public final void v(Bundle bundle, Bundle bundle2) {
        this.f3163b.f3265d.u(this.f3162a);
        v.f3260g.d("onRemoveModule()", new Object[0]);
    }
}
