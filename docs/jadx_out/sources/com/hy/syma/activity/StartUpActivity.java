package com.hy.syma.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.media.RingtoneManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.LocaleList;
import android.os.Message;
import android.os.Vibrator;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.R$drawable;
import com.hy.syma.activity2.avatar.AvatarChangeActivity;
import com.hy.syma.activity2.login.LoginActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.view.ImageLinearLayout;
import com.hy.syma.widget.scViewPager.DotsView;
import com.hy.syma.widget.scViewPager.SCViewPager;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import d4.b1;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class StartUpActivity extends BaseActivity implements r4.d, f3.a, j4.e, j4.b, lgPro.Callback {
    public static String I1;
    private ImageView A;
    private FlySendInfo A0;
    private View A1;
    private TextView B;
    private View B1;
    private Button C;
    private b4.a C0;
    private View C1;
    private TextView D;
    private com.hy.syma.model.b D0;
    private View D1;
    private ImageView E;
    private o3.a E0;
    private View E1;
    private TextView F;
    private SettingHelper F0;
    private View F1;
    private TextView G;
    private View G1;
    private TextView H;
    private View H1;
    private TextView I;
    private TextView J;
    private r4.c J0;
    private TextView K;
    private String[][] K0;
    private TextView L;
    private LinearLayout M;
    private LinearLayout N;
    private ImageLinearLayout O;
    private ImageLinearLayout P;
    private com.hy.syma.helper.f P0;
    private ImageLinearLayout Q;
    private ImageLinearLayout R;
    private TextView S;
    private String S0;
    private TextView T;
    private boolean T0;
    private TextView U;
    private int U0;
    private Guideline V;
    private File V0;
    private TextView W;
    private WifiManager W0;
    private TextView X;
    private boolean X0;
    private TextView Y;
    private boolean Y0;
    private TextView Z;
    private boolean Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private TextView f4540a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f4541a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private TextView f4543b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    int f4544b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private TextView f4546c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int[] f4547c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private TextView f4549d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private boolean f4550d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private TextView f4552e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private boolean f4553e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f4555f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private FlyReceiveGPSInfo f4556f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f4558g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    DecimalFormat f4559g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f4561h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    DecimalFormat f4562h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f4564i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private com.hy.syma.helper.l f4565i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f4567j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private MessageReceiver f4568j1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f4570k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private Handler f4571k1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f4573l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private Handler f4574l1;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f4576m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    FlySendBaseInfo f4577m1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f4579n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private View f4580n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RecyclerView f4581o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ConstraintLayout f4582o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private View f4583o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ConstraintLayout f4584p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View f4585p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private View f4586p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SCViewPager f4587q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private TextView f4588q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private View f4589q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DotsView f4590r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private EditText f4591r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private View f4592r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private EditText f4593s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f4594s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private View f4595s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f4596t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private TextView f4597t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private View f4598t1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f4599u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private EditText f4600u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private View f4601u1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f4602v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private TextView f4603v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private View f4604v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f4605w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private com.hy.syma.usb.a f4606w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private View f4607w1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f4608x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private o3.j f4609x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private View f4610x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageLinearLayout f4611y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private View f4613y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageLinearLayout f4614z;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private View f4616z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4539a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4542b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4545c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4548d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4551e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4554f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4557g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4560h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4563i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f4566j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4569k = 17;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4572l = 18;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f4575m = 19;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f4578n = 25;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f4612y0 = false;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    protected String f4615z0 = "5objs.prototxt";
    private int B0 = 0;
    private boolean G0 = true;
    private int H0 = 0;
    private boolean I0 = true;
    String[] L0 = new String[3];
    protected String M0 = "hy_pe_e.caffemodel";
    protected String N0 = "hy_pa_e.caffemodel";
    protected String O0 = "hy_pg_e.caffemodel";
    private String Q0 = "MGAData.bin";
    private String R0 = Environment.getExternalStorageDirectory().getPath() + "/SYMA/" + this.Q0;

    public class MessageReceiver extends BroadcastReceiver {
        public MessageReceiver() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            if (i7 <= 0) {
                StartUpActivity.this.f4597t0.setText(String.valueOf(i7));
                StartUpActivity.this.f4597t0.setVisibility(8);
                return;
            }
            int i8 = Integer.parseInt(StartUpActivity.this.f4597t0.getText().toString());
            if (i8 != i7) {
                Vibrator vibrator = (Vibrator) StartUpActivity.this.getSystemService("vibrator");
                StartUpActivity.this.f4597t0.setVisibility(0);
                StartUpActivity.this.f4597t0.setText(String.valueOf(i7));
                if (i7 > i8) {
                    RingtoneManager.getRingtone(StartUpActivity.this.getApplicationContext(), RingtoneManager.getDefaultUri(2)).play();
                    if (vibrator == null || !vibrator.hasVibrator()) {
                        return;
                    }
                    vibrator.vibrate(new long[]{10, 60}, -1);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            final int intExtra = intent.getIntExtra("UnreadMessageCount", 0);
            StartUpActivity.this.runOnUiThread(new Runnable() { // from class: com.hy.syma.activity.ta
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5310a.b(intExtra);
                }
            });
        }
    }

    class a implements b1.a {
        a() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                if (StartUpActivity.this.f4550d1) {
                    StartUpActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://webchat.7moor.com/wapchat.html?accessId=59a6b0a0-a3fa-11eb-ac15-3bcb0348f02b&fromUrl=http://HSGPSV5&urlTitle=HSGPSV5&language=EN&otherParams={\"agent\":\"8001\",\"peerId\":\"10066639\"}")));
                } else {
                    StartUpActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://webchat.7moor.com/wapchat.html?accessId=033f17e0-68e8-11eb-b704-1d14beee0e86&fromUrl=http://HSGPSV5ENAS&urlTitle=HS GPS V5 EN AS&language=EN&otherParams={\"peerId\":\"10064672\"}")));
                }
            }
            com.hy.syma.helper.i iVar = StartUpActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.K1();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.Z0();
        }
    }

    class d extends Handler {

        class a implements Runnable {

            /* JADX INFO: renamed from: com.hy.syma.activity.StartUpActivity$d$a$a, reason: collision with other inner class name */
            class C0039a implements l4.c {
                C0039a() {
                }

                @Override // l4.c
                public void a(int i7, com.hy.syma.model.m mVar) {
                    StartUpActivity.this.E1(i7, 0, mVar);
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    l4.a.h(StartUpActivity.this).n(StartUpActivity.this.V0, "/netPrivate/", StartUpActivity.this.Q0, new C0039a());
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
        }

        class b implements b1.a {
            b() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                switch (i7) {
                    case R.id.tv_cancel /* 2131297739 */:
                        b1Var.dismiss();
                        break;
                    case R.id.tv_confirm /* 2131297740 */:
                        StartUpActivity.this.f4584p.setVisibility(0);
                        b1Var.dismiss();
                        break;
                }
                com.hy.syma.helper.i iVar = StartUpActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        class c implements b1.a {
            c() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.tv_confirm) {
                    b1Var.dismiss();
                }
                com.hy.syma.helper.i iVar = StartUpActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                if (StartUpActivity.this.D0 == null || StartUpActivity.this.D0.e() <= 10007.0f) {
                    StartUpActivity startUpActivity = StartUpActivity.this;
                    startUpActivity.K0 = startUpActivity.I0 ? t3.b.f10787d : t3.b.f10786c;
                } else {
                    StartUpActivity startUpActivity2 = StartUpActivity.this;
                    startUpActivity2.K0 = startUpActivity2.I0 ? t3.b.f10785b : t3.b.f10784a;
                }
                if (StartUpActivity.this.E0 == null) {
                    StartUpActivity startUpActivity3 = StartUpActivity.this;
                    startUpActivity3.E0 = new o3.a(startUpActivity3.K0);
                    StartUpActivity.this.E0.d(StartUpActivity.this.H0);
                    StartUpActivity.this.E0.c(StartUpActivity.this);
                    StartUpActivity.this.e1();
                }
                if (StartUpActivity.this.F0.y().equals("X30")) {
                    StartUpActivity.this.f4587q.setCurrentItem(1);
                    StartUpActivity.this.f4587q.setCanTouch(false);
                    StartUpActivity.this.f4587q.invalidate();
                } else {
                    StartUpActivity.this.f4587q.setCurrentItem(0);
                    StartUpActivity.this.f4587q.setCanTouch(false);
                    StartUpActivity.this.f4587q.invalidate();
                }
                StartUpActivity.this.V0 = new File(StartUpActivity.this.R0);
                if (StartUpActivity.this.V0.exists()) {
                    com.hy.syma.helper.k.a().b(new Thread(new a()));
                }
                if (!StartUpActivity.this.f4550d1 && StartUpActivity.this.D0.j() == -1 && StartUpActivity.this.D0.m() != 2 && StartUpActivity.this.D0.o() && StartUpActivity.this.Y0) {
                    d4.b1.e(StartUpActivity.this, R.layout.dialog_switch_5g_wifi, new int[]{R.id.tv_confirm, R.id.tv_cancel}).f(new b()).i();
                }
                StartUpActivity.this.f4602v.setText(StartUpActivity.this.getResources().getString(R.string.firmware_ver).concat(StartUpActivity.this.F0.u0()));
                StartUpActivity.this.f4603v0.setText(StartUpActivity.this.F0.y());
                return;
            }
            if (i7 == 2) {
                StartUpActivity.this.f4584p.setVisibility(8);
                if (StartUpActivity.this.Y0) {
                    d4.b1.e(StartUpActivity.this, R.layout.dialog_switch_5g_wifi_result, new int[]{R.id.tv_confirm}).f(new c()).i();
                    return;
                }
                return;
            }
            if (i7 == 6) {
                StartUpActivity.this.X0 = true;
                if (StartUpActivity.this.f4612y0) {
                    return;
                }
                StartUpActivity.this.f4571k1.sendEmptyMessage(3);
                return;
            }
            if (i7 == 8) {
                StartUpActivity.this.K1();
                return;
            }
            if (i7 != 17) {
                if (i7 != 19) {
                    return;
                }
                try {
                    StartUpActivity.this.F0.H0(new p4.a().f((String) message.obj).intValue());
                    return;
                } catch (JSONException e8) {
                    e8.printStackTrace();
                    return;
                }
            }
            h4.c cVar = new h4.c();
            try {
                cVar = new p4.d().f((String) message.obj);
            } catch (JSONException e9) {
                e9.printStackTrace();
            }
            if (cVar.a() >= 0 && StartUpActivity.this.F0.g0() != cVar.a()) {
                StartUpActivity.this.F0.L1(cVar.a());
            }
            if (cVar.b() >= 0 && StartUpActivity.this.F0.h0() != cVar.b()) {
                StartUpActivity.this.F0.M1(cVar.b());
                StartUpActivity.this.F0.B1("");
                StartUpActivity.this.F0.I0(-1);
            }
            StartUpActivity.this.W0();
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4628c;

        e(t3.c cVar, int i7, int i8) {
            this.f4626a = cVar;
            this.f4627b = i7;
            this.f4628c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.J0.g(t4.m.a(this.f4626a, this.f4627b, this.f4628c));
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4631b;

        f(t3.c cVar, int i7) {
            this.f4630a = cVar;
            this.f4631b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.J0.g(t4.m.e(this.f4630a, this.f4631b));
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.f4608x.setText("UAV Ver:" + StartUpActivity.this.F0.x() + "(" + StartUpActivity.this.F0.z() + ")");
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.J1();
        }
    }

    class i implements Handler.Callback {
        i() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == -9) {
                ((com.hy.syma.usb.b) message.obj).a();
                return true;
            }
            if (i7 != -8) {
                return true;
            }
            return true;
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUpActivity.this.K1();
        }
    }

    class k implements ViewPager.OnPageChangeListener {
        k() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i7) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i7, float f7, int i8) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i7) {
            StartUpActivity.this.f4590r.a(i7);
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4640c;

        l(int i7, int i8, int i9) {
            this.f4638a = i7;
            this.f4639b = i8;
            this.f4640c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            r4.c.a(StartUpActivity.this).g(t4.m.m(this.f4638a, this.f4639b, this.f4640c));
        }
    }

    static /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4642a;

        static {
            int[] iArr = new int[t3.c.values().length];
            f4642a = iArr;
            try {
                iArr[t3.c.SYS_PARAM_GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4642a[t3.c.CMD_GET_DEVICEID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4642a[t3.c.SWITCH_5G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4642a[t3.c.MAX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("StartUpActivity", "parent：" + StartUpActivity.this.getApplication().getFilesDir());
            SDLActivity.setNetType(StartUpActivity.this.F0.b0(), StartUpActivity.this.F0.c0());
        }
    }

    class o implements DialogInterface.OnClickListener {
        o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            StartUpActivity.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    class p implements DialogInterface.OnClickListener {
        p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            dialogInterface.dismiss();
        }
    }

    class q implements b1.a {
        q() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            com.hy.syma.helper.i iVar = StartUpActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class r implements b1.a {
        r() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            com.hy.syma.helper.i iVar = StartUpActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    public StartUpActivity() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getPath());
        sb.append("/");
        sb.append("SYMA");
        this.S0 = sb.toString();
        this.T0 = false;
        this.U0 = 3;
        this.X0 = false;
        this.Y0 = false;
        this.Z0 = false;
        this.f4541a1 = false;
        this.f4544b1 = 0;
        this.f4547c1 = new int[]{R$drawable.startup_bg, R$drawable.feiji2};
        this.f4550d1 = false;
        this.f4553e1 = false;
        this.f4559g1 = new DecimalFormat("0.00");
        this.f4562h1 = new DecimalFormat("0.000000");
        this.f4571k1 = new d();
        this.f4577m1 = new FlySendBaseInfo();
    }

    private void C1() {
        new Thread(new n()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E1(int i7, int i8, com.hy.syma.model.m mVar) {
        if (i7 == 3) {
            this.f4571k1.sendEmptyMessage(5);
        } else {
            if (i7 != 4) {
                return;
            }
            this.f4571k1.sendEmptyMessage(4);
            G1(t3.c.AGPS_UPDATA, 1);
        }
    }

    private void F1(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new l(i7, i8, i9)));
    }

    private void G1(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new f(cVar, i7)));
    }

    private void H1(t3.c cVar, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new e(cVar, i7, i8)));
    }

    private void I1() {
        int iS = this.F0.s();
        int iR = this.F0.r();
        if (this.F0.p0() == 0) {
            this.f4577m1.setLimhigh((int) (((double) iR) / 3.2808399200439453d));
            this.f4577m1.setLimdistance((int) (((double) iS) / 3.2808399200439453d));
        } else {
            this.f4577m1.setLimhigh(iR);
            this.f4577m1.setLimdistance(iS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J1() {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        if (this.f4582o0.getVisibility() == 0) {
            boolean z7 = this.F0.p0() == 0;
            com.hy.syma.helper.d dVarC = com.hy.syma.helper.d.c();
            this.Z.setText(this.f4562h1.format((float) dVarC.d()) + "");
            this.X.setText(this.f4562h1.format((double) ((float) dVarC.e())) + "");
            TextView textView = this.f4543b0;
            if (z7) {
                sb = new StringBuilder();
                sb.append(this.f4559g1.format(((double) dVarC.b()) * 3.2808399200439453d));
                sb.append("ft");
            } else {
                sb = new StringBuilder();
                sb.append(this.f4559g1.format(dVarC.b()));
                sb.append("m");
            }
            textView.setText(sb.toString());
            TextView textView2 = this.f4549d0;
            if (z7) {
                sb2 = new StringBuilder();
                sb2.append(this.f4559g1.format(((double) dVarC.a()) * 3.2808399200439453d));
                sb2.append("ft/s");
            } else {
                sb2 = new StringBuilder();
                sb2.append(dVarC.a());
                sb2.append("m/s");
            }
            textView2.setText(sb2.toString());
            TextView textView3 = this.f4555f0;
            if (z7) {
                str = this.f4559g1.format(((double) dVarC.i()) * 3.2808399200439453d) + "ft/s";
            } else {
                str = dVarC.i() + "m/s";
            }
            textView3.setText(str);
            TextView textView4 = this.f4573l0;
            if (z7) {
                sb3 = new StringBuilder();
                sb3.append(this.f4559g1.format(((double) dVarC.h()) * 3.2808399200439453d));
                sb3.append("ft");
            } else {
                sb3 = new StringBuilder();
                sb3.append(this.f4559g1.format(dVarC.h()));
                sb3.append("m");
            }
            textView4.setText(sb3.toString());
            this.f4567j0.setText(this.f4562h1.format((float) dVarC.f()) + "");
            this.f4561h0.setText(this.f4562h1.format((double) ((float) dVarC.g())) + "");
            this.f4579n0.setText(t4.c0.d(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K1() {
        this.f4608x.setText("UAV Ver:" + this.F0.x() + "(" + this.F0.z() + ")");
        this.f4602v.setText(getResources().getString(R.string.firmware_ver).concat(this.F0.u0()));
    }

    private void U0(LocationManager locationManager) {
        if (locationManager.isProviderEnabled("gps")) {
            return;
        }
        t4.d0.e(this, R.string.open_gps);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.open_gps);
        builder.setMessage(R.string.open_gps_tips);
        builder.setPositiveButton(R.string.setting, new o());
        builder.setNegativeButton(R.string.cancel, new p());
        builder.show();
    }

    private void V0() {
        String strF0 = this.F0.f0();
        if (!strF0.equals("N/A") && !this.F0.w().equals("N/A") && !this.F0.u0().equals("N/A")) {
            t4.r.a(this, this.f4571k1, 17, 16);
            return;
        }
        Log.w("StartUpActivity", "appActivate null:" + strF0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0() {
        if (this.F0.b() <= 0 && this.F0.W().length() > 0 && !this.F0.w().isEmpty() && this.F0.g0() >= 0) {
            t4.r.b(this, this.f4571k1, 19, 16);
            return;
        }
        Log.w("StartUpActivity", "appActivate :" + this.F0.b() + " " + this.F0.W().length() + " " + this.F0.w().isEmpty() + " " + this.F0.g0());
    }

    private void X0() {
        if (this.F0.b() > 0) {
            t4.r.c(this, this.f4571k1, 25, 16);
        }
    }

    private void Y0(View view) {
        this.f4581o = (RecyclerView) view.findViewById(R.id.area_recyclerView);
        this.f4584p = (ConstraintLayout) view.findViewById(R.id.init_5g_layout);
        this.f4587q = (SCViewPager) view.findViewById(R.id.product_vp);
        this.f4590r = (DotsView) view.findViewById(R.id.product_dv);
        this.f4593s = (EditText) view.findViewById(R.id.glxs);
        this.f4596t = (TextView) view.findViewById(R.id.test);
        this.f4599u = (TextView) view.findViewById(R.id.app_version_tv);
        this.f4602v = (TextView) view.findViewById(R.id.firmware_version_tv);
        this.f4605w = (ImageView) view.findViewById(R.id.gift_img);
        this.f4608x = (TextView) view.findViewById(R.id.drone_version_tv);
        this.f4611y = (ImageLinearLayout) view.findViewById(R.id.facebook_btn);
        this.f4614z = (ImageLinearLayout) view.findViewById(R.id.login_btn);
        this.A = (ImageView) view.findViewById(R.id.read_select_img);
        this.B = (TextView) view.findViewById(R.id.read_select_tv);
        this.C = (Button) view.findViewById(R.id.send);
        this.D = (TextView) view.findViewById(R.id.operating_instruction_tv);
        this.E = (ImageView) view.findViewById(R.id.setting_btn);
        this.F = (TextView) view.findViewById(R.id.explain_5g_tv);
        this.G = (TextView) view.findViewById(R.id.ready_fly_tv);
        this.H = (TextView) view.findViewById(R.id.privacy_policy_read);
        this.I = (TextView) view.findViewById(R.id.privacy_policy_tv);
        this.J = (TextView) view.findViewById(R.id.privacy_policy_and);
        this.K = (TextView) view.findViewById(R.id.user_tv);
        this.L = (TextView) view.findViewById(R.id.before_tv);
        this.M = (LinearLayout) view.findViewById(R.id.area_content_layout);
        this.N = (LinearLayout) view.findViewById(R.id.area_drop_layout);
        this.O = (ImageLinearLayout) view.findViewById(R.id.info_btn);
        this.P = (ImageLinearLayout) view.findViewById(R.id.file_btn);
        this.Q = (ImageLinearLayout) view.findViewById(R.id.explain_control_tv);
        this.R = (ImageLinearLayout) view.findViewById(R.id.explain_app_tv);
        this.S = (TextView) view.findViewById(R.id.user_terms_tv);
        this.T = (TextView) view.findViewById(R.id.read_and_tv);
        this.U = (TextView) view.findViewById(R.id.privacy_agreement_tv);
        this.V = (Guideline) view.findViewById(R.id.line_1);
        this.W = (TextView) view.findViewById(R.id.lng_title);
        this.X = (TextView) view.findViewById(R.id.lng_tv);
        this.Y = (TextView) view.findViewById(R.id.lat_title);
        this.Z = (TextView) view.findViewById(R.id.lat_tv);
        this.f4540a0 = (TextView) view.findViewById(R.id.height_title);
        this.f4543b0 = (TextView) view.findViewById(R.id.height_tv);
        this.f4546c0 = (TextView) view.findViewById(R.id.h_speed_title);
        this.f4549d0 = (TextView) view.findViewById(R.id.h_speed_tv);
        this.f4552e0 = (TextView) view.findViewById(R.id.v_speed_title);
        this.f4555f0 = (TextView) view.findViewById(R.id.v_speed_tv);
        this.f4558g0 = (TextView) view.findViewById(R.id.takeoff_lng_title);
        this.f4561h0 = (TextView) view.findViewById(R.id.takeoff_lng_tv);
        this.f4564i0 = (TextView) view.findViewById(R.id.takeoff_lat_title);
        this.f4567j0 = (TextView) view.findViewById(R.id.takeoff_lat_tv);
        this.f4570k0 = (TextView) view.findViewById(R.id.elevation_title);
        this.f4573l0 = (TextView) view.findViewById(R.id.elevation_tv);
        this.f4576m0 = (TextView) view.findViewById(R.id.time_title);
        this.f4579n0 = (TextView) view.findViewById(R.id.time_tv);
        this.f4582o0 = (ConstraintLayout) view.findViewById(R.id.fly_info_layout);
        this.f4585p0 = view.findViewById(R.id.more_line);
        this.f4588q0 = (TextView) view.findViewById(R.id.login_title);
        this.f4591r0 = (EditText) view.findViewById(R.id.login_et);
        this.f4594s0 = (TextView) view.findViewById(R.id.create_title);
        this.f4597t0 = (TextView) view.findViewById(R.id.red_ball);
        this.f4600u0 = (EditText) view.findViewById(R.id.create_et);
        this.f4603v0 = (TextView) view.findViewById(R.id.drone_model_tv);
        this.f4580n1 = view.findViewById(R.id.setting_btn);
        this.f4583o1 = view.findViewById(R.id.operating_instruction_tv);
        this.f4586p1 = view.findViewById(R.id.explain_control_tv);
        this.f4589q1 = view.findViewById(R.id.explain_app_tv);
        this.f4592r1 = view.findViewById(R.id.facebook_btn);
        this.f4595s1 = view.findViewById(R.id.gift_img);
        this.f4598t1 = view.findViewById(R.id.login_btn);
        this.f4601u1 = view.findViewById(R.id.privacy_agreement_tv);
        this.f4604v1 = view.findViewById(R.id.user_terms_tv);
        this.f4607w1 = view.findViewById(R.id.read_select_img);
        this.f4610x1 = view.findViewById(R.id.privacy_policy_tv);
        this.f4613y1 = view.findViewById(R.id.user_tv);
        this.f4616z1 = view.findViewById(R.id.ready_fly_tv);
        this.A1 = view.findViewById(R.id.explain_5g_tv);
        this.B1 = view.findViewById(R.id.file_btn);
        this.C1 = view.findViewById(R.id.send);
        this.D1 = view.findViewById(R.id.info_btn);
        this.E1 = view.findViewById(R.id.fly_info_layout);
        this.F1 = view.findViewById(R.id.app_version_tv);
        this.G1 = view.findViewById(R.id.firmware_version_tv);
        View viewFindViewById = view.findViewById(R.id.main_layout);
        this.H1 = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ha
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5096a.f1(view2);
            }
        });
        this.f4580n1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5400a.g1(view2);
            }
        });
        this.f4583o1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ca
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5018a.r1(view2);
            }
        });
        this.f4586p1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.da
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5033a.u1(view2);
            }
        });
        this.f4589q1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ea
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5048a.v1(view2);
            }
        });
        this.f4592r1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.fa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5064a.w1(view2);
            }
        });
        this.f4595s1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ga
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5080a.x1(view2);
            }
        });
        this.f4598t1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ia
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5112a.y1(view2);
            }
        });
        this.f4601u1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ja
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5126a.z1(view2);
            }
        });
        this.f4604v1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ka
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5141a.A1(view2);
            }
        });
        this.f4607w1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.la
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5156a.h1(view2);
            }
        });
        this.f4610x1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ma
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5172a.i1(view2);
            }
        });
        this.f4613y1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.na
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5188a.j1(view2);
            }
        });
        this.f4616z1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.oa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5204a.k1(view2);
            }
        });
        this.A1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.pa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5220a.l1(view2);
            }
        });
        this.B1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.qa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5235a.m1(view2);
            }
        });
        this.C1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ra
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5250a.n1(view2);
            }
        });
        this.D1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.sa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5295a.o1(view2);
            }
        });
        this.E1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5369a.p1(view2);
            }
        });
        this.F1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5384a.q1(view2);
            }
        });
        this.G1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.aa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4985a.s1(view2);
            }
        });
        view.findViewById(R.id.test_btn).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ba
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5001a.t1(view2);
            }
        });
    }

    private void a1() {
        this.f4568j1 = new MessageReceiver();
        IntentFilter intentFilter = new IntentFilter(getPackageName() + ".UnreadMessageCount");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.f4568j1, intentFilter, 4);
        } else {
            registerReceiver(this.f4568j1, intentFilter);
        }
    }

    private void d1() {
        HandlerThread handlerThread = new HandlerThread("HeadPresenter.AccessoryHandlerThread");
        handlerThread.start();
        this.f4574l1 = new Handler(handlerThread.getLooper(), new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        this.f4581o.setLayoutManager(new LinearLayoutManager(this));
        this.f4581o.setHasFixedSize(true);
        this.f4581o.setNestedScrollingEnabled(false);
        this.f4581o.setAdapter(this.E0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void z1(View view) {
        switch (view.getId()) {
            case R.id.app_version_tv /* 2131296366 */:
            case R.id.firmware_version_tv /* 2131296672 */:
                int i7 = this.f4544b1;
                if (i7 >= 5) {
                    this.f4608x.setVisibility(0);
                } else {
                    this.f4544b1 = i7 + 1;
                }
                break;
            case R.id.explain_5g_tv /* 2131296652 */:
                startActivity(new Intent(this, (Class<?>) Explain5GActivity.class));
                break;
            case R.id.explain_app_tv /* 2131296653 */:
                startActivity(new Intent(this, (Class<?>) ActionActivity.class));
                break;
            case R.id.explain_control_tv /* 2131296654 */:
                startActivity(new Intent(this, (Class<?>) ExplainAppActivity.class));
                break;
            case R.id.facebook_btn /* 2131296655 */:
                if (!this.G0) {
                    d4.b1.e(this, R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new a()).h(getString(R.string.ok), R.id.submit_tv).h(getString(R.string.big_cancel), R.id.cancel_tv).h(getString(R.string.contact_us_tips_title), R.id.title_tv).h(getString(R.string.contact_us_tips), R.id.content_tv).i();
                } else {
                    startActivity(new Intent(this, (Class<?>) SupportActivity.class));
                }
                break;
            case R.id.file_btn /* 2131296658 */:
                startActivity(new Intent(this, (Class<?>) FolderActivity.class));
                break;
            case R.id.fly_info_layout /* 2131296695 */:
                this.f4582o0.setVisibility(8);
                this.F0.U0(this.f4600u0.getText().toString());
                this.F0.A1(this.f4591r0.getText().toString());
                break;
            case R.id.gift_img /* 2131296725 */:
                startActivity(new Intent(this, (Class<?>) GetGiftActivity.class));
                break;
            case R.id.info_btn /* 2131296860 */:
                if (this.f4582o0.getVisibility() != 0) {
                    this.f4582o0.setVisibility(0);
                    J1();
                }
                break;
            case R.id.init_5g_layout /* 2131296864 */:
                return;
            case R.id.login_btn /* 2131297031 */:
                if (!this.F0.y0()) {
                    startActivity(new Intent(this, (Class<?>) LoginActivity.class));
                } else {
                    startActivity(new Intent(this, (Class<?>) AvatarChangeActivity.class));
                }
                break;
            case R.id.main_layout /* 2131297053 */:
                int i8 = this.B0;
                if (i8 <= 10) {
                    this.B0 = i8 + 1;
                } else {
                    Intent intent = new Intent(this, (Class<?>) SystemLogActivity.class);
                    Bundle bundle = new Bundle();
                    bundle.putString("file_path", t4.f.p(this).q());
                    intent.putExtras(bundle);
                    startActivity(intent);
                }
                break;
            case R.id.privacy_agreement_tv /* 2131297305 */:
                d4.b1.e(this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new q()).h(Html.fromHtml(getString(R.string.policy_privacy_text), 63), R.id.content_tv).h(getString(R.string.policy_privacy_title), R.id.title_tv).i();
                break;
            case R.id.privacy_policy_tv /* 2131297310 */:
                Intent intent2 = new Intent(this, (Class<?>) PolicyActivity.class);
                intent2.putExtra("policy_title", getString(R.string.policy_privacy_title));
                startActivity(intent2);
                break;
            case R.id.read_select_img /* 2131297347 */:
                this.F0.Q0(!this.A.isSelected());
                D1();
                break;
            case R.id.ready_fly_tv /* 2131297349 */:
                if (!this.Z0) {
                    this.Z0 = true;
                    startActivity(new Intent(this, (Class<?>) MainActivity.class));
                }
                break;
            case R.id.send /* 2131297528 */:
                t4.l.a(this, new File(I1), "share");
                break;
            case R.id.setting_btn /* 2131297533 */:
                startActivity(new Intent(this, (Class<?>) SettingActivity.class));
                break;
            case R.id.user_terms_tv /* 2131297821 */:
                d4.b1.e(this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new r()).h(Html.fromHtml(getString(R.string.user_notice_text), 0), R.id.content_tv).h(getString(R.string.user_notice_title), R.id.title_tv).i();
                break;
            case R.id.user_tv /* 2131297822 */:
                Intent intent3 = new Intent(this, (Class<?>) PolicyActivity.class);
                intent3.putExtra("policy_title", getString(R.string.user_notice_title));
                startActivity(intent3);
                break;
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        startActivity(new Intent(this, (Class<?>) TestActivity.class));
    }

    @Override // j4.b
    public void A(FlyReceiveGPSInfo flyReceiveGPSInfo) {
        if (this.f4556f1.equals(flyReceiveGPSInfo)) {
            return;
        }
        if (flyReceiveGPSInfo.getAirplaneLon() != this.f4556f1.getAirplaneLon() || flyReceiveGPSInfo.getAirplaneLat() != this.f4556f1.getAirplaneLat()) {
            this.f4556f1.setAirplaneLon(flyReceiveGPSInfo.getAirplaneLon());
            this.f4556f1.setAirplaneLat(flyReceiveGPSInfo.getAirplaneLat());
            com.hy.syma.helper.d.c().l(((double) flyReceiveGPSInfo.getAirplaneLat()) / 1.0E7d);
            com.hy.syma.helper.d.c().m(((double) flyReceiveGPSInfo.getAirplaneLon()) / 1.0E7d);
        }
        if (flyReceiveGPSInfo.getAltitude() != this.f4556f1.getAltitude()) {
            this.f4556f1.setAltitude(flyReceiveGPSInfo.getAltitude());
            com.hy.syma.helper.d.c().k((flyReceiveGPSInfo.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) / 10.0f);
        }
        if (flyReceiveGPSInfo.getDistance() != this.f4556f1.getDistance()) {
            this.f4556f1.setDistance(flyReceiveGPSInfo.getDistance());
        }
        if (flyReceiveGPSInfo.getSpeed() != this.f4556f1.getSpeed()) {
            this.f4556f1.setSpeed(flyReceiveGPSInfo.getSpeed());
            com.hy.syma.helper.d.c().j(flyReceiveGPSInfo.getSpeed() / 10.0f);
        }
        if (flyReceiveGPSInfo.getVelocity() != this.f4556f1.getVelocity()) {
            this.f4556f1.setVelocity(flyReceiveGPSInfo.getVelocity());
            com.hy.syma.helper.d.c().q(flyReceiveGPSInfo.getVelocity() / 10.0f);
        }
        this.f4571k1.post(new h());
    }

    public void B1() {
        this.C0.J(this.A0);
    }

    public void D1() {
        if (this.F0.v0()) {
            this.A.setSelected(true);
            this.A.setImageResource(R$drawable.gouxuan_pre);
        } else {
            this.A.setSelected(false);
            this.A.setImageResource(R$drawable.gouxuan);
        }
    }

    @Override // j4.b
    public void E(FlyReceiveInfo2 flyReceiveInfo2) {
    }

    @Override // j4.b
    public void J(int i7) {
    }

    @Override // r4.d
    public void S(com.hy.syma.model.g gVar) {
        lgPro lgpro;
        int i7 = m.f4642a[t3.c.values()[gVar.a()].ordinal()];
        if (i7 == 1) {
            this.U0 = 0;
            this.D0 = SettingHelper.O(this).h();
            this.f4571k1.sendEmptyMessage(1);
            H1(t3.c.CMD_GET_DEVICEID, -1, -1);
            FlySendBaseInfo flySendBaseInfo = new FlySendBaseInfo();
            flySendBaseInfo.setLimhigh(this.F0.r());
            flySendBaseInfo.setLimdistance(this.F0.s());
            this.C0.u(flySendBaseInfo);
            if (this.D0.h() == 10) {
                if (this.F0.N() == 0) {
                    F1(18, 3840, 2160);
                } else {
                    F1(18, 4096, 3072);
                }
            }
            this.f4571k1.post(new b());
            if ("HS790".equals(this.F0.y())) {
                runOnUiThread(new c());
                return;
            }
            return;
        }
        if (i7 == 2) {
            try {
                this.F0.b1(new JSONObject(gVar.b()).getString("deviceID"));
                return;
            } catch (JSONException e8) {
                e8.printStackTrace();
                return;
            }
        }
        if (i7 == 3) {
            this.f4571k1.sendEmptyMessage(2);
            return;
        }
        if (i7 != 4 || (lgpro = this.mPro) == null || lgpro.CntState() == 5) {
            return;
        }
        this.F0.c1("N/A");
        this.F0.e1("");
        this.F0.f2("");
        this.f4571k1.sendEmptyMessage(8);
    }

    public void Z0() {
        startActivity(new Intent(this, (Class<?>) StartUp70Activity.class));
        finish();
    }

    @Override // f3.a
    public void a(View view, int i7) {
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
        int i8 = Integer.parseInt(this.K0[i7][2]);
        if (i8 <= 0) {
            t4.d0.e(this, R.string.set_5g_fail);
            return;
        }
        H1(t3.c.SWITCH_5G, Integer.parseInt(this.K0[i7][0], 16), i8);
        this.H0 = i7;
        this.E0.d(i7);
        this.E0.notifyDataSetChanged();
    }

    public Locale b1() {
        return LocaleList.getDefault().get(0);
    }

    public String c1() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Exception e8) {
            e8.printStackTrace();
            return "N/A";
        }
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
        Log.i("StartUpActivity", "UAV Ver " + flyReceiveBaseInfo.toString());
        this.f4571k1.post(new g());
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (this.f4541a1) {
            return;
        }
        this.f4541a1 = true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.f4606w0.w(HyApplication.g());
        b4.a.n().G();
        HyApplication.h().e();
        this.f4565i1.r();
        unregisterReceiver(this.f4565i1.m());
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        if (iVar != null) {
            iVar.D();
            this.soundPoolHelper = null;
        }
        HyApplication.h().f();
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
        if (i7 != 5) {
            if ((i7 == 0 || i7 == 1) && !this.J0.b()) {
                this.F0.c1("N/A");
                this.F0.e1("");
                this.F0.f2("");
                runOnUiThread(new j());
                return;
            }
            return;
        }
        if ("HS790".equals(this.F0.y())) {
            this.F0.d1("LG");
            HyApplication.h().d();
        } else {
            this.F0.d1("LG");
        }
        this.f4603v0.setText("LG");
        if (this.F0.z0()) {
            this.F0.X0(20);
            this.F0.Y0(20);
        }
        I1();
        this.C0.u(this.f4577m1);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01b1  */
    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.StartUpActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f4565i1.r();
        unregisterReceiver(this.f4565i1.m());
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
        this.F0.f2("v" + ((lghwinfo.FmtVer >> 24) & 255) + "." + ((lghwinfo.FmtVer >> 16) & 255) + "." + ((lghwinfo.FmtVer >> 8) & 255) + "." + (lghwinfo.FmtVer & 255));
        this.f4602v.setText(getResources().getString(R.string.firmware_ver).concat(this.F0.u0()));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.J0.n(this);
        this.C0.p();
        this.Y0 = false;
        this.f4541a1 = false;
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f4606w0.q0(this.f4574l1);
        this.J0.f(this);
        this.C0.s(this);
        this.Y0 = true;
        this.Z0 = false;
        this.f4541a1 = false;
        this.f4603v0.setText(this.F0.y());
        if (HyApplication.f3367l) {
            if (this.mPro == null) {
                this.mPro = lxSigPro.getLogicInstance();
            }
            this.mPro.SetDevId();
            lgPro lgpro = this.mPro;
            lgpro.Interface = this;
            lgpro.Connect("172.16.11.1");
            if (this.mPro.CntState() != 5 && !this.J0.b()) {
                this.F0.c1("N/A");
                this.F0.e1("");
                this.F0.f2("");
            }
        }
        K1();
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        this.decodeDataUtil.c(bArr, bArr.length);
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
    }

    @Override // j4.e
    public void s(byte[] bArr) {
    }

    @Override // r4.d
    public void update(byte[] bArr) {
    }

    @Override // j4.b
    public void w(int i7) {
    }
}
