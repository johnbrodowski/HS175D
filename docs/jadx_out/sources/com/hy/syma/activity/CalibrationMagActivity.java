package com.hy.syma.activity;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class CalibrationMagActivity extends BaseActivity implements j4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f3428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f3429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f3430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b4.a f3431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FlySendInfo f3432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d4.u0 f3433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AnimationDrawable f3434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AnimationDrawable f3435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AnimationDrawable f3436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AnimationDrawable f3437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FlyReceiveInfo f3438k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t4.a f3441n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f3444q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f3445r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f3446s;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3439l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3440m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3442o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f3443p = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Log.i("CalibrationActivity", "updateCalibrate:MSG_FLY_SEND_MAG_ADJUST");
                    CalibrationMagActivity.this.f3432e.setMagCor(0);
                    CalibrationMagActivity.this.s0();
                    break;
                case 2:
                    if (CalibrationMagActivity.this.f3433f != null && CalibrationMagActivity.this.f3433f.isVisible()) {
                        CalibrationMagActivity.this.f3433f.i();
                        CalibrationMagActivity.this.f3433f.h(R.string.calibrate_finished);
                        CalibrationMagActivity.this.f3443p.sendEmptyMessageDelayed(3, 800L);
                        break;
                    }
                    break;
                case 3:
                    if (CalibrationMagActivity.this.f3433f != null && CalibrationMagActivity.this.f3433f.isVisible()) {
                        CalibrationMagActivity.this.f3433f.dismiss();
                        break;
                    }
                    break;
                case 4:
                    if (CalibrationMagActivity.this.f3434g != null) {
                        CalibrationMagActivity.this.f3434g.stop();
                    }
                    CalibrationMagActivity.this.f3428a.setImageResource(R.drawable.calibrate_vertical);
                    CalibrationMagActivity calibrationMagActivity = CalibrationMagActivity.this;
                    calibrationMagActivity.f3435h = (AnimationDrawable) calibrationMagActivity.f3428a.getDrawable();
                    if (CalibrationMagActivity.this.f3436i != null) {
                        CalibrationMagActivity.this.f3436i.stop();
                    }
                    CalibrationMagActivity.this.f3429b.setImageResource(R.drawable.calibrate_fast);
                    CalibrationMagActivity calibrationMagActivity2 = CalibrationMagActivity.this;
                    calibrationMagActivity2.f3437j = (AnimationDrawable) calibrationMagActivity2.f3429b.getDrawable();
                    CalibrationMagActivity.this.f3430c.setText(R.string.start_z_cali);
                    CalibrationMagActivity.this.f3435h.start();
                    CalibrationMagActivity.this.f3437j.start();
                    break;
                case 5:
                    if (CalibrationMagActivity.this.f3435h != null) {
                        CalibrationMagActivity.this.f3435h.stop();
                    }
                    if (CalibrationMagActivity.this.f3437j != null) {
                        CalibrationMagActivity.this.f3437j.stop();
                    }
                    CalibrationMagActivity.this.f3428a.setImageResource(R.drawable.calibrate_level);
                    CalibrationMagActivity.this.f3429b.setImageResource(R.drawable.calibrate);
                    CalibrationMagActivity.this.f3430c.clearAnimation();
                    CalibrationMagActivity.this.f3430c.setVisibility(8);
                    CalibrationMagActivity.this.f3440m = false;
                    break;
                case 6:
                    t4.d0.e(CalibrationMagActivity.this, R.string.cali_success);
                    sendEmptyMessageDelayed(9, 2000L);
                    break;
                case 7:
                    t4.d0.e(CalibrationMagActivity.this, R.string.cali_fail);
                    sendEmptyMessage(5);
                    break;
                case 8:
                    t4.d0.e(CalibrationMagActivity.this, R.string.cali_time_out);
                    sendEmptyMessage(5);
                    break;
                case 9:
                    if (!CalibrationMagActivity.this.f3442o) {
                        CalibrationMagActivity.this.startActivity(new Intent(CalibrationMagActivity.this, (Class<?>) MainActivity.class));
                    }
                    break;
            }
        }
    }

    private void l0(View view) {
        this.f3428a = (ImageView) view.findViewById(R.id.action_anim_iv);
        this.f3429b = (ImageView) view.findViewById(R.id.flight_anim_iv);
        this.f3430c = (TextView) view.findViewById(R.id.cali_tips);
        this.f3444q = view.findViewById(R.id.start_fly_tv);
        this.f3445r = view.findViewById(R.id.calibrate_mag_btn);
        this.f3446s = view.findViewById(R.id.last_tv);
        this.f3444q.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5239a.p0(view2);
            }
        });
        this.f3445r.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5285a.q0(view2);
            }
        });
        this.f3446s.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5299a.r0(view2);
            }
        });
    }

    private void m0() {
        Log.i("CalibrationActivity", "calibrate:");
        t0();
        this.f3433f = new d4.u0();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", getResources().getString(R.string.calibrating));
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.f3433f.setArguments(bundle);
        this.f3433f.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        this.f3443p.sendEmptyMessageDelayed(3, 2000L);
        this.f3443p.sendEmptyMessageDelayed(7, 2000L);
    }

    private void n0() {
        if (this.f3443p.hasMessages(7)) {
            this.f3443p.removeMessages(7);
        }
        if (this.f3443p.hasMessages(8)) {
            this.f3443p.removeMessages(8);
        }
    }

    private void o0() {
        this.f3434g = (AnimationDrawable) this.f3428a.getDrawable();
        this.f3436i = (AnimationDrawable) this.f3429b.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void r0(View view) {
        int id = view.getId();
        if (id != R.id.calibrate_mag_btn) {
            if (id != R.id.last_tv) {
                if (id == R.id.start_fly_tv && !this.f3440m && !this.f3442o) {
                    this.f3442o = true;
                    if (this.f3443p.hasMessages(9)) {
                        this.f3443p.removeMessages(9);
                    }
                    startActivity(new Intent(this, (Class<?>) MainActivity.class));
                }
            } else if (!this.f3440m) {
                finish();
            }
        } else if (this.f3439l) {
            this.f3440m = true;
            m0();
            o0();
            this.f3434g.start();
            this.f3436i.start();
            this.f3430c.setVisibility(0);
            this.f3430c.setText(R.string.start_xy_cali);
            this.f3430c.startAnimation(this.f3441n.g());
        } else {
            t4.d0.e(this, R.string.connect_device);
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    private void t0() {
        Log.i("CalibrationActivity", "updateCalibrate:init ");
        if (!this.f3443p.hasMessages(1)) {
            this.f3432e.setMagCor(1);
            s0();
            this.f3443p.sendEmptyMessageDelayed(1, 1000L);
        }
        Log.i("CalibrationActivity", "updateCalibrate:end");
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

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (!this.f3439l) {
            this.f3439l = true;
        }
        if (this.f3438k.getMagXYCalib() != flyReceiveInfo.getMagXYCalib()) {
            if (flyReceiveInfo.getMagXYCalib() == 1) {
                this.f3443p.sendEmptyMessage(4);
            }
            this.f3438k.setMagXYCalib(flyReceiveInfo.getMagXYCalib());
        }
        if (this.f3438k.getMagZCalib() != flyReceiveInfo.getMagZCalib()) {
            if (flyReceiveInfo.getMagZCalib() == 1) {
                this.f3443p.sendEmptyMessage(5);
                this.f3443p.sendEmptyMessage(6);
            }
            this.f3438k.setMagZCalib(flyReceiveInfo.getMagZCalib());
        }
        if (this.f3438k.getCalibProgress() != flyReceiveInfo.getCalibProgress()) {
            if (flyReceiveInfo.getCalibProgress() > 0 && this.f3443p.hasMessages(7)) {
                this.f3443p.removeMessages(7);
            }
            if (flyReceiveInfo.getCalibProgress() == 120) {
                this.f3443p.sendEmptyMessage(8);
            }
            this.f3438k.setCalibProgress(flyReceiveInfo.getCalibProgress());
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_mag_calibration);
        l0(getWindow().getDecorView());
        this.f3431d = b4.a.n();
        this.f3432e = new FlySendInfo();
        this.f3438k = new FlyReceiveInfo();
        s0();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        this.f3441n = t4.a.d(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f3443p.sendEmptyMessage(5);
        this.f3431d.p();
        n0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f3431d.s(this);
        this.f3442o = false;
    }

    public void s0() {
        this.f3431d.J(this.f3432e);
    }

    @Override // j4.b
    public void w(int i7) {
    }
}
