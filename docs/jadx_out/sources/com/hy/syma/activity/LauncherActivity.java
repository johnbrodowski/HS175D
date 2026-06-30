package com.hy.syma.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import d4.b1;
import java.util.Map;
import org.libsdl.app.SDLActivity;
import z4.a;

/* JADX INFO: loaded from: classes.dex */
public class LauncherActivity extends BaseActivity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar f3647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f3648d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f3652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f3653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SettingHelper f3654j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3645a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3646b = "LauncherActivity";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f3649e = "hy_pe_e.caffemodel";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f3650f = "hy_pa_e.caffemodel";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f3651g = "hy_pg_e.caffemodel";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f3655k = new d();

    class a implements b1.a {

        /* JADX INFO: renamed from: com.hy.syma.activity.LauncherActivity$a$a, reason: collision with other inner class name */
        class C0033a implements b1.a {
            C0033a() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                com.hy.syma.helper.i iVar = LauncherActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
            }
        }

        class b implements b1.a {
            b() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                com.hy.syma.helper.i iVar = LauncherActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
            }
        }

        a() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            switch (i7) {
                case R.id.cancel_tv /* 2131296460 */:
                    b1Var.dismiss();
                    LauncherActivity.this.f3654j.Q0(false);
                    LauncherActivity.this.f3654j.R0(false);
                    if (!LauncherActivity.this.f3654j.w0()) {
                        LauncherActivity.this.c0();
                    } else {
                        LauncherActivity.this.a0();
                    }
                    break;
                case R.id.privacy_agreement_tv /* 2131297305 */:
                    d4.b1.e(LauncherActivity.this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new C0033a()).h(Html.fromHtml(LauncherActivity.this.getString(R.string.policy_privacy_text), 63), R.id.content_tv).h(LauncherActivity.this.getString(R.string.policy_privacy_title), R.id.title_tv).i();
                    break;
                case R.id.privacy_select /* 2131297311 */:
                    view.setSelected(!view.isSelected());
                    LauncherActivity.this.f3654j.R0(view.isSelected());
                    break;
                case R.id.submit_tv /* 2131297625 */:
                    LauncherActivity.this.f3654j.Q0(true);
                    LauncherActivity.this.f3654j.R0(true);
                    b1Var.dismiss();
                    LauncherActivity.this.a0();
                    break;
                case R.id.user_select /* 2131297819 */:
                    view.setSelected(!view.isSelected());
                    LauncherActivity.this.f3654j.Q0(view.isSelected());
                    break;
                case R.id.user_terms_tv /* 2131297821 */:
                    d4.b1.e(LauncherActivity.this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new b()).h(Html.fromHtml(LauncherActivity.this.getString(R.string.user_notice_text), 63), R.id.content_tv).h(LauncherActivity.this.getString(R.string.user_notice_title), R.id.title_tv).i();
                    break;
            }
            com.hy.syma.helper.i iVar = LauncherActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
        }
    }

    class b implements b1.a {
        b() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.cancel_tv) {
                LauncherActivity.this.c0();
            } else if (i7 == R.id.submit_tv) {
                LauncherActivity.this.b0();
            }
            b1Var.dismiss();
        }
    }

    class c implements a.InterfaceC0170a {
        c() {
        }

        @Override // z4.a.InterfaceC0170a
        public void a(Map map) {
            for (int i7 = 0; i7 < t3.d.a().length; i7++) {
                z4.b bVar = (z4.b) map.get(t3.d.a()[i7]);
                if (bVar != null) {
                    Log.i("LauncherActivity", "permissionEntity.isGranted():" + bVar.a());
                    if (!bVar.a()) {
                        LauncherActivity.this.f3654j.Q1(true);
                        if (t3.d.f10877a) {
                            t3.d.f10877a = false;
                        }
                    } else if (t3.d.f10877a) {
                        t3.d.f10877a = false;
                    }
                } else if (t3.d.f10877a) {
                    t3.d.f10877a = false;
                }
            }
            LauncherActivity.this.c0();
        }
    }

    class d extends Handler {
        d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 0) {
                Log.i("LauncherActivity", "getDroneVersion: " + LauncherActivity.this.f3654j.y());
                if ("HS790".equals(LauncherActivity.this.f3654j.y())) {
                    LauncherActivity.this.startActivity(new Intent(LauncherActivity.this, (Class<?>) StartUp70Activity.class));
                } else {
                    LauncherActivity.this.startActivity(new Intent(LauncherActivity.this, (Class<?>) StartUpActivity.class));
                }
                LauncherActivity.this.finish();
                return;
            }
            if (i7 != 1) {
                if (i7 == 2) {
                    LauncherActivity.this.f3647c.setVisibility(4);
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    t4.d0.e(LauncherActivity.this, R.string.not_permission);
                    return;
                }
            }
            LauncherActivity launcherActivity = LauncherActivity.this;
            long jCurrentTimeMillis = System.currentTimeMillis();
            LauncherActivity launcherActivity2 = LauncherActivity.this;
            launcherActivity.f3653i = jCurrentTimeMillis - launcherActivity2.f3652h;
            if (launcherActivity2.f3653i < 1250) {
                launcherActivity2.f3655k.sendEmptyMessageDelayed(0, 1250 - LauncherActivity.this.f3653i);
            } else {
                launcherActivity2.f3655k.sendEmptyMessage(0);
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t4.c0.l();
            t4.f fVarP = t4.f.p(LauncherActivity.this);
            fVarP.c();
            fVarP.e("help");
            fVarP.e("MVModel");
            fVarP.e("ARModel");
            fVarP.e("sound");
            Log.d("LauncherActivity", "reloadFile silentUploadFlyRecordData  " + t4.c0.i());
            LauncherActivity.this.f3655k.sendMessage(LauncherActivity.this.f3655k.obtainMessage(1));
        }
    }

    private void Z(View view) {
        this.f3647c = (ProgressBar) view.findViewById(R.id.progressBar);
        this.f3648d = (TextView) view.findViewById(R.id.tv_load);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        Log.i("LauncherActivity", "chickPermission");
        if (this.f3654j.A0()) {
            for (String str : t3.d.a()) {
                if (checkSelfPermission(str) != 0) {
                    d4.b1.e(this, R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new b()).h(getResources().getString(R.string.permission_get_tips), R.id.content_tv).h(getResources().getString(R.string.grant_now), R.id.submit_tv).i();
                    return;
                }
            }
        }
        b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        new z4.a(this).a(new c(), t3.d.a());
    }

    private void d0(Context context) {
        new Thread(new e()).start();
    }

    public void c0() {
        d0(getApplicationContext());
    }

    public void e0() {
        if (this.f3654j.w0()) {
            a0();
            return;
        }
        d4.b1 b1VarE = d4.b1.e(this, R.layout.dialog_user_privacy, new int[]{R.id.user_select, R.id.privacy_select, R.id.user_terms_tv, R.id.privacy_agreement_tv, R.id.submit_tv, R.id.cancel_tv});
        b1VarE.b(R.id.user_select).setSelected(this.f3654j.v0());
        b1VarE.b(R.id.privacy_select).setSelected(this.f3654j.w0());
        ((TextView) b1VarE.b(R.id.privacy_agreement_tv)).getPaint().setFlags(8);
        ((TextView) b1VarE.b(R.id.user_terms_tv)).getPaint().setFlags(8);
        b1VarE.f(new a()).i();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d("LauncherActivity", "onCreate: orientation  " + configuration.orientation);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i("LauncherActivity", "onCreate");
        this.f3654j = SettingHelper.O(this);
        setContentView(R.layout.activity_launcher);
        Z(getWindow().getDecorView());
        this.f3647c.setVisibility(0);
        this.f3648d.setVisibility(0);
        boolean zB0 = this.f3654j.b0();
        int iC0 = this.f3654j.c0();
        this.f3654j.f2("");
        SDLActivity.setNetType(zB0, iC0);
        e0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f3655k.removeCallbacksAndMessages(null);
        Log.i("LauncherActivity", "onDestroy");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.i("LauncherActivity", "onPause");
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.i("LauncherActivity", "onResume");
    }
}
