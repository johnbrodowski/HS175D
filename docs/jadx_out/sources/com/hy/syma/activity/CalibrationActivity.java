package com.hy.syma.activity;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.hy.hs_fly2.R;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlyRemoteIdInfo;
import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class CalibrationActivity extends BaseActivity implements j4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f3401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b4.a f3402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FlySendInfo f3403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d4.u0 f3404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AnimationDrawable f3405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FlyReceiveInfo f3406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3407g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3408h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3409i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Handler f3410j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f3411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f3412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f3413m;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Log.w("CalibrationActivity", "updateCalibrate: " + message.what);
            switch (message.what) {
                case 1:
                    Log.i("CalibrationActivity", "updateCalibrate:MSG_FLY_SEND_GYRO_ADJUST");
                    CalibrationActivity.this.f3403c.setLevelCor(0);
                    CalibrationActivity.this.l0();
                    break;
                case 2:
                    if (CalibrationActivity.this.f3404d != null && CalibrationActivity.this.f3404d.isVisible()) {
                        CalibrationActivity.this.f3404d.i();
                        CalibrationActivity.this.f3404d.h(R.string.calibrate_finished);
                        CalibrationActivity.this.f3410j.sendEmptyMessageDelayed(3, 800L);
                        break;
                    }
                    break;
                case 3:
                    if (CalibrationActivity.this.f3404d != null && CalibrationActivity.this.f3404d.isVisible()) {
                        CalibrationActivity.this.f3404d.dismiss();
                        CalibrationActivity.this.f3404d = null;
                        break;
                    }
                    break;
                case 5:
                    if (CalibrationActivity.this.f3405e != null) {
                        CalibrationActivity.this.f3405e.stop();
                        CalibrationActivity.this.f3405e.selectDrawable(0);
                    }
                    CalibrationActivity.this.f3408h = false;
                    break;
                case 6:
                    t4.d0.e(CalibrationActivity.this, R.string.cali_success);
                    sendEmptyMessageDelayed(9, 2000L);
                    break;
                case 7:
                    t4.d0.e(CalibrationActivity.this, R.string.cali_fail);
                    sendEmptyMessage(5);
                    break;
                case 8:
                    t4.d0.e(CalibrationActivity.this, R.string.cali_time_out);
                    sendEmptyMessage(5);
                    break;
                case 9:
                    if (!CalibrationActivity.this.f3409i) {
                        CalibrationActivity.this.startActivity(new Intent(CalibrationActivity.this, (Class<?>) CalibrationMagActivity.class));
                    }
                    break;
            }
        }
    }

    private void e0(View view) {
        this.f3401a = (ImageView) view.findViewById(R.id.calibrate_anim_iv);
        this.f3411k = view.findViewById(R.id.next_tv);
        this.f3412l = view.findViewById(R.id.calibrate_btn);
        this.f3413m = view.findViewById(R.id.iv_back);
        this.f3411k.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5130a.i0(view2);
            }
        });
        this.f3412l.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5146a.j0(view2);
            }
        });
        this.f3413m.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5161a.k0(view2);
            }
        });
    }

    private void f0() {
        Log.i("CalibrationActivity", "calibrate:");
        this.f3408h = true;
        this.f3404d = new d4.u0();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", getResources().getString(R.string.calibrating));
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.f3404d.setArguments(bundle);
        this.f3404d.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        this.f3410j.sendEmptyMessageDelayed(3, 2000L);
        this.f3410j.sendEmptyMessageDelayed(7, 2000L);
        this.f3410j.sendEmptyMessageDelayed(8, 6000L);
        m0();
    }

    private void g0() {
        if (this.f3410j.hasMessages(7)) {
            this.f3410j.removeMessages(7);
        }
        if (this.f3410j.hasMessages(8)) {
            this.f3410j.removeMessages(8);
        }
    }

    private void h0() {
        this.f3405e = (AnimationDrawable) this.f3401a.getDrawable();
    }

    private void m0() {
        Log.i("CalibrationActivity", "updateCalibrate:init ");
        if (!this.f3410j.hasMessages(1)) {
            this.f3403c.setLevelCor(1);
            l0();
            this.f3410j.sendEmptyMessageDelayed(1, 1000L);
        }
        Log.i("CalibrationActivity", "updateCalibrate:end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void k0(View view) {
        int id = view.getId();
        if (id != R.id.calibrate_btn) {
            if (id != R.id.iv_back) {
                if (id == R.id.next_tv && !this.f3408h && !this.f3409i) {
                    this.f3409i = true;
                    if (this.f3410j.hasMessages(9)) {
                        this.f3410j.removeMessages(9);
                    }
                    startActivity(new Intent(this, (Class<?>) CalibrationMagActivity.class));
                }
            } else if (!this.f3408h) {
                onBackPressed();
            }
        } else if (this.f3407g) {
            this.f3405e.start();
            f0();
        } else {
            t4.d0.e(this, R.string.connect_device);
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
    public void M(FlyRemoteIdInfo flyRemoteIdInfo) {
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
    }

    public void l0() {
        this.f3402b.J(this.f3403c);
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (!this.f3407g) {
            this.f3407g = true;
        }
        if (this.f3406f.getInsCalib() != flyReceiveInfo.getInsCalib()) {
            if (flyReceiveInfo.getInsCalib() == 1) {
                g0();
                if (this.f3410j.hasMessages(3)) {
                    this.f3410j.removeMessages(3);
                }
                this.f3410j.sendEmptyMessage(3);
                this.f3410j.sendEmptyMessage(5);
                this.f3410j.sendEmptyMessage(6);
            }
            this.f3406f.setInsCalib(flyReceiveInfo.getInsCalib());
        }
        Log.d("CalibrationActivity", "onFlyReceiveProcess: " + this.f3406f.getCalibProgress());
        if (this.f3406f.getCalibProgress() != flyReceiveInfo.getCalibProgress()) {
            if (flyReceiveInfo.getCalibProgress() > 0 && this.f3410j.hasMessages(7)) {
                this.f3410j.removeMessages(7);
            }
            this.f3406f.setCalibProgress(flyReceiveInfo.getCalibProgress());
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_calibration);
        e0(getWindow().getDecorView());
        this.f3402b = b4.a.n();
        this.f3403c = new FlySendInfo();
        this.f3406f = new FlyReceiveInfo();
        h0();
        l0();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f3402b.p();
        g0();
        this.f3410j.sendEmptyMessage(5);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f3402b.s(this);
        this.f3409i = false;
        Log.i("CalibrationActivity", "onFlyReceiveProcess: onResume");
    }

    @Override // j4.b
    public void w(int i7) {
    }
}
