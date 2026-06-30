package com.hy.syma.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.activity.recorder.FlyRecorderPlayActivity;
import com.hy.syma.helper.SettingHelper;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlyRecorderNewActivity extends BaseActivity implements i4.g {
    private SettingHelper B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f3498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f3499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f3500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f3501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f3502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConstraintLayout f3503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f3504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f3505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f3506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f3507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f3508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f3509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f3510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f3511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private o3.d f3512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f3513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private v3.a f3514t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3495a = "FlyRecorderActivity";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3496b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3497c = "http://maps.google.cn/maps/api/geocode/json?latlng={0},{1}&sensor=true&language=";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3515u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3516v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f3517w = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f3518x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f3519y = 0.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f3520z = 0;
    private int A = 0;
    private int C = -1;
    private Handler D = new a();
    Runnable E = new b();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            FlyRecorderNewActivity.this.f3505k.setText(FlyRecorderNewActivity.this.f3515u + "");
            FlyRecorderNewActivity.this.f3506l.setText(FlyRecorderNewActivity.this.f3516v + "min");
            FlyRecorderNewActivity.this.f3507m.setText(t4.z.c(FlyRecorderNewActivity.this.C, FlyRecorderNewActivity.this.f3517w));
            FlyRecorderNewActivity.this.f3508n.setText(t4.z.c(FlyRecorderNewActivity.this.C, FlyRecorderNewActivity.this.f3518x));
            FlyRecorderNewActivity.this.f3509o.setText(t4.z.d(FlyRecorderNewActivity.this.C, FlyRecorderNewActivity.this.f3519y));
            FlyRecorderNewActivity.this.f3510p.setText(FlyRecorderNewActivity.this.f3520z + "");
            FlyRecorderNewActivity.this.f3511q.setText(FlyRecorderNewActivity.this.A + "");
            FlyRecorderNewActivity.this.s0();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FlyRecorderNewActivity.this.q0(true);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.iv_back /* 2131296894 */:
                    FlyRecorderNewActivity.this.onBackPressed();
                    break;
                case R.id.iv_delete /* 2131296898 */:
                    FlyRecorderNewActivity.this.f3512r.a();
                    FlyRecorderNewActivity.this.r0();
                    FlyRecorderNewActivity.this.f3502h.setSelected(false);
                    break;
                case R.id.iv_select /* 2131296921 */:
                case R.id.tv_select_all /* 2131297759 */:
                    if (FlyRecorderNewActivity.this.f3512r != null) {
                        if (FlyRecorderNewActivity.this.f3502h.isSelected()) {
                            FlyRecorderNewActivity.this.f3512r.f(false);
                            FlyRecorderNewActivity.this.f3502h.setSelected(false);
                        } else {
                            FlyRecorderNewActivity.this.f3512r.f(true);
                            FlyRecorderNewActivity.this.f3502h.setSelected(true);
                        }
                        FlyRecorderNewActivity.this.f3512r.notifyDataSetChanged();
                    }
                    break;
            }
            com.hy.syma.helper.i iVar = FlyRecorderNewActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
        }
    }

    private void o0(View view) {
        this.f3498d = (RecyclerView) view.findViewById(R.id.fly_recorder_rv);
        this.f3499e = (ImageView) view.findViewById(R.id.iv_back);
        this.f3500f = (TextView) view.findViewById(R.id.title);
        this.f3501g = (TextView) view.findViewById(R.id.tv_select_all);
        this.f3502h = (ImageView) view.findViewById(R.id.iv_select);
        this.f3503i = (ConstraintLayout) view.findViewById(R.id.delete_layout);
        this.f3504j = (ImageView) view.findViewById(R.id.iv_delete);
        this.f3505k = (TextView) view.findViewById(R.id.tv_location_count);
        this.f3506l = (TextView) view.findViewById(R.id.tv_time_count);
        this.f3507m = (TextView) view.findViewById(R.id.tv_distance_count);
        this.f3508n = (TextView) view.findViewById(R.id.tv_altitude_max);
        this.f3509o = (TextView) view.findViewById(R.id.tv_speed_max);
        this.f3510p = (TextView) view.findViewById(R.id.tv_photo_count);
        this.f3511q = (TextView) view.findViewById(R.id.tv_video_count);
    }

    private void p0() {
        c cVar = new c();
        this.f3499e.setOnClickListener(cVar);
        this.f3501g.setOnClickListener(cVar);
        this.f3502h.setOnClickListener(cVar);
        this.f3504j.setOnClickListener(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(boolean z7) {
        if (this.f3513s == null) {
            this.f3513s = this.f3514t.e();
        }
        List list = this.f3513s;
        if (list == null) {
            return;
        }
        this.f3515u = list.size();
        for (int i7 = 0; i7 < this.f3513s.size(); i7++) {
            v3.b bVar = (v3.b) this.f3513s.get(i7);
            String strJ = bVar.j();
            if (strJ != null && !strJ.isEmpty()) {
                String str = strJ.split(":")[0];
                if (Integer.parseInt(str) > 0) {
                    this.f3516v += Integer.parseInt(str);
                }
            }
            this.f3517w += bVar.c();
            if (bVar.a() > this.f3518x) {
                this.f3518x = bVar.a();
            }
            if (bVar.h() > this.f3519y) {
                this.f3519y = bVar.h();
            }
            this.f3520z += bVar.g();
            this.A += bVar.k();
        }
        this.D.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0() {
        this.f3513s = this.f3512r.b();
        for (int i7 = 0; i7 < this.f3513s.size(); i7++) {
            v3.b bVar = (v3.b) this.f3513s.get(i7);
            String strJ = bVar.j();
            if (strJ != null && !strJ.isEmpty() && Integer.parseInt(strJ) > 0) {
                this.f3516v += Integer.parseInt(strJ);
            }
            this.f3517w += bVar.c();
            if (bVar.a() > this.f3518x) {
                this.f3518x = bVar.a();
            }
            if (bVar.h() > this.f3519y) {
                this.f3519y = bVar.h();
            }
            this.f3520z += bVar.g();
            this.A += bVar.k();
        }
        this.f3505k.setText(this.f3515u + "");
        this.f3506l.setText(this.f3516v + "min");
        this.f3507m.setText(t4.z.c(this.C, this.f3517w));
        this.f3508n.setText(t4.z.c(this.C, this.f3518x));
        this.f3509o.setText(t4.z.d(this.C, this.f3519y));
        this.f3510p.setText(this.f3520z + "");
        this.f3511q.setText(this.A + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        o3.d dVar = new o3.d(this.C, this.f3513s, this.f3514t, false);
        this.f3512r = dVar;
        dVar.d(this);
        this.f3498d.setAdapter(this.f3512r);
    }

    @Override // i4.g
    public void a(View view, int i7) {
        if (SettingHelper.O(this).y().equals("LG")) {
            return;
        }
        v3.b bVar = (v3.b) this.f3512r.b().get(i7);
        Log.i("FlyRecorderActivity", "flyRecorderInfo.getGpx():" + bVar.d());
        if (bVar.d() == null || bVar.d().isEmpty() || !new File(bVar.d()).exists()) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FlyRecorderPlayActivity.class);
        intent.putExtra("path", bVar.d());
        startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_fly_recorder_new);
        o0(getWindow().getDecorView());
        this.f3514t = v3.a.c(this);
        this.f3498d.setLayoutManager(new LinearLayoutManager(this));
        this.f3498d.setHasFixedSize(true);
        this.f3498d.setNestedScrollingEnabled(false);
        SettingHelper settingHelperO = SettingHelper.O(this);
        this.B = settingHelperO;
        this.C = settingHelperO.p0();
        new Thread(this.E).start();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        p0();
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
        q0(false);
    }

    @Override // i4.g
    public void v(int i7) {
        this.f3512r.c(i7);
        this.f3512r.notifyDataSetChanged();
    }
}
