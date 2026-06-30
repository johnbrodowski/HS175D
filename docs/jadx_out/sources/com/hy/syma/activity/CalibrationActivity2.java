package com.hy.syma.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.helper.SettingHelper;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class CalibrationActivity2 extends BaseActivity implements j4.b, lgPro.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b4.a f3415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlySendInfo f3416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d4.u0 f3417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FlyReceiveInfo f3418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3419e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3420f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3421g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f3422h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f3423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f3424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f3425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f3426l;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Log.i("CalibrationActivity", "updateCalibrate:MSG_FLY_SEND_GYRO_ADJUST");
                    CalibrationActivity2.this.f3416b.setLevelCor(0);
                    CalibrationActivity2.this.l0();
                    break;
                case 2:
                    if (CalibrationActivity2.this.f3417c != null && CalibrationActivity2.this.f3417c.isVisible()) {
                        CalibrationActivity2.this.f3417c.i();
                        CalibrationActivity2.this.f3417c.h(R.string.calibrate_finished);
                        CalibrationActivity2.this.f3422h.sendEmptyMessageDelayed(3, 800L);
                        break;
                    }
                    break;
                case 3:
                    if (CalibrationActivity2.this.f3417c != null && CalibrationActivity2.this.f3417c.isVisible()) {
                        CalibrationActivity2.this.f3417c.dismiss();
                        break;
                    }
                    break;
                case 5:
                    CalibrationActivity2.this.f3420f = false;
                    break;
                case 6:
                    t4.d0.e(CalibrationActivity2.this, R.string.cali_success);
                    sendEmptyMessageDelayed(9, 2000L);
                    break;
                case 7:
                    t4.d0.e(CalibrationActivity2.this, R.string.cali_fail);
                    sendEmptyMessage(5);
                    break;
                case 8:
                    t4.d0.e(CalibrationActivity2.this, R.string.cali_time_out);
                    sendEmptyMessage(5);
                    break;
                case 9:
                    if (!CalibrationActivity2.this.f3421g) {
                        CalibrationActivity2.this.startActivity(new Intent(CalibrationActivity2.this, (Class<?>) CalibrationMagActivity2.class));
                    }
                    break;
            }
        }
    }

    private void d0(View view) {
        this.f3423i = view.findViewById(R.id.next_tv);
        this.f3424j = view.findViewById(R.id.calibrate_btn);
        this.f3425k = view.findViewById(R.id.iv_back);
        this.f3426l = view.findViewById(R.id.continue_tv);
        this.f3423i.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5177a.h0(view2);
            }
        });
        this.f3424j.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5193a.i0(view2);
            }
        });
        this.f3425k.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5209a.j0(view2);
            }
        });
        this.f3426l.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5224a.k0(view2);
            }
        });
    }

    private void e0() {
        Log.i("CalibrationActivity", "calibrate:");
        this.f3420f = true;
        m0();
        this.f3417c = new d4.u0();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", getResources().getString(R.string.calibrating));
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.f3417c.setArguments(bundle);
        this.f3417c.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        this.f3422h.sendEmptyMessageDelayed(3, 2000L);
        this.f3422h.sendEmptyMessageDelayed(8, 10000L);
    }

    private void f0() {
        if (this.f3422h.hasMessages(7)) {
            this.f3422h.removeMessages(7);
        }
        if (this.f3422h.hasMessages(8)) {
            this.f3422h.removeMessages(8);
        }
    }

    private void g0() {
    }

    private void m0() {
        Log.i("CalibrationActivity", "updateCalibrate:init ");
        if (!this.f3422h.hasMessages(1)) {
            this.f3416b.setLevelCor(1);
            l0();
            this.f3422h.sendEmptyMessageDelayed(1, 1000L);
        }
        Log.i("CalibrationActivity", "updateCalibrate:end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void k0(View view) {
        switch (view.getId()) {
            case R.id.calibrate_btn /* 2131296431 */:
                if (!this.f3419e) {
                    t4.d0.e(this, R.string.connect_device);
                } else if (this.f3418d.getArmed() == 0) {
                    Log.w("CalibrationActivity", "onFlyReceiveProcess: ----");
                    e0();
                }
                break;
            case R.id.continue_tv /* 2131296532 */:
                if (!this.f3420f && !this.f3421g) {
                    this.f3421g = true;
                    if (this.f3422h.hasMessages(9)) {
                        this.f3422h.removeMessages(9);
                    }
                    startActivity(new Intent(this, (Class<?>) MainActivity.class));
                }
                break;
            case R.id.iv_back /* 2131296894 */:
                if (!this.f3420f) {
                    onBackPressed();
                }
                break;
            case R.id.next_tv /* 2131297232 */:
                if (!this.f3420f && !this.f3421g) {
                    this.f3421g = true;
                    if (this.f3422h.hasMessages(9)) {
                        this.f3422h.removeMessages(9);
                    }
                    startActivity(new Intent(this, (Class<?>) CalibrationMagActivity2.class));
                }
                break;
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    @Override // j4.b
    public void A(FlyReceiveGPSInfo flyReceiveGPSInfo) {
    }

    @Override // j4.b
    public void E(FlyReceiveInfo2 flyReceiveInfo2) {
    }

    @Override // j4.b
    public void J(int i7) {
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
    }

    public void l0() {
        this.f3415a.J(this.f3416b);
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (!this.f3419e) {
            this.f3419e = true;
        }
        if (this.f3418d.getArmed() != flyReceiveInfo.getArmed()) {
            this.f3418d.setArmed(flyReceiveInfo.getArmed());
        }
        if (this.f3418d.getInsCalib() != flyReceiveInfo.getInsCalib()) {
            if (flyReceiveInfo.getInsCalib() == 1) {
                f0();
                this.f3422h.sendEmptyMessage(5);
                this.f3422h.sendEmptyMessage(6);
            } else if (this.f3422h.hasMessages(7)) {
                this.f3422h.removeMessages(7);
            }
            this.f3418d.setInsCalib(flyReceiveInfo.getInsCalib());
            Log.i("CalibrationActivity", "onFlyReceiveProcess: getInsCalib " + this.f3418d.getInsCalib());
        }
        if (this.f3418d.getCalibProgress() != flyReceiveInfo.getCalibProgress()) {
            Log.d("CalibrationActivity", "onFlyReceiveProcess: " + flyReceiveInfo.getCalibProgress());
            if (flyReceiveInfo.getCalibProgress() > 0 && this.f3422h.hasMessages(7)) {
                this.f3422h.removeMessages(7);
            }
            this.f3418d.setCalibProgress(flyReceiveInfo.getCalibProgress());
        }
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
        SettingHelper settingHelperO = SettingHelper.O(this);
        if (settingHelperO.z0()) {
            settingHelperO.X0(20);
            settingHelperO.Y0(20);
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_calibration_2);
        d0(getWindow().getDecorView());
        this.f3415a = b4.a.n();
        this.f3416b = new FlySendInfo();
        this.f3418d = new FlyReceiveInfo();
        g0();
        l0();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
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
        this.f3415a.p();
        f0();
        this.f3420f = false;
        this.f3422h.removeCallbacksAndMessages(null);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f3415a.s(this);
        this.f3421g = false;
        if (HyApplication.f3367l) {
            if (this.mPro == null) {
                this.mPro = lxSigPro.getLogicInstance();
            }
            lgPro lgpro = this.mPro;
            if (lgpro != null) {
                lgpro.Interface = this;
            }
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        this.decodeDataUtil.c(bArr, bArr.length);
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
    }

    @Override // j4.b
    public void w(int i7) {
    }
}
