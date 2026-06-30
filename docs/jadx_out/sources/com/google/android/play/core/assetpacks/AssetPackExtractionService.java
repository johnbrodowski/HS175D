package com.google.android.play.core.assetpacks;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class AssetPackExtractionService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    z f2935a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f2935a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        w1.a(getApplicationContext()).a(this);
    }
}
