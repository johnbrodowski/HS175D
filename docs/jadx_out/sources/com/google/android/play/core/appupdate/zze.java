package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.ResultReceiver;
import i2.h;

/* JADX INFO: loaded from: classes.dex */
final class zze extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f2934a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i7, Bundle bundle) {
        if (i7 == 1) {
            this.f2934a.e(-1);
        } else if (i7 != 2) {
            this.f2934a.e(1);
        } else {
            this.f2934a.e(0);
        }
    }
}
