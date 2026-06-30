package com.hy.syma.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.helper.SettingHelper;
import java.util.Locale;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class SettingActivity extends BaseActivity implements r4.d, j4.b, f3.a {
    private static boolean C0 = false;
    private TextView A;
    private View A0;
    private LinearLayout B;
    private View B0;
    private TextView C;
    private TextView D;
    private l4.a E;
    private r4.c F;
    private SettingHelper G;
    private b4.a H;
    private FlySendInfo I;
    private com.hy.syma.model.b L;
    private d4.f1 M;
    private int N;
    private boolean O;
    private t4.f P;
    private o3.a R;
    private String[][] U;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f4363a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private View f4364a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f4365b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private View f4366b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageButton f4367c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private View f4368c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConstraintLayout f4369d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private View f4370d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f4371e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private View f4372e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f4373f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f4374f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f4375g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private View f4376g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f4377h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f4378h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f4379i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f4380i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f4381j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f4382j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f4383k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private View f4384k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f4385l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private View f4386l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f4387m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private View f4388m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f4389n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private View f4390n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f4391o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private View f4392o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f4393p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View f4394p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f4395q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private View f4396q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f4397r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View f4398r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f4399s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private View f4400s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f4401t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private View f4402t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f4403u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private View f4404u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LinearLayout f4405v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private View f4406v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LinearLayout f4407w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private View f4408w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LinearLayout f4409x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private View f4410x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LinearLayout f4411y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private View f4412y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RecyclerView f4413z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private View f4414z0;
    private int J = 0;
    private int K = -1;
    private boolean Q = false;
    private int S = 0;
    private boolean T = true;
    private int V = 0;
    private Handler X = new c();
    private com.hy.syma.model.m Y = null;
    boolean Z = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4417c;

        a(int i7, int i8, int i9) {
            this.f4415a = i7;
            this.f4416b = i8;
            this.f4417c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            r4.c.a(SettingActivity.this).g(t4.m.m(this.f4415a, this.f4416b, this.f4417c));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4419a;

        static {
            int[] iArr = new int[t3.c.values().length];
            f4419a = iArr;
            try {
                iArr[t3.c.MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4419a[t3.c.FIRMWARE_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4419a[t3.c.FIRMWARE_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4419a[t3.c.SYS_PARAM_GET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 0) {
                SettingActivity.this.L0();
            }
            if (i7 == 1) {
                if (SettingActivity.this.M == null || !SettingActivity.this.M.isVisible()) {
                    return;
                }
                SettingActivity.this.B1(message.arg1, message.arg2, (com.hy.syma.model.m) message.obj);
                return;
            }
            if (i7 == 2) {
                SettingActivity.this.Q = true;
                SettingActivity.this.F1(t3.c.FIRMWARE_UPDATE, "");
                sendEmptyMessageDelayed(16, 120000L);
                return;
            }
            if (i7 == 3) {
                SettingActivity.this.Q = false;
                if (SettingActivity.this.M == null || !SettingActivity.this.M.isVisible()) {
                    return;
                }
                SettingActivity.this.M.u();
                SettingActivity.this.M.s(R.string.software_update_failed);
                return;
            }
            if (i7 == 5) {
                if (SettingActivity.this.M == null || !SettingActivity.this.M.isVisible()) {
                    return;
                }
                SettingActivity.this.M.u();
                SettingActivity.this.M.s(R.string.software_update_failed);
                return;
            }
            if (i7 == 6) {
                SettingActivity.this.Q = false;
                SettingActivity.this.J = 2;
                if (SettingActivity.this.M == null || !SettingActivity.this.M.isVisible()) {
                    return;
                }
                SettingActivity.this.M.u();
                SettingActivity.this.M.s(R.string.software_update_successfully);
                return;
            }
            if (i7 == 7) {
                SettingActivity.this.I.setLevelCor(0);
                SettingActivity.this.q1();
                return;
            }
            switch (i7) {
                case 16:
                    if (SettingActivity.this.Q) {
                        SettingActivity.this.Q = false;
                        if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                            SettingActivity.this.M.u();
                            SettingActivity.this.M.s(R.string.software_update_failed_update_again);
                            break;
                        }
                    }
                    break;
                case 17:
                    if (SettingActivity.C0) {
                        Log.i("SettingActivity", "MSG_SFTP_DOWNLOAD_SUCCESS");
                    }
                    if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                        SettingActivity.this.M.u();
                        SettingActivity.this.M.s(R.string.sftp_download_successfully);
                        break;
                    }
                    break;
                case 18:
                    if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                        SettingActivity.this.w1(message.arg1, message.arg2 + 1, (com.hy.syma.model.m) message.obj);
                        break;
                    }
                    break;
                default:
                    switch (i7) {
                        case 20:
                            if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                                SettingActivity.this.M.u();
                                SettingActivity.this.M.s(R.string.it_is_the_latest_version);
                                break;
                            }
                            break;
                        case 21:
                            if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                                SettingActivity.this.M.u();
                                SettingActivity.this.M.s(R.string.sftp_is_maintaining);
                                break;
                            }
                            break;
                        case 22:
                            if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                                SettingActivity.this.M.u();
                                SettingActivity.this.M.s(R.string.sftp_net_wrong);
                                break;
                            }
                            break;
                        case 23:
                            if (SettingActivity.this.M != null && SettingActivity.this.M.isVisible()) {
                                SettingActivity.this.M.t();
                                SettingActivity.this.M.s(R.string.sftp_avail_version);
                                break;
                            }
                            break;
                        case 24:
                            t4.d0.g(SettingActivity.this, "设置成功，重启飞行器后生效");
                            break;
                    }
                    break;
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4422b;

        d(t3.c cVar, String str) {
            this.f4421a = cVar;
            this.f4422b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zG = SettingActivity.this.F.g(t4.m.f(this.f4421a, this.f4422b));
            if (this.f4421a == t3.c.FIRMWARE_UPDATE) {
                SettingActivity.this.X.sendEmptyMessage(zG ? 4 : 5);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4425b;

        e(t3.c cVar, int i7) {
            this.f4424a = cVar;
            this.f4425b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zG = SettingActivity.this.F.g(t4.m.e(this.f4424a, this.f4425b));
            if (this.f4424a == t3.c.FIRMWARE_UPDATE) {
                SettingActivity.this.X.sendEmptyMessage(zG ? 4 : 5);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4429c;

        f(t3.c cVar, int i7, int i8) {
            this.f4427a = cVar;
            this.f4428b = i7;
            this.f4429c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strA = t4.m.a(this.f4427a, this.f4428b, this.f4429c);
            if (SettingActivity.C0) {
                Log.i("SettingActivity", "str:" + strA);
            }
            SettingActivity.this.F.g(strA);
        }
    }

    private void A1() {
        this.f4391o.setSelected(this.W == 1);
        this.f4393p.setSelected(this.W == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B1(int i7, int i8, com.hy.syma.model.m mVar) {
        if (i7 == 1) {
            this.M.u();
            this.M.s(R.string.device_connect_failed);
            return;
        }
        if (i7 == 3) {
            this.M.u();
            this.M.s(R.string.software_update_failed);
            return;
        }
        if (i7 == 4) {
            this.M.q(R.string.software_updating, i8);
            if (i8 == 2) {
                this.X.sendEmptyMessage(2);
                return;
            }
            return;
        }
        if (i7 != 5) {
            return;
        }
        if (mVar != null && mVar.b() > 0) {
            this.M.r((int) ((mVar.a() * 100) / mVar.b()));
        }
        this.M.q(R.string.software_updating, i8);
    }

    private void C1(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new a(i7, i8, i9)));
    }

    private void D1(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new e(cVar, i7)));
    }

    private void E1(t3.c cVar, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new f(cVar, i7, i8)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F1(t3.c cVar, String str) {
        com.hy.syma.helper.k.a().b(new Thread(new d(cVar, str)));
    }

    private void I0(View view) {
        this.f4363a = (ImageView) view.findViewById(R.id.back_img);
        this.f4365b = (TextView) view.findViewById(R.id.title_tv);
        this.f4367c = (ImageButton) view.findViewById(R.id.update_btn);
        this.f4369d = (ConstraintLayout) view.findViewById(R.id.language_select_layout);
        this.f4371e = (TextView) view.findViewById(R.id.chinese_tv);
        this.f4373f = (TextView) view.findViewById(R.id.english_tv);
        this.f4375g = (TextView) view.findViewById(R.id.jp_tv);
        this.f4377h = (TextView) view.findViewById(R.id.de_tv);
        this.f4379i = (TextView) view.findViewById(R.id.left_hand_tv);
        this.f4381j = (TextView) view.findViewById(R.id.right_hand_tv);
        this.f4383k = (TextView) view.findViewById(R.id.record_on_tv);
        this.f4385l = (TextView) view.findViewById(R.id.record_off_tv);
        this.f4387m = (TextView) view.findViewById(R.id.tips_on_tv);
        this.f4389n = (TextView) view.findViewById(R.id.tips_off_tv);
        this.f4391o = (TextView) view.findViewById(R.id.meter_tv);
        this.f4393p = (TextView) view.findViewById(R.id.foot_tv);
        this.f4395q = (TextView) view.findViewById(R.id.area_name);
        this.f4397r = (TextView) view.findViewById(R.id.version);
        this.f4399s = (TextView) view.findViewById(R.id.stabilitation_on_tv);
        this.f4401t = (TextView) view.findViewById(R.id.stabilitation_off_tv);
        this.f4403u = (TextView) view.findViewById(R.id.stabilitation_test_tv);
        this.f4405v = (LinearLayout) view.findViewById(R.id.stabilitation_layout);
        this.f4407w = (LinearLayout) view.findViewById(R.id.area_select_ll);
        this.f4409x = (LinearLayout) view.findViewById(R.id.area_layout);
        this.f4411y = (LinearLayout) view.findViewById(R.id.area_drop_layout);
        this.f4413z = (RecyclerView) view.findViewById(R.id.area_recyclerView);
        this.A = (TextView) view.findViewById(R.id.language_tv);
        this.B = (LinearLayout) view.findViewById(R.id.image_ratio_layout);
        this.C = (TextView) view.findViewById(R.id.image_ratio_tv1);
        this.D = (TextView) view.findViewById(R.id.image_ratio_tv2);
        this.f4364a0 = view.findViewById(R.id.back_img);
        this.f4366b0 = view.findViewById(R.id.update_btn);
        this.f4368c0 = view.findViewById(R.id.chinese_tv);
        this.f4370d0 = view.findViewById(R.id.record_on_tv);
        this.f4372e0 = view.findViewById(R.id.area_layout);
        this.f4374f0 = view.findViewById(R.id.title_tv);
        this.f4376g0 = view.findViewById(R.id.iv_exit_btn);
        this.f4378h0 = view.findViewById(R.id.stabilitation_on_tv);
        this.f4380i0 = view.findViewById(R.id.stabilitation_off_tv);
        this.f4382j0 = view.findViewById(R.id.stabilitation_test_tv);
        this.f4384k0 = view.findViewById(R.id.jp_tv);
        this.f4386l0 = view.findViewById(R.id.english_tv);
        this.f4388m0 = view.findViewById(R.id.de_tv);
        this.f4390n0 = view.findViewById(R.id.fr_tv);
        this.f4392o0 = view.findViewById(R.id.es_tv);
        this.f4394p0 = view.findViewById(R.id.it_tv);
        this.f4396q0 = view.findViewById(R.id.language_tv);
        this.f4398r0 = view.findViewById(R.id.language_select_layout);
        this.f4400s0 = view.findViewById(R.id.left_hand_tv);
        this.f4402t0 = view.findViewById(R.id.right_hand_tv);
        this.f4404u0 = view.findViewById(R.id.record_off_tv);
        this.f4406v0 = view.findViewById(R.id.setting_main);
        this.f4408w0 = view.findViewById(R.id.image_ratio_tv1);
        this.f4410x0 = view.findViewById(R.id.image_ratio_tv2);
        this.f4412y0 = view.findViewById(R.id.tips_on_tv);
        this.f4414z0 = view.findViewById(R.id.tips_off_tv);
        this.A0 = view.findViewById(R.id.meter_tv);
        this.B0 = view.findViewById(R.id.foot_tv);
        this.f4364a0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4999a.O0(view2);
            }
        });
        this.f4366b0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5031a.P0(view2);
            }
        });
        this.f4368c0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5186a.a1(view2);
            }
        });
        this.f4370d0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5202a.j1(view2);
            }
        });
        this.f4372e0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5218a.k1(view2);
            }
        });
        this.f4374f0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5233a.l1(view2);
            }
        });
        this.f4376g0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5248a.m1(view2);
            }
        });
        this.f4378h0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5293a.n1(view2);
            }
        });
        this.f4380i0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5308a.o1(view2);
            }
        });
        this.f4382j0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5324a.p1(view2);
            }
        });
        this.f4384k0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5170a.Q0(view2);
            }
        });
        this.f4386l0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5338a.R0(view2);
            }
        });
        this.f4388m0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5354a.S0(view2);
            }
        });
        this.f4390n0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5368a.T0(view2);
            }
        });
        this.f4392o0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5383a.U0(view2);
            }
        });
        this.f4394p0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5399a.V0(view2);
            }
        });
        this.f4396q0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4984a.W0(view2);
            }
        });
        this.f4398r0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5000a.X0(view2);
            }
        });
        this.f4400s0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5017a.Y0(view2);
            }
        });
        this.f4402t0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5016a.Z0(view2);
            }
        });
        this.f4404u0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5046a.b1(view2);
            }
        });
        this.f4406v0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5062a.c1(view2);
            }
        });
        this.f4408w0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5078a.d1(view2);
            }
        });
        this.f4410x0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5094a.e1(view2);
            }
        });
        this.f4412y0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5110a.f1(view2);
            }
        });
        this.f4414z0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5125a.g1(view2);
            }
        });
        this.A0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5139a.h1(view2);
            }
        });
        this.B0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5154a.i1(view2);
            }
        });
    }

    private void J0(Locale locale) {
        this.G.u1(locale.getLanguage());
        Intent intent = new Intent();
        intent.setClass(this, StartUpActivity.class);
        intent.setFlags(335544320);
        startActivity(intent);
    }

    private void K0(int i7, boolean z7) {
        if (z7) {
            this.G.s1(i7);
        }
        if (i7 == 0) {
            if (z7) {
                C1(18, 3840, 2160);
            }
            this.C.setSelected(true);
            this.D.setSelected(false);
            return;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                this.C.setVisibility(8);
                this.D.setVisibility(8);
                return;
            }
            return;
        }
        if (z7) {
            C1(18, 4096, 3072);
        }
        this.D.setSelected(true);
        this.C.setSelected(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        if (!this.F.b()) {
            if (C0) {
                Log.i("SettingActivity", "checkOtaUpdate VERSION_UNCONNECT");
            }
            this.J = 0;
            y1(false);
            return;
        }
        if (this.L == null) {
            this.J = 2;
            y1(false);
            return;
        }
        int iC = this.G.C();
        if (C0) {
            Log.i("SettingActivity", "checkOtaUpdate " + this.L.e() + " version:" + iC);
        }
        if (iC <= this.L.e() || !this.L.n()) {
            this.J = 2;
            y1(false);
        } else {
            this.J = 1;
            y1(true);
        }
    }

    private int M0(int i7) {
        int i8 = 0;
        while (true) {
            String[][] strArr = this.U;
            if (i8 >= strArr.length) {
                return 0;
            }
            if (i7 == Integer.parseInt(strArr[i8][0], 16)) {
                return i8;
            }
            i8++;
        }
    }

    private void N0() {
        this.f4413z.setLayoutManager(new LinearLayoutManager(this));
        this.f4413z.setHasFixedSize(true);
        this.f4413z.setNestedScrollingEnabled(false);
        this.f4413z.setAdapter(this.R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void p1(View view) {
        switch (view.getId()) {
            case R.id.area_layout /* 2131296371 */:
                if (this.f4411y.getVisibility() == 0) {
                    this.f4411y.setVisibility(8);
                } else {
                    this.f4411y.setVisibility(0);
                }
                break;
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.chinese_tv /* 2131296482 */:
                x1(Locale.SIMPLIFIED_CHINESE, true);
                break;
            case R.id.de_tv /* 2131296555 */:
                x1(new Locale("de"), true);
                break;
            case R.id.english_tv /* 2131296640 */:
                x1(Locale.ENGLISH, true);
                break;
            case R.id.es_tv /* 2131296647 */:
                x1(new Locale("es"), true);
                break;
            case R.id.foot_tv /* 2131296702 */:
                this.W = 0;
                A1();
                break;
            case R.id.fr_tv /* 2131296707 */:
                x1(new Locale("fr"), true);
                break;
            case R.id.image_ratio_tv1 /* 2131296836 */:
                K0(0, true);
                break;
            case R.id.image_ratio_tv2 /* 2131296837 */:
                K0(1, true);
                break;
            case R.id.it_tv /* 2131296871 */:
                x1(new Locale("it"), true);
                break;
            case R.id.iv_exit_btn /* 2131296900 */:
                HyApplication.h().f();
                break;
            case R.id.jp_tv /* 2131296924 */:
                x1(new Locale("ja"), true);
                break;
            case R.id.language_select_layout /* 2131296940 */:
                this.f4369d.setVisibility(8);
                break;
            case R.id.language_tv /* 2131296942 */:
                this.f4369d.setVisibility(0);
                break;
            case R.id.left_hand_tv /* 2131296956 */:
                t1(false);
                break;
            case R.id.meter_tv /* 2131297135 */:
                this.W = 1;
                A1();
                break;
            case R.id.record_off_tv /* 2131297351 */:
                z1(false, true);
                break;
            case R.id.record_on_tv /* 2131297352 */:
                z1(true, true);
                break;
            case R.id.right_hand_tv /* 2131297446 */:
                t1(true);
                break;
            case R.id.setting_main /* 2131297534 */:
                if (this.f4411y.getVisibility() != 8) {
                    this.f4411y.setVisibility(8);
                }
                break;
            case R.id.stabilitation_off_tv /* 2131297592 */:
                u1(0, true);
                break;
            case R.id.stabilitation_on_tv /* 2131297593 */:
                u1(1, true);
                break;
            case R.id.stabilitation_test_tv /* 2131297594 */:
                u1(2, true);
                break;
            case R.id.tips_off_tv /* 2131297701 */:
                v1(false, true);
                break;
            case R.id.tips_on_tv /* 2131297702 */:
                v1(true, true);
                break;
            case R.id.title_tv /* 2131297709 */:
                int i7 = this.V + 1;
                this.V = i7;
                if (i7 >= 5) {
                    this.f4397r.setText(this.G.i0());
                }
                break;
            case R.id.update_btn /* 2131297805 */:
                if (C0) {
                    Log.w("SettingActivity", "update_layout click ");
                }
                break;
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    private void r1(int i7) {
        String str = this.U[i7][1];
        if (i7 > 0) {
            str = str + "(5G)";
        }
        this.f4395q.setText(str);
    }

    private void s1() {
        d4.f1 f1Var;
        if (this.K < 0 || (f1Var = this.M) == null || !f1Var.isVisible()) {
            return;
        }
        this.K = -1;
        this.X.sendEmptyMessage(3);
    }

    private void t1(boolean z7) {
        this.O = z7;
        if (z7) {
            this.f4379i.setSelected(false);
            this.f4381j.setSelected(true);
            this.G.m1(true);
        } else {
            this.f4379i.setSelected(true);
            this.f4381j.setSelected(false);
            if (this.f4381j.isEnabled()) {
                this.G.m1(false);
            }
        }
    }

    private void u1(int i7, boolean z7) {
        if (i7 == 0) {
            this.f4399s.setSelected(false);
            this.f4401t.setSelected(true);
            this.f4403u.setSelected(false);
        } else if (i7 == 1) {
            this.f4399s.setSelected(true);
            this.f4401t.setSelected(false);
            this.f4403u.setSelected(false);
        } else if (i7 == 2) {
            this.f4399s.setSelected(false);
            this.f4401t.setSelected(false);
            this.f4403u.setSelected(true);
        }
        if (z7) {
            this.G.W1(i7);
        }
    }

    private void v1(boolean z7, boolean z8) {
        if (z7) {
            this.f4387m.setSelected(true);
            this.f4389n.setSelected(false);
        } else {
            this.f4387m.setSelected(false);
            this.f4389n.setSelected(true);
        }
        if (z8) {
            this.G.M0(z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w1(int i7, int i8, com.hy.syma.model.m mVar) {
        if (i7 == 3) {
            this.X.sendEmptyMessage(22);
            return;
        }
        if (i7 == 4) {
            this.M.r(100);
            this.M.q(R.string.sftp_downloading, i8);
        } else {
            if (i7 != 5) {
                return;
            }
            if (mVar != null && mVar.b() > 0) {
                this.M.r((int) ((mVar.a() * 100.0f) / mVar.b()));
            }
            this.M.q(R.string.sftp_downloading, i8);
        }
    }

    private void x1(Locale locale, boolean z7) {
        Log.i("SettingActivity", "setLanguageView " + locale.toString());
        if (locale.getLanguage().equals(Locale.CHINA.getLanguage())) {
            this.A.setText("简体中文");
        } else if (locale.getLanguage().equals("de")) {
            this.A.setText("Deutsch");
        } else if (locale.getLanguage().equals("ja")) {
            this.A.setText("日本语");
        } else {
            this.A.setText("English");
        }
        if (z7) {
            t4.d0.a();
            J0(locale);
        }
    }

    private void y1(boolean z7) {
    }

    private void z1(boolean z7, boolean z8) {
        if (z7) {
            this.f4383k.setSelected(true);
            this.f4385l.setSelected(false);
        } else {
            this.f4383k.setSelected(false);
            this.f4385l.setSelected(true);
        }
        if (z8) {
            this.G.P1(z7);
        }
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

    @Override // r4.d
    public void S(com.hy.syma.model.g gVar) {
        int i7 = b.f4419a[t3.c.values()[gVar.a()].ordinal()];
        if (i7 == 1) {
            this.X.sendEmptyMessage(9);
            return;
        }
        if (i7 != 2) {
            if (i7 == 3) {
                this.X.sendEmptyMessage(0);
                return;
            } else {
                if (i7 != 4) {
                    return;
                }
                this.X.sendEmptyMessage(0);
                return;
            }
        }
        this.K = gVar.d();
        if (C0) {
            Log.w("SettingActivity", "FIRMWARE_UPDATE e:" + this.K);
        }
        if (gVar.d() == 0) {
            this.X.sendEmptyMessage(6);
        } else {
            this.X.sendEmptyMessage(3);
        }
    }

    @Override // f3.a
    public void a(View view, int i7) {
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
        int i8 = Integer.parseInt(this.U[i7][2]);
        if (i8 <= 0) {
            t4.d0.e(this, R.string.set_5g_fail);
            return;
        }
        if (!this.F.b()) {
            t4.d0.e(this, R.string.connect_device);
            return;
        }
        E1(t3.c.SWITCH_5G, Integer.parseInt(this.U[i7][0], 16), i8);
        this.S = i7;
        this.R.d(i7);
        this.f4411y.setVisibility(8);
        r1(this.S);
        this.R.notifyDataSetChanged();
        this.X.sendEmptyMessage(24);
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_setting);
        I0(getWindow().getDecorView());
        this.G = SettingHelper.O(getApplicationContext());
        this.f4365b.setText(R.string.setting);
        this.F = r4.c.a(this);
        this.E = l4.a.h(this);
        this.H = b4.a.n();
        this.I = new FlySendInfo();
        this.T = v4.a.b(this);
        this.P = t4.f.p(this);
        this.L = this.G.h();
        this.W = this.G.p0();
        A1();
        com.hy.syma.model.b bVar = this.L;
        if ((bVar == null || bVar.e() <= 10007.0f) && !this.G.t0()) {
            this.U = this.T ? t3.b.f10787d : t3.b.f10786c;
        } else {
            this.U = this.T ? t3.b.f10785b : t3.b.f10784a;
        }
        com.hy.syma.model.b bVar2 = this.L;
        if (bVar2 != null && bVar2.h() == 10) {
            this.B.setVisibility(0);
        }
        o3.a aVar = new o3.a(this.U);
        this.R = aVar;
        aVar.c(this);
        N0();
        r4.c.a(this).f(this);
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        r4.c.a(this).n(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.F.n(this);
        this.H.p();
        this.X.removeCallbacksAndMessages(null);
        this.G.a1(this.N);
        this.G.G0(this.O);
        int iP0 = this.G.p0();
        int i7 = this.W;
        if (iP0 != i7) {
            this.G.a2(i7);
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.H.s(this);
        this.F.f(this);
        this.L = this.G.h();
        L0();
        x1(new Locale(this.G.Q()), false);
        t1(this.G.a());
        z1(this.G.j0(), false);
        v1(this.G.f(), false);
        u1(this.G.n0(), false);
        s1();
        D1(t3.c.SYS_PARAM_GET, -1);
        com.hy.syma.model.b bVar = this.L;
        if (bVar != null) {
            this.S = M0(bVar.j());
        }
        r1(this.S);
        this.R.d(this.S);
        this.R.notifyDataSetChanged();
        if (t4.k.d(this.G.d0(), this.G.e0())) {
            this.Z = true;
            this.f4407w.setVisibility(8);
        } else {
            com.hy.syma.model.b bVar2 = this.L;
            if (bVar2 == null || (bVar2.m() != 2 && this.L.o())) {
                com.hy.syma.model.b bVar3 = this.L;
                if (bVar3 != null && bVar3.h() == 2 && this.G.i().equals("1.4.9")) {
                    this.f4407w.setVisibility(8);
                }
            } else {
                this.f4407w.setVisibility(8);
            }
        }
        K0(this.G.N(), false);
    }

    public void q1() {
        this.H.J(this.I);
    }

    @Override // r4.d
    public void update(byte[] bArr) {
    }

    @Override // j4.b
    public void w(int i7) {
    }
}
