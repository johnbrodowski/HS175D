package com.hy.syma.activity.recorder;

import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.helper.k;
import f4.f;
import java.util.List;
import k4.g;
import t4.c0;
import t4.s;
import t4.z;

/* JADX INFO: loaded from: classes.dex */
public class FlyRecorderPlayActivity extends BaseActivity {
    private ConstraintLayout A;
    private ConstraintLayout B;
    private String C;
    private List D;
    private Thread H;
    private g4.b J;
    private g K;
    private View O;
    private View P;
    private View Q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f5258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f5259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f5260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f5261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f5262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f5263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f5264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f5265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f5266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f5267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f5268o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f5269p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f5270q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f5271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f5272s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f5273t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConstraintLayout f5274u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SeekBar f5275v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f5276w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f5277x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ConstraintLayout f5278y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f5279z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5254a = "FlyRecorderPlayActivity";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5255b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5256c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5257d = 3;
    private int E = 0;
    private boolean F = true;
    private Object G = new Object();
    private int I = 1;
    private int L = 0;
    private Handler M = new b();
    Runnable N = new c();

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i7, boolean z7) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.i("FlyRecorderPlayActivity", "onStopTrackingTouch");
            FlyRecorderPlayActivity.this.D0((int) ((seekBar.getProgress() * FlyRecorderPlayActivity.this.D.size()) / 100.0f));
            Log.i("FlyRecorderPlayActivity", "onStopTrackingTouch END");
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                FlyRecorderPlayActivity.this.f5276w.setSelected(FlyRecorderPlayActivity.this.F);
                FlyRecorderPlayActivity.this.f5276w.setImageResource(R$drawable.btn_play);
                return;
            }
            if (i7 != 2) {
                if (i7 != 3) {
                    return;
                }
                Point point = (Point) message.obj;
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) FlyRecorderPlayActivity.this.f5279z.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = point.y - (FlyRecorderPlayActivity.this.f5279z.getHeight() / 2);
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = point.x - (FlyRecorderPlayActivity.this.f5279z.getWidth() / 2);
                FlyRecorderPlayActivity.this.f5279z.setLayoutParams(layoutParams);
                FlyRecorderPlayActivity.this.f5279z.setRotation(FlyRecorderPlayActivity.this.J.z());
                FlyRecorderPlayActivity.this.f5279z.bringToFront();
                return;
            }
            FlyRecorderPlayActivity.this.f5275v.setProgress((int) ((FlyRecorderPlayActivity.this.E * 100.0f) / FlyRecorderPlayActivity.this.D.size()));
            FlyRecorderPlayActivity flyRecorderPlayActivity = FlyRecorderPlayActivity.this;
            flyRecorderPlayActivity.J = (g4.b) flyRecorderPlayActivity.D.get(FlyRecorderPlayActivity.this.E);
            int iF = FlyRecorderPlayActivity.this.J.f();
            if (iF == 1) {
                FlyRecorderPlayActivity.this.f5259f.setText(R.string.in_gohome);
            } else if (iF == 2) {
                FlyRecorderPlayActivity.this.f5259f.setText(R.string.follow);
            } else if (iF == 3) {
                FlyRecorderPlayActivity.this.f5259f.setText(R.string.round);
            } else if (iF != 4) {
                FlyRecorderPlayActivity.this.f5259f.setText(R.string.gps_model);
            } else {
                FlyRecorderPlayActivity.this.f5259f.setText(R.string.way);
            }
            FlyRecorderPlayActivity.this.f5261h.setText(FlyRecorderPlayActivity.this.J.h() + "");
            if (FlyRecorderPlayActivity.this.J.g() == 1) {
                FlyRecorderPlayActivity.this.f5260g.setImageResource(R$drawable.weixing1);
            } else {
                FlyRecorderPlayActivity.this.f5260g.setImageResource(R$drawable.weixing);
            }
            String str = FlyRecorderPlayActivity.this.J.d() + "v";
            if (FlyRecorderPlayActivity.this.J.m() > 0) {
                str = str + "(" + FlyRecorderPlayActivity.this.getResources().getString(R.string.bat_low_tips) + ")";
                FlyRecorderPlayActivity.this.f5262i.setImageResource(R$drawable.bat_red_1);
            } else {
                FlyRecorderPlayActivity.this.f5262i.setImageResource(R$drawable.bat_daf);
            }
            FlyRecorderPlayActivity.this.f5263j.setText(str);
            FlyRecorderPlayActivity.this.f5264k.setText(c0.j(FlyRecorderPlayActivity.this.J.x()));
            FlyRecorderPlayActivity.this.f5269p.setText(z.c(FlyRecorderPlayActivity.this.L, FlyRecorderPlayActivity.this.J.k()));
            FlyRecorderPlayActivity.this.f5270q.setText(z.c(FlyRecorderPlayActivity.this.L, FlyRecorderPlayActivity.this.J.e()));
            FlyRecorderPlayActivity.this.f5271r.setText(z.d(FlyRecorderPlayActivity.this.L, FlyRecorderPlayActivity.this.J.u()));
            FlyRecorderPlayActivity.this.f5272s.setText(z.d(FlyRecorderPlayActivity.this.L, FlyRecorderPlayActivity.this.J.y()));
            FlyRecorderPlayActivity.this.K.s(FlyRecorderPlayActivity.this.J.a(), FlyRecorderPlayActivity.this.J.b(), false);
            FlyRecorderPlayActivity.this.K.m(0.0d, FlyRecorderPlayActivity.this.J.j(), FlyRecorderPlayActivity.this.J.l());
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                Thread unused = FlyRecorderPlayActivity.this.H;
                if (Thread.interrupted()) {
                    return;
                }
                try {
                    FlyRecorderPlayActivity.this.C0();
                    if (!FlyRecorderPlayActivity.this.F) {
                        synchronized (FlyRecorderPlayActivity.this.G) {
                            FlyRecorderPlayActivity.this.G.wait();
                        }
                    }
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                    return;
                }
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5283a;

        d(int i7) {
            this.f5283a = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i7;
            synchronized (this) {
                try {
                    if (this.f5283a > FlyRecorderPlayActivity.this.D.size()) {
                        return;
                    }
                    int i8 = 0;
                    FlyRecorderPlayActivity.this.F = false;
                    FlyRecorderPlayActivity.this.K.d();
                    while (true) {
                        i7 = this.f5283a;
                        if (i8 >= i7) {
                            break;
                        }
                        g4.b bVar = (g4.b) FlyRecorderPlayActivity.this.D.get(i8);
                        FlyRecorderPlayActivity.this.K.m(0.0d, bVar.j(), bVar.l());
                        i8++;
                    }
                    FlyRecorderPlayActivity.this.E = i7;
                    FlyRecorderPlayActivity.this.F = true;
                    if (FlyRecorderPlayActivity.this.F) {
                        synchronized (FlyRecorderPlayActivity.this.G) {
                            FlyRecorderPlayActivity.this.G.notify();
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        synchronized (this) {
            if (this.E < this.D.size()) {
                this.M.sendEmptyMessage(2);
                try {
                    Thread.sleep(333 / this.I);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
                this.E++;
            } else {
                this.F = false;
                this.M.sendEmptyMessage(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(int i7) {
        k.a().b(new Thread(new d(i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void z0(View view) {
        int id = view.getId();
        if (id == R.id.back_img) {
            onBackPressed();
            return;
        }
        if (id == R.id.multiple_iv) {
            int i7 = this.I + 1;
            this.I = i7;
            if (i7 > 4) {
                this.I = 1;
            }
            this.f5277x.setText("x" + this.I);
            return;
        }
        if (id == R.id.play_iv && !s.a()) {
            if (this.E >= this.D.size() - 1) {
                this.E = 0;
                this.K.d();
            }
            boolean z7 = !this.F;
            this.F = z7;
            this.f5276w.setSelected(z7);
            this.f5276w.setImageResource(this.F ? R$drawable.btn_suspended : R$drawable.btn_play);
            if (this.F) {
                synchronized (this.G) {
                    this.G.notify();
                }
            }
        }
    }

    private void x0(View view) {
        this.f5258e = (ImageView) view.findViewById(R.id.model_iv);
        this.f5259f = (TextView) view.findViewById(R.id.model_tv);
        this.f5260g = (ImageView) view.findViewById(R.id.gps_iv);
        this.f5261h = (TextView) view.findViewById(R.id.gps_tv);
        this.f5262i = (ImageView) view.findViewById(R.id.bat_iv);
        this.f5263j = (TextView) view.findViewById(R.id.bat_tv);
        this.f5264k = (TextView) view.findViewById(R.id.time_iv);
        this.f5265l = (TextView) view.findViewById(R.id.height_tv);
        this.f5266m = (TextView) view.findViewById(R.id.distance_tv);
        this.f5267n = (TextView) view.findViewById(R.id.h_speed_tv);
        this.f5268o = (TextView) view.findViewById(R.id.v_speed_tv);
        this.f5269p = (TextView) view.findViewById(R.id.height_value_tv);
        this.f5270q = (TextView) view.findViewById(R.id.distance_value_tv);
        this.f5271r = (TextView) view.findViewById(R.id.h_speed_value_tv);
        this.f5272s = (TextView) view.findViewById(R.id.v_speed_value_tv);
        this.f5273t = (ImageView) view.findViewById(R.id.back_img);
        this.f5274u = (ConstraintLayout) view.findViewById(R.id.top_layout);
        this.f5275v = (SeekBar) view.findViewById(R.id.progress);
        this.f5276w = (ImageView) view.findViewById(R.id.play_iv);
        this.f5277x = (TextView) view.findViewById(R.id.multiple_iv);
        this.f5278y = (ConstraintLayout) view.findViewById(R.id.bottom_layout);
        this.f5279z = (ImageView) view.findViewById(R.id.drone_iv);
        this.A = (ConstraintLayout) view.findViewById(R.id.map_layout);
        this.B = (ConstraintLayout) view.findViewById(R.id.main_layout);
        this.O = view.findViewById(R.id.back_img);
        this.P = view.findViewById(R.id.play_iv);
        this.Q = view.findViewById(R.id.multiple_iv);
        this.O.setOnClickListener(new View.OnClickListener() { // from class: h3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8322a.z0(view2);
            }
        });
        this.P.setOnClickListener(new View.OnClickListener() { // from class: h3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8323a.A0(view2);
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: h3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8324a.B0(view2);
            }
        });
    }

    private void y0() {
        g4.a aVarN = new f(this.C).n();
        if (aVarN.c().size() > 0) {
            this.D = ((g4.c) aVarN.c().get(0)).e();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.F = false;
        this.H.interrupt();
        synchronized (this.G) {
            this.G.notify();
        }
        super.onBackPressed();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_flight_record_play);
        x0(getWindow().getDecorView());
        this.C = getIntent().getStringExtra("path");
        this.L = SettingHelper.O(this).p0();
        y0();
        g gVar = new g(this, this.A, this.B, this.M, 3);
        this.K = gVar;
        gVar.h(bundle);
        this.K.f();
        this.f5275v.setOnSeekBarChangeListener(new a());
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.K.i();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.K.j();
        this.F = false;
        this.H.interrupt();
        synchronized (this.G) {
            this.G.notify();
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.K.k();
        this.H = new Thread(this.N);
        k.a().b(this.H);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.K.l(bundle);
    }
}
