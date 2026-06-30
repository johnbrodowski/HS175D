package com.hy.syma.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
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
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes.dex */
public class CalibrationMagActivity2 extends BaseActivity implements j4.b, lgPro.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GifImageView f3448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f3449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b4.a f3450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FlySendInfo f3451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d4.u0 f3452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FlyReceiveInfo f3453f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private t4.a f3456i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f3459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f3460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f3461n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3454g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3455h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3457j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f3458k = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Log.i("CalibrationActivity", "updateCalibrate:MSG_FLY_SEND_MAG_ADJUST");
                    CalibrationMagActivity2.this.f3451d.setMagCor(0);
                    CalibrationMagActivity2.this.l0();
                    break;
                case 2:
                    if (CalibrationMagActivity2.this.f3452e != null && CalibrationMagActivity2.this.f3452e.isVisible()) {
                        CalibrationMagActivity2.this.f3452e.i();
                        CalibrationMagActivity2.this.f3452e.h(R.string.calibrate_finished);
                        CalibrationMagActivity2.this.f3458k.sendEmptyMessageDelayed(3, 800L);
                        break;
                    }
                    break;
                case 3:
                    if (CalibrationMagActivity2.this.f3452e != null && CalibrationMagActivity2.this.f3452e.isVisible()) {
                        CalibrationMagActivity2.this.f3452e.dismiss();
                        break;
                    }
                    break;
                case 4:
                    CalibrationMagActivity2.this.f3448a.setImageResource(R.mipmap.f3361s);
                    CalibrationMagActivity2.this.f3449b.setText(R.string.start_z_cali);
                    break;
                case 5:
                    CalibrationMagActivity2.this.f3448a.setImageResource(R.mipmap.f3360h);
                    ((pl.droidsonroids.gif.b) CalibrationMagActivity2.this.f3448a.getDrawable()).stop();
                    CalibrationMagActivity2.this.f3449b.clearAnimation();
                    CalibrationMagActivity2.this.f3449b.setVisibility(8);
                    CalibrationMagActivity2.this.f3455h = false;
                    break;
                case 6:
                    t4.d0.e(CalibrationMagActivity2.this, R.string.cali_success);
                    sendEmptyMessageDelayed(9, 2000L);
                    break;
                case 7:
                    t4.d0.e(CalibrationMagActivity2.this, R.string.cali_fail);
                    sendEmptyMessage(5);
                    break;
                case 8:
                    t4.d0.e(CalibrationMagActivity2.this, R.string.cali_time_out);
                    sendEmptyMessage(5);
                    break;
                case 9:
                    if (!CalibrationMagActivity2.this.f3457j) {
                        CalibrationMagActivity2.this.startActivity(new Intent(CalibrationMagActivity2.this, (Class<?>) MainActivity.class));
                    }
                    break;
            }
        }
    }

    private void e0(View view) {
        this.f3448a = (GifImageView) view.findViewById(R.id.gif_view);
        this.f3449b = (TextView) view.findViewById(R.id.cali_tips);
        this.f3459l = view.findViewById(R.id.start_fly_tv);
        this.f3460m = view.findViewById(R.id.calibrate_mag_btn);
        this.f3461n = view.findViewById(R.id.last_tv);
        this.f3459l.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5315a.i0(view2);
            }
        });
        this.f3460m.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5329a.j0(view2);
            }
        });
        this.f3461n.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5344a.k0(view2);
            }
        });
    }

    private void f0() {
        Log.i("CalibrationActivity", "calibrate:");
        m0();
        this.f3452e = new d4.u0();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", getResources().getString(R.string.calibrating));
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.f3452e.setArguments(bundle);
        this.f3452e.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        this.f3458k.sendEmptyMessageDelayed(3, 2000L);
        this.f3458k.sendEmptyMessageDelayed(7, 2000L);
    }

    private void g0() {
        if (this.f3458k.hasMessages(7)) {
            this.f3458k.removeMessages(7);
        }
        if (this.f3458k.hasMessages(8)) {
            this.f3458k.removeMessages(8);
        }
    }

    private void h0() {
    }

    private void m0() {
        Log.i("CalibrationActivity", "updateCalibrate:init ");
        if (!this.f3458k.hasMessages(1)) {
            this.f3451d.setMagCor(1);
            l0();
            this.f3458k.sendEmptyMessageDelayed(1, 1000L);
        }
        Log.i("CalibrationActivity", "updateCalibrate:end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void k0(View view) {
        int id = view.getId();
        if (id != R.id.calibrate_mag_btn) {
            if (id != R.id.last_tv) {
                if (id == R.id.start_fly_tv && !this.f3455h && !this.f3457j) {
                    this.f3457j = true;
                    if (this.f3458k.hasMessages(9)) {
                        this.f3458k.removeMessages(9);
                    }
                    startActivity(new Intent(this, (Class<?>) MainActivity.class));
                }
            } else if (!this.f3455h) {
                finish();
            }
        } else if (!this.f3454g) {
            t4.d0.e(this, R.string.connect_device);
        } else if (this.f3453f.getArmed() == 0) {
            this.f3455h = true;
            f0();
            h0();
            ((pl.droidsonroids.gif.b) this.f3448a.getDrawable()).start();
            this.f3449b.setVisibility(0);
            this.f3449b.setText(R.string.start_xy_cali);
            this.f3449b.startAnimation(this.f3456i.g());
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
        this.f3450c.J(this.f3451d);
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (!this.f3454g) {
            this.f3454g = true;
        }
        if (this.f3453f.getArmed() != flyReceiveInfo.getArmed()) {
            this.f3453f.setArmed(flyReceiveInfo.getArmed());
        }
        if (this.f3453f.getMagXYCalib() != flyReceiveInfo.getMagXYCalib()) {
            if (flyReceiveInfo.getMagXYCalib() == 1) {
                this.f3458k.sendEmptyMessage(4);
            }
            this.f3453f.setMagXYCalib(flyReceiveInfo.getMagXYCalib());
        }
        if (this.f3453f.getMagZCalib() != flyReceiveInfo.getMagZCalib()) {
            if (flyReceiveInfo.getMagZCalib() == 1) {
                this.f3458k.sendEmptyMessage(5);
                this.f3458k.sendEmptyMessage(6);
            }
            this.f3453f.setMagZCalib(flyReceiveInfo.getMagZCalib());
        }
        if (this.f3453f.getCalibProgress() != flyReceiveInfo.getCalibProgress()) {
            if (flyReceiveInfo.getCalibProgress() > 0 && this.f3458k.hasMessages(7)) {
                this.f3458k.removeMessages(7);
            }
            if (flyReceiveInfo.getCalibProgress() == 120) {
                this.f3458k.sendEmptyMessage(8);
            }
            this.f3453f.setCalibProgress(flyReceiveInfo.getCalibProgress());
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
        setContentView(R.layout.activity_mag_calibration_2);
        e0(getWindow().getDecorView());
        this.f3450c = b4.a.n();
        this.f3451d = new FlySendInfo();
        this.f3453f = new FlyReceiveInfo();
        l0();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        this.f3456i = t4.a.d(this);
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
        this.f3458k.sendEmptyMessage(5);
        this.f3450c.p();
        g0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f3450c.s(this);
        ((pl.droidsonroids.gif.b) this.f3448a.getDrawable()).stop();
        this.f3457j = false;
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
