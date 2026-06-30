package com.google.android.play.core.assetpacks;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class g1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2.i0 f3034a = new y2.i0("ExtractionForegroundServiceConnection");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3035b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExtractionForegroundService f3037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Notification f3038e;

    g1(Context context) {
        this.f3036c = context;
    }

    private final void d() {
        ArrayList arrayList;
        synchronized (this.f3035b) {
            arrayList = new ArrayList(this.f3035b);
            this.f3035b.clear();
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            try {
                ((y2.d0) arrayList.get(i7)).T(new Bundle(), new Bundle());
            } catch (RemoteException unused) {
                this.f3034a.b("Could not resolve Play Store service state update callback.", new Object[0]);
            }
        }
    }

    final void a(Notification notification) {
        this.f3038e = notification;
    }

    final void b() {
        this.f3034a.a("Stopping foreground installation service.", new Object[0]);
        this.f3036c.unbindService(this);
        ExtractionForegroundService extractionForegroundService = this.f3037d;
        if (extractionForegroundService != null) {
            extractionForegroundService.a();
        }
        d();
    }

    final void c(y2.d0 d0Var) {
        synchronized (this.f3035b) {
            this.f3035b.add(d0Var);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f3034a.a("Starting foreground installation service.", new Object[0]);
        ExtractionForegroundService extractionForegroundService = ((f1) iBinder).f3022a;
        this.f3037d = extractionForegroundService;
        extractionForegroundService.startForeground(-1883842196, this.f3038e);
        d();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
