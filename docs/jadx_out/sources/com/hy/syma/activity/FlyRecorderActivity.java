package com.hy.syma.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import java.text.DecimalFormat;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public class FlyRecorderActivity extends BaseActivity implements f3.a {
    private View B;
    private View C;
    private View D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f3470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f3471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f3472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f3473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f3474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f3475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f3476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f3477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f3478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o3.c f3479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f3480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v3.a f3481o;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SettingHelper f3489w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3467a = "FlyRecorderActivity";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3468b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3469c = "http://maps.google.cn/maps/api/geocode/json?latlng={0},{1}&sensor=true&language=";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3482p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3483q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f3484r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f3485s = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f3486t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3487u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3488v = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    DecimalFormat f3490x = new DecimalFormat("0.00");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f3491y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Handler f3492z = new a();
    Runnable A = new b();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            String str;
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            FlyRecorderActivity.this.f3472f.setText(FlyRecorderActivity.this.f3482p + "");
            FlyRecorderActivity.this.f3473g.setText(FlyRecorderActivity.this.f3483q + "min");
            TextView textView = FlyRecorderActivity.this.f3474h;
            if (FlyRecorderActivity.this.f3491y) {
                sb = new StringBuilder();
                FlyRecorderActivity flyRecorderActivity = FlyRecorderActivity.this;
                sb.append(flyRecorderActivity.f3490x.format(((double) flyRecorderActivity.f3484r) * 3.2808399200439453d));
                sb.append("ft");
            } else {
                sb = new StringBuilder();
                sb.append(FlyRecorderActivity.this.f3484r);
                sb.append("m");
            }
            textView.setText(sb.toString());
            TextView textView2 = FlyRecorderActivity.this.f3475i;
            if (FlyRecorderActivity.this.f3491y) {
                sb2 = new StringBuilder();
                FlyRecorderActivity flyRecorderActivity2 = FlyRecorderActivity.this;
                sb2.append(flyRecorderActivity2.f3490x.format(((double) flyRecorderActivity2.f3485s) * 3.2808399200439453d));
                sb2.append("ft");
            } else {
                sb2 = new StringBuilder();
                sb2.append(FlyRecorderActivity.this.f3485s);
                sb2.append("m");
            }
            textView2.setText(sb2.toString());
            TextView textView3 = FlyRecorderActivity.this.f3476j;
            if (FlyRecorderActivity.this.f3491y) {
                sb3 = new StringBuilder();
                FlyRecorderActivity flyRecorderActivity3 = FlyRecorderActivity.this;
                sb3.append(flyRecorderActivity3.f3490x.format(((double) flyRecorderActivity3.f3486t) * 3.2808399200439453d));
                str = "ft/s";
            } else {
                sb3 = new StringBuilder();
                sb3.append(FlyRecorderActivity.this.f3486t);
                str = "m/s";
            }
            sb3.append(str);
            textView3.setText(sb3.toString());
            FlyRecorderActivity.this.f3477k.setText(FlyRecorderActivity.this.f3487u + "");
            FlyRecorderActivity.this.f3478l.setText(FlyRecorderActivity.this.f3488v + "");
            FlyRecorderActivity.this.t0();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FlyRecorderActivity.this.o0(true);
        }
    }

    private void n0(View view) {
        this.f3470d = (RecyclerView) view.findViewById(R.id.fly_recorder_rv);
        this.f3471e = (ImageView) view.findViewById(R.id.iv_select);
        this.f3472f = (TextView) view.findViewById(R.id.tv_location_count);
        this.f3473g = (TextView) view.findViewById(R.id.tv_time_count);
        this.f3474h = (TextView) view.findViewById(R.id.tv_distance_count);
        this.f3475i = (TextView) view.findViewById(R.id.tv_altitude_max);
        this.f3476j = (TextView) view.findViewById(R.id.tv_speed_max);
        this.f3477k = (TextView) view.findViewById(R.id.tv_photo_count);
        this.f3478l = (TextView) view.findViewById(R.id.tv_video_count);
        this.B = view.findViewById(R.id.iv_back);
        this.C = view.findViewById(R.id.iv_select);
        this.D = view.findViewById(R.id.iv_delete);
        this.B.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4975a.p0(view2);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4991a.q0(view2);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5007a.r0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(boolean z7) {
        new OkHttpClient();
        if (this.f3480n == null) {
            this.f3480n = this.f3481o.e();
        }
        this.f3482p = this.f3480n.size();
        this.f3483q = 0;
        this.f3484r = 0.0f;
        this.f3487u = 0;
        this.f3488v = 0;
        for (int i7 = 0; i7 < this.f3480n.size(); i7++) {
            v3.b bVar = (v3.b) this.f3480n.get(i7);
            String strJ = bVar.j();
            if (strJ != null && !strJ.isEmpty()) {
                String str = strJ.split(":")[0];
                if (Integer.parseInt(str) > 0) {
                    this.f3483q += Integer.parseInt(str);
                }
            }
            this.f3484r += bVar.c();
            if (bVar.a() > this.f3485s) {
                this.f3485s = bVar.a();
            }
            if (bVar.h() > this.f3486t) {
                this.f3486t = bVar.h();
            }
            this.f3487u += bVar.g();
            this.f3488v += bVar.k();
        }
        this.f3492z.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void r0(View view) {
        int id = view.getId();
        if (id == R.id.iv_back) {
            onBackPressed();
        } else if (id == R.id.iv_delete) {
            this.f3479m.a();
            s0();
        } else if (id == R.id.iv_select && this.f3479m != null) {
            if (this.f3471e.isSelected()) {
                this.f3479m.h(false);
                this.f3471e.setSelected(false);
            } else {
                this.f3479m.h(true);
                this.f3471e.setSelected(true);
            }
            this.f3479m.notifyDataSetChanged();
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    private void s0() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String str;
        this.f3480n = this.f3479m.b();
        this.f3483q = 0;
        this.f3484r = 0.0f;
        this.f3487u = 0;
        this.f3488v = 0;
        for (int i7 = 0; i7 < this.f3480n.size(); i7++) {
            v3.b bVar = (v3.b) this.f3480n.get(i7);
            String strJ = bVar.j();
            if (strJ != null && !strJ.isEmpty() && Integer.parseInt(strJ) > 0) {
                this.f3483q += Integer.parseInt(strJ);
            }
            this.f3484r += bVar.c();
            if (bVar.a() > this.f3485s) {
                this.f3485s = bVar.a();
            }
            if (bVar.h() > this.f3486t) {
                this.f3486t = bVar.h();
            }
            this.f3487u += bVar.g();
            this.f3488v += bVar.k();
        }
        this.f3472f.setText(this.f3482p + "");
        this.f3473g.setText(this.f3483q + "min");
        TextView textView = this.f3474h;
        if (this.f3491y) {
            sb = new StringBuilder();
            sb.append(this.f3490x.format(((double) this.f3484r) * 3.2808399200439453d));
            sb.append("ft");
        } else {
            sb = new StringBuilder();
            sb.append(this.f3484r);
            sb.append("m");
        }
        textView.setText(sb.toString());
        TextView textView2 = this.f3475i;
        if (this.f3491y) {
            sb2 = new StringBuilder();
            sb2.append(this.f3490x.format(((double) this.f3485s) * 3.2808399200439453d));
            sb2.append("ft");
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f3485s);
            sb2.append("m");
        }
        textView2.setText(sb2.toString());
        TextView textView3 = this.f3476j;
        if (this.f3491y) {
            sb3 = new StringBuilder();
            sb3.append(this.f3490x.format(((double) this.f3486t) * 3.2808399200439453d));
            str = "ft/s";
        } else {
            sb3 = new StringBuilder();
            sb3.append(this.f3486t);
            str = "m/s";
        }
        sb3.append(str);
        textView3.setText(sb3.toString());
        this.f3477k.setText(this.f3487u + "");
        this.f3478l.setText(this.f3488v + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        o3.c cVar = new o3.c(this.f3480n, this.f3481o, this.f3491y);
        this.f3479m = cVar;
        cVar.f(this);
        this.f3470d.setAdapter(this.f3479m);
        this.f3470d.setBackgroundColor(getResources().getColor(this.f3480n.size() % 2 == 0 ? R.color.low_gray : R.color.low_black));
    }

    @Override // f3.a
    public void a(View view, int i7) {
        this.f3479m.e(i7);
        this.f3479m.notifyDataSetChanged();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_fly_recorder);
        n0(getWindow().getDecorView());
        this.f3489w = SettingHelper.O(this);
        this.f3481o = v3.a.c(this);
        this.f3470d.setLayoutManager(new LinearLayoutManager(this));
        this.f3470d.setHasFixedSize(true);
        this.f3470d.setNestedScrollingEnabled(false);
        new Thread(this.A).start();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        this.f3491y = this.f3489w.p0() == 0;
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        o0(false);
    }
}
