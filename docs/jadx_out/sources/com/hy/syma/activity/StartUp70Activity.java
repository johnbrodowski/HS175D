package com.hy.syma.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.provider.FontsContractCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.R$drawable;
import com.hy.syma.activity2.login.LoginActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.UserInfoService;
import com.hy.syma.network.WebRetrofitManager;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import d4.b1;
import d4.i;
import java.io.IOException;
import java.util.Locale;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.SDLActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class StartUp70Activity extends BaseActivity implements r4.d, f3.a, j4.e, j4.b, lgPro.Callback {
    private FlySendInfo E;
    private b4.a F;
    private com.hy.syma.model.b G;
    private o3.a H;
    private SettingHelper I;
    private r4.c L;
    private String[][] M;
    private com.hy.syma.helper.f R;
    private String U;
    private boolean V;
    private int W;
    private WifiManager X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f4471a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f4473b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private com.hy.syma.usb.a f4475c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private com.hy.syma.helper.l f4477d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Handler f4479e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Handler f4481f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private View f4483g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f4485h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f4487i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f4489j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private View f4491k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private View f4493l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private View f4495m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private View f4497n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f4498o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private View f4499o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f4500p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View f4501p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f4502q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private View f4503q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f4504r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View f4505r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f4506s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ConstraintLayout f4507t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConstraintLayout f4508u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f4509v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ScrollView f4510w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ConstraintLayout f4511x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ConstraintLayout f4512y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f4513z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4470a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4472b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4474c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4476d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4478e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4480f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4482g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4484h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4486i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f4488j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4490k = 17;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4492l = 18;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f4494m = 19;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f4496n = 25;
    private d4.i A = new d4.i();
    private boolean B = false;
    private boolean C = false;
    protected String D = "5objs.prototxt";
    private int J = 0;
    private boolean K = true;
    String[] N = new String[3];
    protected String O = "0818_14500.caffemodel";
    protected String P = "hy_pa_e.caffemodel";
    protected String Q = "hy_pg_v7.caffemodel";
    private String S = "MGAData.bin";
    private String T = Environment.getExternalStorageDirectory().getPath() + "/SYMA/" + this.S;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUp70Activity.this.G0();
        }
    }

    class b extends Handler {

        class a implements b1.a {
            a() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                switch (i7) {
                    case R.id.tv_cancel /* 2131297739 */:
                        b1Var.dismiss();
                        break;
                    case R.id.tv_confirm /* 2131297740 */:
                        StartUp70Activity.this.f4507t.setVisibility(0);
                        b1Var.dismiss();
                        break;
                }
                com.hy.syma.helper.i iVar = StartUp70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        /* JADX INFO: renamed from: com.hy.syma.activity.StartUp70Activity$b$b, reason: collision with other inner class name */
        class C0037b implements b1.a {
            C0037b() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.tv_confirm) {
                    b1Var.dismiss();
                }
                com.hy.syma.helper.i iVar = StartUp70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        class c implements b1.a {
            c() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.tv_confirm) {
                    StartUp70Activity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                    b1Var.dismiss();
                }
                com.hy.syma.helper.i iVar = StartUp70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        class d implements b1.a {
            d() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.tv_again) {
                    StartUp70Activity.this.V = false;
                } else if (i7 == R.id.tv_skip) {
                    StartUp70Activity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                }
                b1Var.dismiss();
                com.hy.syma.helper.i iVar = StartUp70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                Log.i("StartUp70Activity", "MSG_GET_TCP_DATE");
                if (StartUp70Activity.this.G == null || StartUp70Activity.this.G.e() <= 10007.0f) {
                    StartUp70Activity startUp70Activity = StartUp70Activity.this;
                    startUp70Activity.M = startUp70Activity.K ? t3.b.f10787d : t3.b.f10786c;
                } else {
                    StartUp70Activity startUp70Activity2 = StartUp70Activity.this;
                    startUp70Activity2.M = startUp70Activity2.K ? t3.b.f10785b : t3.b.f10784a;
                }
                if (StartUp70Activity.this.H == null) {
                    StartUp70Activity startUp70Activity3 = StartUp70Activity.this;
                    startUp70Activity3.H = new o3.a(startUp70Activity3.M);
                    StartUp70Activity.this.H.d(StartUp70Activity.this.J);
                    StartUp70Activity.this.H.c(StartUp70Activity.this);
                    StartUp70Activity.this.I0();
                }
                if (StartUp70Activity.this.G.m() != 2 && StartUp70Activity.this.G.j() == -1 && StartUp70Activity.this.Z) {
                    d4.b1.e(StartUp70Activity.this, R.layout.dialog_switch_5g_wifi, new int[]{R.id.tv_confirm, R.id.tv_cancel}).f(new a()).i();
                    return;
                }
                return;
            }
            if (i7 == 2) {
                StartUp70Activity.this.f4507t.setVisibility(8);
                if (StartUp70Activity.this.Z) {
                    d4.b1.e(StartUp70Activity.this, R.layout.dialog_switch_5g_wifi_result, new int[]{R.id.tv_confirm}).f(new C0037b()).i();
                    return;
                }
                return;
            }
            if (i7 == 3) {
                if (StartUp70Activity.this.Z) {
                    d4.b1.e(StartUp70Activity.this, R.layout.dialog_connect_tips, new int[]{R.id.tv_confirm}).f(new c()).i();
                    return;
                }
                return;
            }
            if (i7 == 6) {
                StartUp70Activity.this.Y = true;
                if (StartUp70Activity.this.B) {
                    return;
                }
                StartUp70Activity.this.f4479e0.sendEmptyMessage(3);
                return;
            }
            if (i7 == 7) {
                if (StartUp70Activity.this.Z) {
                    d4.b1.e(StartUp70Activity.this, R.layout.dialog_connect_tips_fail, new int[]{R.id.tv_again, R.id.tv_skip}).f(new d()).i();
                    return;
                }
                return;
            }
            if (i7 == 9) {
                Log.i("StartUp70Activity", "MSG_DOWNLOAD_PROGRESS " + message.arg1);
                return;
            }
            if (i7 != 17) {
                if (i7 != 19) {
                    if (i7 != 25) {
                        return;
                    }
                    Log.i("StartUp70Activity", "MSG_APP_ONLINE_SUCCESS result:" + message.obj);
                    return;
                }
                Log.i("StartUp70Activity", "appActivate result:" + message.obj);
                try {
                    int iIntValue = new p4.a().f((String) message.obj).intValue();
                    Log.i("StartUp70Activity", "appId result:" + iIntValue);
                    StartUp70Activity.this.I.H0(iIntValue);
                    return;
                } catch (JSONException e8) {
                    e8.printStackTrace();
                    return;
                }
            }
            Log.i("StartUp70Activity", "MSG_AVTIVATE_SUCCESS result:" + message.obj);
            h4.c cVar = new h4.c();
            try {
                cVar = new p4.d().f((String) message.obj);
            } catch (JSONException e9) {
                e9.printStackTrace();
            }
            Log.i("StartUp70Activity", "onResponse 激活平台：" + cVar.toString());
            if (cVar.a() >= 0 && StartUp70Activity.this.I.g0() != cVar.a()) {
                StartUp70Activity.this.I.L1(cVar.a());
            }
            if (cVar.b() >= 0 && StartUp70Activity.this.I.h0() != cVar.b()) {
                StartUp70Activity.this.I.M1(cVar.b());
                StartUp70Activity.this.I.B1("");
                StartUp70Activity.this.I.I0(-1);
            }
            StartUp70Activity.this.D0();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4522c;

        c(t3.c cVar, int i7, int i8) {
            this.f4520a = cVar;
            this.f4521b = i7;
            this.f4522c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUp70Activity.this.L.g(t4.m.a(this.f4520a, this.f4521b, this.f4522c));
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4525b;

        d(t3.c cVar, int i7) {
            this.f4524a = cVar;
            this.f4525b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            StartUp70Activity.this.L.g(t4.m.e(this.f4524a, this.f4525b));
        }
    }

    class e implements Handler.Callback {
        e() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case -9:
                    com.hy.syma.usb.b bVar = (com.hy.syma.usb.b) message.obj;
                    if (bVar.a() == 2) {
                        StartUp70Activity.this.C0("接收到" + bVar.toString());
                    }
                    break;
                case -8:
                    com.hy.syma.usb.g gVar = (com.hy.syma.usb.g) message.obj;
                    StartUp70Activity.this.C0("接收到 心跳" + gVar.toString());
                    break;
                case -7:
                    StartUp70Activity.this.C0("USB设备状态刷新：" + ((String) message.obj));
                    break;
                case -6:
                    StartUp70Activity.this.C0("USB设备成功连接");
                    break;
                case -5:
                    StartUp70Activity.this.C0("USB设备型号不匹配");
                    break;
                case FontsContractCompat.FontRequestCallback.FAIL_REASON_SECURITY_VIOLATION /* -4 */:
                    StartUp70Activity.this.C0("权限获取异常");
                    break;
                case -3:
                    StartUp70Activity.this.C0("USB设备断开连接");
                    break;
                case -2:
                    StartUp70Activity.this.C0("USB设备未连接");
                    break;
            }
            return true;
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4528a;

        static {
            int[] iArr = new int[t3.c.values().length];
            f4528a = iArr;
            try {
                iArr[t3.c.SYS_PARAM_GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4528a[t3.c.CMD_GET_DEVICEID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4528a[t3.c.CMD_GET_VIDEO_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4528a[t3.c.SWITCH_5G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4528a[t3.c.MAX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    class g implements View.OnLongClickListener {
        g() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            Intent intent = new Intent(StartUp70Activity.this, (Class<?>) SystemLogActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("file_path", t4.f.p(StartUp70Activity.this).q());
            intent.putExtras(bundle);
            StartUp70Activity.this.startActivity(intent);
            return true;
        }
    }

    class h implements b1.a {
        h() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.cancel_tv) {
                b1Var.dismiss();
            } else {
                if (i7 != R.id.submit_tv) {
                    return;
                }
                StartUp70Activity.this.I.k1(4);
                b1Var.dismiss();
                StartUp70Activity.this.startActivity(new Intent(StartUp70Activity.this, (Class<?>) GetGiftActivity.class));
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("StartUp70Activity", "parent：" + StartUp70Activity.this.getApplication().getFilesDir());
            SDLActivity.setNetType(StartUp70Activity.this.I.b0(), StartUp70Activity.this.I.c0());
        }
    }

    class j implements DialogInterface.OnClickListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            StartUp70Activity.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    class k implements DialogInterface.OnClickListener {
        k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            dialogInterface.dismiss();
        }
    }

    class l implements b1.a {
        l() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            com.hy.syma.helper.i iVar = StartUp70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class m implements b1.a {
        m() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                StartUp70Activity.this.I.z1(false);
                StartUp70Activity.this.I.d2("");
                StartUp70Activity.this.I.G1(true);
                StartUp70Activity.this.f4512y.setVisibility(8);
                StartUp70Activity.this.f4513z.setText("");
                StartUp70Activity.this.I.c2("");
            }
            com.hy.syma.helper.i iVar = StartUp70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class n implements i.a {

        class a implements Callback {

            /* JADX INFO: renamed from: com.hy.syma.activity.StartUp70Activity$n$a$a, reason: collision with other inner class name */
            class RunnableC0038a implements Runnable {
                RunnableC0038a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    StartUp70Activity.this.f4513z.setText("");
                }
            }

            a() {
            }

            @Override // retrofit2.Callback
            public void onFailure(Call call, Throwable th) {
                StartUp70Activity.this.f4479e0.sendMessage(StartUp70Activity.this.f4479e0.obtainMessage(16, "register:" + th.toString() + "\n" + call.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call call, Response response) {
                Log.w("jsonObject:", "response.isSuccessful():" + response.isSuccessful());
                if (!response.isSuccessful()) {
                    StartUp70Activity.this.f4479e0.sendMessage(StartUp70Activity.this.f4479e0.obtainMessage(16, response.toString()));
                    return;
                }
                try {
                    try {
                        if ("Success".equals(new JSONObject(new String(((ResponseBody) response.body()).bytes())).optString(NotificationCompat.CATEGORY_MESSAGE))) {
                            StartUp70Activity.this.I.c2("");
                            StartUp70Activity.this.I.d2("");
                            StartUp70Activity.this.I.z1(false);
                            StartUp70Activity.this.I.G1(true);
                            StartUp70Activity.this.f4479e0.post(new RunnableC0038a());
                        }
                    } catch (JSONException e8) {
                        throw new RuntimeException(e8);
                    }
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
        }

        n() {
        }

        @Override // d4.i.a
        public void a() {
            RequestBody requestBodyCreate;
            try {
                requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new p4.f().f(new h4.b("12345678"), new h4.d(StartUp70Activity.this.I.r0(), StartUp70Activity.this.I.s0(), StartUp70Activity.this.I.P())));
            } catch (JSONException e8) {
                e8.printStackTrace();
                requestBodyCreate = null;
            }
            ((UserInfoService) WebRetrofitManager.getInstance().getRetrofit().create(UserInfoService.class)).deregister(requestBodyCreate).enqueue(new a());
        }
    }

    public StartUp70Activity() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getPath());
        sb.append("/");
        sb.append("SYMA");
        this.U = sb.toString();
        this.V = false;
        this.W = 3;
        this.Y = false;
        this.Z = false;
        this.f4471a0 = false;
        this.f4473b0 = false;
        this.f4479e0 = new b();
    }

    private void A0(LocationManager locationManager) {
        if (locationManager.isProviderEnabled("gps")) {
            return;
        }
        t4.d0.e(this, R.string.open_gps);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.open_gps);
        builder.setMessage(R.string.open_gps_tips);
        builder.setPositiveButton(R.string.setting, new j());
        builder.setNegativeButton(R.string.cancel, new k());
        builder.show();
    }

    private void B0() {
        String strF0 = this.I.f0();
        if (strF0.length() > 0) {
            t4.r.a(this, this.f4479e0, 17, 16);
            return;
        }
        Log.w("StartUp70Activity", "appActivate null:" + strF0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(String str) {
        Log.i("StartUp70Activity", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        if (this.I.b() <= 0 && this.I.W().length() > 0 && !this.I.w().isEmpty() && this.I.g0() >= 0) {
            t4.r.b(this, this.f4479e0, 19, 16);
            return;
        }
        Log.w("StartUp70Activity", "appActivate :" + this.I.b() + " " + this.I.W().length() + " " + this.I.w().isEmpty() + " " + this.I.g0());
    }

    private void E0() {
        if (this.I.b() > 0) {
            t4.r.c(this, this.f4479e0, 25, 16);
        }
    }

    private void F0(View view) {
        this.f4498o = (ImageView) view.findViewById(R.id.read_select_img);
        this.f4500p = (TextView) view.findViewById(R.id.read_select_tv);
        this.f4502q = (TextView) view.findViewById(R.id.user_terms_tv);
        this.f4504r = (ImageView) view.findViewById(R.id.gift_img);
        this.f4506s = (RecyclerView) view.findViewById(R.id.area_recyclerView);
        this.f4507t = (ConstraintLayout) view.findViewById(R.id.init_5g_layout);
        this.f4508u = (ConstraintLayout) view.findViewById(R.id.main_layout);
        this.f4509v = (TextView) view.findViewById(R.id.log_tv);
        this.f4510w = (ScrollView) view.findViewById(R.id.log_sv);
        this.f4511x = (ConstraintLayout) view.findViewById(R.id.user_layout);
        this.f4512y = (ConstraintLayout) view.findViewById(R.id.cancel_account_layout);
        this.f4513z = (TextView) view.findViewById(R.id.user_name_tv);
        this.f4483g0 = view.findViewById(R.id.start);
        this.f4485h0 = view.findViewById(R.id.help);
        this.f4487i0 = view.findViewById(R.id.folder_img);
        this.f4489j0 = view.findViewById(R.id.my_img);
        this.f4491k0 = view.findViewById(R.id.user_layout);
        this.f4493l0 = view.findViewById(R.id.privacy_layout);
        this.f4495m0 = view.findViewById(R.id.safe_layout);
        this.f4497n0 = view.findViewById(R.id.gift_img);
        this.f4499o0 = view.findViewById(R.id.support_layout);
        this.f4501p0 = view.findViewById(R.id.cancel_account_layout);
        this.f4503q0 = view.findViewById(R.id.user_img);
        this.f4505r0 = view.findViewById(R.id.user_name_tv);
        this.f4483g0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5187a.J0(view2);
            }
        });
        this.f4485h0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5234a.K0(view2);
            }
        });
        this.f4487i0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5249a.N0(view2);
            }
        });
        this.f4489j0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5294a.O0(view2);
            }
        });
        this.f4491k0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5309a.P0(view2);
            }
        });
        this.f4493l0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5325a.Q0(view2);
            }
        });
        this.f4495m0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5339a.R0(view2);
            }
        });
        this.f4497n0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5140a.S0(view2);
            }
        });
        this.f4499o0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5155a.T0(view2);
            }
        });
        this.f4501p0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5171a.U0(view2);
            }
        });
        this.f4503q0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5203a.L0(view2);
            }
        });
        this.f4505r0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5219a.M0(view2);
            }
        });
    }

    private void H0() {
        HandlerThread handlerThread = new HandlerThread("HeadPresenter.AccessoryHandlerThread");
        handlerThread.start();
        this.f4481f0 = new Handler(handlerThread.getLooper(), new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        this.f4506s.setLayoutManager(new LinearLayoutManager(this));
        this.f4506s.setHasFixedSize(true);
        this.f4506s.setNestedScrollingEnabled(false);
        this.f4506s.setAdapter(this.H);
    }

    private void W0() {
        new Thread(new i()).start();
    }

    private void Y0(boolean z7) {
        if (!z7) {
            if (this.A.isVisible()) {
                this.A.dismiss();
            }
        } else {
            this.A.l(new n());
            if (this.A.isVisible()) {
                return;
            }
            this.A.show(getSupportFragmentManager(), d4.i.class.getSimpleName());
        }
    }

    private void Z0(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new d(cVar, i7)));
    }

    private void a1(t3.c cVar, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new c(cVar, i7, i8)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void U0(View view) {
        switch (view.getId()) {
            case R.id.cancel_account_layout /* 2131296450 */:
                Y0(true);
                break;
            case R.id.explain_5g_tv /* 2131296652 */:
                startActivity(new Intent(this, (Class<?>) Explain5GActivity.class));
                break;
            case R.id.folder_img /* 2131296701 */:
                startActivity(new Intent(this, (Class<?>) FolderActivity.class));
                break;
            case R.id.gift_img /* 2131296725 */:
                startActivity(new Intent(this, (Class<?>) GetGiftActivity.class));
                break;
            case R.id.help /* 2131296780 */:
                startActivity(new Intent(this, (Class<?>) SettingNewActivity.class));
                break;
            case R.id.init_5g_layout /* 2131296864 */:
                return;
            case R.id.my_img /* 2131297215 */:
                this.f4511x.setVisibility(0);
                break;
            case R.id.privacy_layout /* 2131297307 */:
                d4.b1.e(this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new l()).h(Html.fromHtml(getString(R.string.policy_privacy_text), 63), R.id.content_tv).h(getString(R.string.policy_privacy_title), R.id.title_tv).i();
                break;
            case R.id.start /* 2131297602 */:
                if (!this.f4471a0) {
                    startActivity(new Intent(this, (Class<?>) Main70Activity.class));
                }
                break;
            case R.id.support_layout /* 2131297629 */:
                startActivity(new Intent(this, (Class<?>) SupportActivity.class));
                break;
            case R.id.user_img /* 2131297815 */:
                if (!this.I.y0()) {
                    startActivity(new Intent(this, (Class<?>) LoginActivity.class));
                } else {
                    d4.b1.e(this, R.layout.dialog_choice, new int[]{R.id.submit_tv, R.id.cancel_tv}).f(new m()).h(getString(R.string.logout_tips), R.id.content_tv).h(getString(R.string.tips), R.id.title_tv).i();
                }
                break;
            case R.id.user_layout /* 2131297816 */:
                this.f4511x.setVisibility(8);
                break;
            case R.id.user_name_tv /* 2131297818 */:
                if (!this.I.y0()) {
                    startActivity(new Intent(this, (Class<?>) LoginActivity.class));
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

    public void G0() {
        startActivity(new Intent(this, (Class<?>) StartUpActivity.class));
        finish();
    }

    @Override // j4.b
    public void J(int i7) {
    }

    @Override // r4.d
    public void S(com.hy.syma.model.g gVar) {
        int i7 = f.f4528a[t3.c.values()[gVar.a()].ordinal()];
        if (i7 == 1) {
            this.W = 0;
            this.G = SettingHelper.O(this).h();
            this.f4479e0.sendEmptyMessage(1);
            com.hy.syma.model.b bVar = this.G;
            if ((bVar != null && bVar.h() == 4 && this.G.e() >= 10205.0f) || this.G.h() == 6 || this.G.h() == 7 || this.G.h() == 9) {
                a1(t3.c.CMD_GET_DEVICEID, -1, -1);
            }
            if ("HS790".equals(this.I.y())) {
                return;
            }
            runOnUiThread(new a());
            return;
        }
        if (i7 == 2) {
            Log.i("StartUp70Activity", "CMD_GET_DEVICEID:" + gVar.b());
            try {
                this.I.b1(new JSONObject(gVar.b()).getString("deviceID"));
                return;
            } catch (JSONException e8) {
                e8.printStackTrace();
                return;
            }
        }
        if (i7 != 3) {
            if (i7 == 4) {
                this.f4479e0.sendEmptyMessage(2);
                return;
            } else {
                if (i7 != 5) {
                    return;
                }
                Log.w("StartUp70Activity", "MAX");
                this.f4479e0.sendEmptyMessage(8);
                return;
            }
        }
        try {
            if (new JSONObject(gVar.b()).optInt("recording") == 1) {
                this.E.setVideo(1);
                V0();
            }
        } catch (JSONException e9) {
            e9.printStackTrace();
        }
    }

    public void V0() {
        this.F.J(this.E);
    }

    public void X0() {
        if (this.I.v0()) {
            this.f4498o.setSelected(true);
            this.f4498o.setImageResource(R$drawable.gouxuan_pre);
        } else {
            this.f4498o.setSelected(false);
            this.f4498o.setImageResource(R$drawable.gouxuan);
        }
    }

    @Override // f3.a
    public void a(View view, int i7) {
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
        int i8 = Integer.parseInt(this.M[i7][2]);
        if (i8 <= 0) {
            t4.d0.e(this, R.string.set_5g_fail);
            return;
        }
        a1(t3.c.SWITCH_5G, Integer.parseInt(this.M[i7][0], 16), i8);
        this.J = i7;
        this.H.d(i7);
        this.H.notifyDataSetChanged();
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (this.f4473b0) {
            return;
        }
        this.f4473b0 = true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.f4475c0.w(HyApplication.g());
        b4.a.n().G();
        HyApplication.h().e();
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
        if (i7 == 5) {
            if (!"HS790".equals(this.I.y())) {
                this.I.d1("LG");
                return;
            } else {
                this.I.d1("LG");
                HyApplication.h().d();
                return;
            }
        }
        if ((i7 == 0 || i7 == 1) && !this.L.b()) {
            this.I.c1("N/A");
            this.I.e1("");
            this.I.f2("");
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i("StartUp70Activity", "onCreate");
        setContentView(R.layout.activity_new_start_up);
        F0(getWindow().getDecorView());
        t4.f.p(this);
        this.R = com.hy.syma.helper.f.b(this);
        SDLActivity.setMgaResultInterface(this);
        HyApplication.h().r();
        this.L = r4.c.a(this);
        A0((LocationManager) getSystemService("location"));
        this.F = b4.a.n();
        this.E = new FlySendInfo();
        V0();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        SettingHelper settingHelperO = SettingHelper.O(this);
        this.I = settingHelperO;
        settingHelperO.X1(false);
        this.K = v4.a.b(this);
        W0();
        this.f4477d0 = com.hy.syma.helper.l.h(this);
        this.X = (WifiManager) getApplicationContext().getSystemService("wifi");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.f4477d0.m(), this.f4477d0.i(), 4);
        } else {
            registerReceiver(this.f4477d0.m(), this.f4477d0.i());
        }
        X0();
        B0();
        E0();
        this.f4508u.setOnLongClickListener(new g());
        H0();
        this.f4475c0 = com.hy.syma.usb.a.e0();
        Locale localeForLanguageTag = Locale.forLanguageTag(this.I.Q());
        if (!localeForLanguageTag.equals(Locale.SIMPLIFIED_CHINESE) && !localeForLanguageTag.equals(Locale.TRADITIONAL_CHINESE)) {
            localeForLanguageTag.equals(Locale.CHINESE);
        }
        this.C = false;
        int iH = this.I.H();
        if (!this.C || iH >= 10) {
            this.f4504r.setVisibility(8);
        } else {
            this.I.l1(iH + 1);
            this.f4504r.setVisibility(0);
            this.f4504r.startAnimation(t4.a.d(this).g());
        }
        int iG = this.I.G();
        Log.i("StartUp70Activity", "LanguageWrapper showGift: " + this.C + " giftSmallCount:" + iH + " giftBigCount:" + iG + " " + localeForLanguageTag);
        if (!this.C || iG >= 3) {
            return;
        }
        this.I.k1(iG + 1);
        d4.b1.e(this, R.layout.dialog_gift, new int[]{R.id.submit_tv, R.id.cancel_tv}).f(new h()).i();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f4477d0.m());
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
        this.L.n(this);
        this.F.p();
        this.Z = false;
        this.f4473b0 = false;
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f4475c0.q0(this.f4481f0);
        this.L.f(this);
        this.F.s(this);
        this.Z = true;
        this.f4471a0 = false;
        this.f4473b0 = false;
        Z0(t3.c.CMD_GET_VIDEO_STATUS, 0);
        if (this.I.y0()) {
            this.f4513z.setText(this.I.r0());
            this.f4512y.setVisibility(0);
        }
        if (HyApplication.f3367l) {
            if (this.mPro == null) {
                this.mPro = lxSigPro.getLogicInstance();
            }
            this.mPro.SetDevId();
            lgPro lgpro = this.mPro;
            lgpro.Interface = this;
            lgpro.Connect("172.16.11.1");
            if (this.mPro.CntState() == 5 || this.L.b()) {
                return;
            }
            this.I.c1("N/A");
            this.I.e1("");
            this.I.f2("");
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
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
