package com.test;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.hy.lglib.R$id;
import com.hy.lglib.R$layout;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import com.lxWiFiUtil;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AppCompatActivity implements lgPro.Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SimpleDateFormat f7128e = new SimpleDateFormat("yyyyMMddHHmmssSS", Locale.ENGLISH);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f7131c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private lgPro f7129a = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lxWiFiUtil f7130b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7132d = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity.this.W();
        }
    }

    private void V(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        startActivity(new Intent(this, (Class<?>) PreviewActivity.class));
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onBoradCastCbk(lgPro lgpro, lgPro.lgBroadCast lgbroadcast) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onCaptureCbk(lgPro lgpro, int i7, String str) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onCfgCbk(lgPro lgpro, int i7, int i8, String str) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onCntStateCbk(lgPro lgpro, int i7) {
        Log.e("连接状态", "连接: " + i7);
        if (i7 == 5) {
            lxWiFiUtil lxwifiutil = this.f7130b;
            if (lxwifiutil != null) {
                lxwifiutil.f6811d = lxWiFiUtil.q(this);
            }
            lgpro.StPlay(-1);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_main);
        Button button = (Button) findViewById(R$id.btnStart);
        this.f7131c = button;
        button.setOnClickListener(new a());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        lxWiFiUtil lxwifiutil = this.f7130b;
        if (lxwifiutil != null) {
            lxwifiutil.r();
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onDevInFoCbk(lgPro lgpro, lgPro.lgDevInFo lgdevinfo) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onDlStateCbk(lgPro lgpro, int i7, lgPro.lgDlState lgdlstate) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onFileListCbk(lgPro lgpro, int i7, int i8, lgPro.lgFileItem[] lgfileitemArr) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onHwInFoCbk(lgPro lgpro, lgPro.lgHwInFo lghwinfo) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        lxWiFiUtil lxwifiutil = this.f7130b;
        if (lxwifiutil != null) {
            lxwifiutil.s();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f7129a.SetDevId();
        lgPro lgpro = this.f7129a;
        lgpro.Interface = this;
        lgpro.Connect("172.16.11.1");
        lxWiFiUtil lxwifiutil = this.f7130b;
        if (lxwifiutil != null) {
            lxwifiutil.u();
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        V(bArr);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
        if (lgpro == null || lgframeinfo == null) {
            return;
        }
        Log.d("onstreamcbk", "MAIN回传数据流" + lgframeinfo.toString());
    }
}
