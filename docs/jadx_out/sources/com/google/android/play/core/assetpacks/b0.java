package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class b0 extends y2.h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b2 f2949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j1 f2950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u0 f2951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m1 f2952j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w2 f2953k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f2954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y2.o f2955m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y2.o f2956n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y2.o f2957o;

    b0(Context context, b2 b2Var, j1 j1Var, y2.o oVar, m1 m1Var, u0 u0Var, y2.o oVar2, y2.o oVar3, w2 w2Var) {
        super(new y2.i0("AssetPackServiceListenerRegistry"), new IntentFilter("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE"), context);
        this.f2954l = new Handler(Looper.getMainLooper());
        this.f2949g = b2Var;
        this.f2950h = j1Var;
        this.f2955m = oVar;
        this.f2952j = m1Var;
        this.f2951i = u0Var;
        this.f2956n = oVar2;
        this.f2957o = oVar3;
        this.f2953k = w2Var;
    }

    @Override // y2.h0
    protected final void b(Context context, Intent intent) {
        final Bundle bundleExtra = intent.getBundleExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE");
        if (bundleExtra == null) {
            this.f13145a.b("Empty bundle received from broadcast.", new Object[0]);
            return;
        }
        ArrayList<String> stringArrayList = bundleExtra.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.size() != 1) {
            this.f13145a.b("Corrupt bundle received from broadcast.", new Object[0]);
            return;
        }
        final AssetPackState assetPackStateC = AssetPackState.c(bundleExtra, stringArrayList.get(0), this.f2952j, this.f2953k, new e0() { // from class: com.google.android.play.core.assetpacks.d0
            @Override // com.google.android.play.core.assetpacks.e0
            public final int a(int i7, String str) {
                return i7;
            }
        });
        this.f13145a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", assetPackStateC);
        PendingIntent pendingIntent = (PendingIntent) bundleExtra.getParcelable("confirmation_intent");
        if (pendingIntent != null) {
            this.f2951i.a(pendingIntent);
        }
        ((Executor) this.f2957o.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f3294a.g(bundleExtra, assetPackStateC);
            }
        });
        ((Executor) this.f2956n.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f2937a.f(bundleExtra);
            }
        });
    }

    final /* synthetic */ void f(Bundle bundle) {
        if (this.f2949g.n(bundle)) {
            this.f2950h.a();
        }
    }

    final /* synthetic */ void g(Bundle bundle, AssetPackState assetPackState) {
        if (this.f2949g.m(bundle)) {
            h(assetPackState);
            ((e4) this.f2955m.a()).f();
        }
    }

    final void h(final AssetPackState assetPackState) {
        this.f2954l.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f3280a.d(assetPackState);
            }
        });
    }
}
