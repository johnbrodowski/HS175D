package com.google.android.play.core.assetpacks;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class ExtractionForegroundService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f2936a = new f1(this);

    public final synchronized void a() {
        stopForeground(true);
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f2936a;
    }
}
