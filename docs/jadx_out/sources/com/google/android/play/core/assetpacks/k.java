package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes.dex */
final class k extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i2.h f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ r3 f3105b;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i7, Bundle bundle) {
        if (i7 == 1) {
            this.f3104a.e(-1);
            this.f3105b.f3215f.a(null);
        } else if (i7 != 2) {
            this.f3104a.d(new a(-100));
        } else {
            this.f3104a.e(0);
        }
    }
}
