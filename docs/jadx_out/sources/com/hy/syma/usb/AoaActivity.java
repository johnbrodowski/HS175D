package com.hy.syma.usb;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.hy.syma.HyApplication;
import com.hy.syma.activity.LauncherActivity;
import com.hy.syma.helper.SettingHelper;

/* JADX INFO: loaded from: classes.dex */
public class AoaActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6201a = "AoaActivity";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean zJ = HyApplication.h().j();
        Log.i("AoaActivity", "onCreate " + zJ);
        if (!zJ) {
            SettingHelper.O(this).d1("HS790");
            HyApplication.h().p(true);
            startActivity(new Intent(this, (Class<?>) LauncherActivity.class));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.i("AoaActivity", "onPause");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.i("AoaActivity", "onResume");
    }
}
