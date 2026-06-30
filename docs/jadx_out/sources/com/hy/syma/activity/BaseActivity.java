package com.hy.syma.activity;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.hy.syma.HyApplication;
import com.hy.syma.helper.SettingHelper;
import com.lgProLib.lgPro;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity extends AppCompatActivity {
    protected c4.a decodeDataUtil;
    protected u4.b mDialogFactory;
    protected lgPro mPro = null;
    protected com.hy.syma.helper.i soundPoolHelper;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(v4.a.c(context));
    }

    public void clearDialogListener() {
        this.mDialogFactory.f12316a.f(null);
    }

    public a.InterfaceC0156a getDialogListener() {
        return this.mDialogFactory.f12316a.a();
    }

    protected void hideBottomUIMenu() {
        getWindow().getDecorView().setSystemUiVisibility(7686);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDialogFactory = new u4.b(getSupportFragmentManager(), bundle);
        this.soundPoolHelper = com.hy.syma.helper.i.e(this);
        SettingHelper.O(this);
        t4.f.p(this);
        this.mDialogFactory.a(this);
        this.decodeDataUtil = c4.a.g();
        HyApplication.h().c(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        HyApplication.h().l(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        hideBottomUIMenu();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mDialogFactory.f12316a.e(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        super.onWindowFocusChanged(z7);
    }
}
