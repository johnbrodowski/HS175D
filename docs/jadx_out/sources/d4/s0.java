package d4;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import d4.e0;
import java.util.ArrayList;
import java.util.List;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class s0 extends Fragment {
    ImageView A;
    TextView B;
    TextView C;
    TextView D;
    TextView E;
    TextView F;
    TextView G;
    TextView H;
    TextView I;
    TextView J;
    ImageView K;
    ImageView L;
    ImageView M;
    ImageView N;
    ConstraintLayout O;
    private ImageView P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ImageView f7463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SeekBar f7465c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f7466c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SeekBar f7467d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f7468d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    SeekBar f7469e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f7470e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f7471f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ConstraintLayout f7472f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f7473g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ConstraintLayout f7474g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    TextView f7475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f7477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    TextView f7479j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    FlySendBaseInfo f7480j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f7481k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    e0.f f7482k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    TextView f7483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.hy.syma.helper.i f7485m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private List f7486m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    SettingHelper f7487n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f7488n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f7489o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f7490o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f7491p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f7492p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f7493q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private x f7494q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f7495r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private com.hy.syma.model.b f7496r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    TextView f7497s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f7499t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f7500t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ImageView f7501u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ImageView f7503v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f7504v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ImageView f7505w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f7506w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ImageView f7507x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private View f7508x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ImageView f7509y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ImageView f7510z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7461a = "ParameterFragment";
    private int Q = 120;
    private int R = 120;
    private int S = 120;
    private int T = 4000;
    private int U = 4000;
    private int V = 30;
    private int W = 30;
    private int X = 30;
    private int Y = 0;
    private int Z = 30;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f7462a0 = 30;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f7464b0 = 30;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f7476h0 = 3.28f;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f7478i0 = -1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private List f7484l0 = new ArrayList();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private FlySendInfo f7498s0 = new FlySendInfo();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f7502u0 = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int progress = s0.this.f7469e.getProgress();
            if (progress < s0.this.f7469e.getMax()) {
                s0.this.f7469e.setProgress(progress + 1);
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.Y(!r4.f7463b.isSelected(), true);
            if (s0.this.S == 500) {
                s0.this.S = 120;
                s0 s0Var = s0.this;
                s0Var.R = s0Var.S;
                if (s0.this.f7478i0 == 0) {
                    s0.this.R = (int) (r4.S * s0.this.f7476h0);
                }
                s0 s0Var2 = s0.this;
                s0Var2.f7467d.setMax(s0Var2.R - s0.this.Z);
                s0.this.f7475h.setText(s0.this.getString(R.string.default_str) + " " + s0.this.W + s0.this.z() + ",(" + s0.this.Z + "-" + s0.this.R + s0.this.z() + ")");
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.D(!r3.N.isSelected(), true);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.V(1);
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.V(0);
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.V(2);
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.V(3);
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s0.this.f7498s0.setLevelCor(0);
            b4.a.n().J(s0.this.f7498s0);
        }
    }

    class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.U(0);
        }
    }

    class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.U(1);
        }
    }

    class n implements View.OnClickListener {
        n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.U(2);
        }
    }

    class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.A(true, true);
        }
    }

    class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.this.A(false, true);
        }
    }

    class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int progress = s0.this.f7465c.getProgress();
            if (progress > 0) {
                s0.this.f7465c.setProgress(progress - 1);
            }
        }
    }

    class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int progress = s0.this.f7465c.getProgress();
            if (progress < s0.this.f7465c.getMax()) {
                s0.this.f7465c.setProgress(progress + 1);
            }
        }
    }

    class u implements View.OnClickListener {
        u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int progress = s0.this.f7467d.getProgress();
            if (progress > 0) {
                s0.this.f7467d.setProgress(progress - 1);
            }
        }
    }

    class v implements View.OnClickListener {
        v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int progress = s0.this.f7467d.getProgress();
            if (progress < s0.this.f7467d.getMax()) {
                s0.this.f7467d.setProgress(progress + 1);
            }
        }
    }

    class w implements View.OnClickListener {
        w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int progress = s0.this.f7469e.getProgress();
            if (progress > 0) {
                s0.this.f7469e.setProgress(progress - 1);
            }
        }
    }

    public interface x {
        boolean a();

        boolean b();

        boolean c(int i7, String str);

        void d();

        boolean e();

        boolean f(int i7, String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z7, boolean z8) {
        this.f7489o.setSelected(z7);
        this.f7491p.setSelected(!z7);
        if (z8) {
            this.f7487n.Z1(z7);
        }
    }

    private void B(int i7) {
        if (i7 == 0) {
            this.H.setSelected(true);
            this.I.setSelected(false);
            this.J.setSelected(false);
        } else if (i7 == 1) {
            this.H.setSelected(false);
            this.I.setSelected(true);
            this.J.setSelected(false);
        } else {
            if (i7 != 2) {
                return;
            }
            this.H.setSelected(false);
            this.I.setSelected(false);
            this.J.setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(boolean z7, boolean z8) {
        this.N.setSelected(z7);
        if (z8) {
            this.f7487n.S1(z7);
            x xVar = this.f7494q0;
            if (xVar != null) {
                xVar.d();
            }
        }
    }

    private void E(int i7) {
        if (i7 == 0) {
            this.D.setSelected(false);
            this.E.setSelected(true);
            this.F.setSelected(false);
            this.G.setSelected(false);
            return;
        }
        if (i7 == 1) {
            this.D.setSelected(true);
            this.E.setSelected(false);
            this.F.setSelected(false);
            this.G.setSelected(false);
            return;
        }
        if (i7 == 2) {
            this.D.setSelected(false);
            this.E.setSelected(false);
            this.F.setSelected(true);
            this.G.setSelected(false);
            return;
        }
        if (i7 != 3) {
            return;
        }
        this.D.setSelected(false);
        this.E.setSelected(false);
        this.F.setSelected(false);
        this.G.setSelected(true);
    }

    private void G() {
        List list = this.f7484l0;
        if (list == null || list.isEmpty() || !(((String) this.f7484l0.get(this.f7488n0)).contains("25FPS") || ((String) this.f7484l0.get(this.f7488n0)).contains("25fps"))) {
            this.I.setVisibility(8);
            return;
        }
        if (this.I.isSelected()) {
            this.f7490o0 = 0;
            x xVar = this.f7494q0;
            if (xVar != null && xVar.f(0, (String) this.f7486m0.get(0))) {
                B(this.f7490o0);
            }
        }
        this.I.setVisibility(8);
    }

    private int H(int i7) {
        return this.f7478i0 == 0 ? Math.round(i7 / this.f7476h0) : i7;
    }

    private void I() {
        this.f7466c0 = this.f7487n.r();
        this.f7468d0 = this.f7487n.s();
        this.f7470e0 = this.f7487n.q();
        this.f7478i0 = this.f7487n.p0();
        boolean zEquals = this.f7487n.y().equals("LG");
        this.f7502u0 = zEquals;
        if (zEquals) {
            this.V = 20;
            this.U = 1000;
            this.O.setVisibility(8);
            this.f7501u.setVisibility(8);
            this.f7503v.setVisibility(8);
            this.f7505w.setVisibility(8);
            this.f7507x.setVisibility(8);
        } else {
            this.V = 30;
            this.U = 10000;
            this.O.setVisibility(0);
        }
        if (this.f7478i0 == 0) {
            float f7 = this.S;
            float f8 = this.f7476h0;
            this.R = (int) (f7 * f8);
            this.T = (int) (this.U * f8);
            this.Q = (int) (120.0f * f8);
            int i7 = this.V;
            this.Z = (int) (i7 * f8);
            this.f7462a0 = (int) (i7 * f8);
            this.f7464b0 = (int) (i7 * f8);
            this.W = (int) (i7 * f8);
            this.X = (int) (i7 * f8);
            this.f7466c0 = (int) (this.f7466c0 * f8);
            this.f7468d0 = (int) (this.f7468d0 * f8);
            this.f7470e0 = (int) (this.f7470e0 * f8);
        } else {
            this.R = this.S;
            this.T = this.U;
            this.Q = 120;
            int i8 = this.V;
            this.Z = i8;
            this.f7462a0 = i8;
            this.f7464b0 = i8;
            this.W = i8;
            this.X = i8;
        }
        this.f7465c.setMax(this.T - this.f7462a0);
        this.f7467d.setMax(this.R - this.Z);
        this.f7469e.setMax(this.Q - this.f7464b0);
        this.f7471f.setText(getString(R.string.default_str) + " " + this.X + z() + ",(" + this.f7462a0 + "-" + this.T + z() + ")");
        this.f7475h.setText(getString(R.string.default_str) + " " + this.W + z() + ",(" + this.Z + "-" + this.R + z() + ")");
        this.f7477i.setText(getString(R.string.default_str) + " " + this.W + z() + ",(" + this.f7464b0 + "-" + this.Q + z() + ")");
        this.f7467d.setOnSeekBarChangeListener(new b());
        this.f7469e.setOnSeekBarChangeListener(new c());
        this.f7465c.setOnSeekBarChangeListener(new d());
        this.f7467d.setProgress(this.f7466c0 - this.Z);
        this.f7465c.setProgress(this.f7468d0 - this.f7462a0);
        this.f7469e.setProgress(this.f7470e0 - this.f7464b0);
        Y(this.f7487n.z0(), false);
        D(this.f7487n.B0(), false);
        this.f7463b.setOnClickListener(new e());
        this.N.setOnClickListener(new f());
        this.D.setOnClickListener(new g());
        this.E.setOnClickListener(new h());
        this.F.setOnClickListener(new i());
        this.G.setOnClickListener(new j());
        this.H.setOnClickListener(new l());
        this.I.setOnClickListener(new m());
        this.J.setOnClickListener(new n());
        this.P.setOnClickListener(new o());
        G();
    }

    private void J(View view) {
        this.f7472f0 = (ConstraintLayout) view.findViewById(R.id.main_layout);
        this.f7474g0 = (ConstraintLayout) view.findViewById(R.id.scroll_main);
        this.f7463b = (ImageView) view.findViewById(R.id.new_hand_img);
        this.f7465c = (SeekBar) view.findViewById(R.id.distance_seek_bar);
        this.f7467d = (SeekBar) view.findViewById(R.id.height_seek_bar);
        this.f7469e = (SeekBar) view.findViewById(R.id.gohome_height_seek_bar);
        this.f7471f = (TextView) view.findViewById(R.id.max_distance_def_tv);
        this.f7473g = (TextView) view.findViewById(R.id.distance_tv);
        this.f7475h = (TextView) view.findViewById(R.id.max_height_def_tv);
        this.f7477i = (TextView) view.findViewById(R.id.gohome_height_def_tv);
        this.f7479j = (TextView) view.findViewById(R.id.height_tv);
        this.f7481k = (TextView) view.findViewById(R.id.gohome_height_tv);
        this.f7483l = (TextView) view.findViewById(R.id.camera_info_tv);
        this.N = (ImageView) view.findViewById(R.id.show_img);
        this.P = (ImageView) view.findViewById(R.id.port_img);
        this.O = (ConstraintLayout) view.findViewById(R.id.more_layout);
        this.C = (TextView) view.findViewById(R.id.max_height_tv);
        this.A = (ImageView) view.findViewById(R.id.update_home_point_iv);
        this.B = (TextView) view.findViewById(R.id.update_home_point);
        this.D = (TextView) view.findViewById(R.id.storage_set_tv1);
        this.E = (TextView) view.findViewById(R.id.storage_set_tv2);
        this.F = (TextView) view.findViewById(R.id.storage_set_tv3);
        this.G = (TextView) view.findViewById(R.id.storage_set_tv4);
        this.D.setText("2.7K@25FPS" + getString(R.string.default_s));
        this.E.setText("2K@50FPS" + getString(R.string.fluid));
        this.H = (TextView) view.findViewById(R.id.image_transmission_tv1);
        this.I = (TextView) view.findViewById(R.id.image_transmission_tv2);
        this.J = (TextView) view.findViewById(R.id.image_transmission_tv3);
        this.K = (ImageView) view.findViewById(R.id.helper_grids_img);
        this.L = (ImageView) view.findViewById(R.id.helper_grids_img2);
        this.M = (ImageView) view.findViewById(R.id.helper_grids_img3);
        this.K.setSelected(this.f7487n.J());
        this.L.setSelected(this.f7487n.L());
        this.M.setSelected(this.f7487n.K());
        this.f7501u = (ImageView) view.findViewById(R.id.dist_cut);
        this.f7503v = (ImageView) view.findViewById(R.id.dist_add);
        this.f7505w = (ImageView) view.findViewById(R.id.height_cut);
        this.f7507x = (ImageView) view.findViewById(R.id.height_add);
        this.f7509y = (ImageView) view.findViewById(R.id.gohome_cut);
        this.f7510z = (ImageView) view.findViewById(R.id.gohome_add);
        this.f7489o = (TextView) view.findViewById(R.id.image_ratio_tv1);
        this.f7491p = (TextView) view.findViewById(R.id.image_ratio_tv2);
        this.f7493q = (TextView) view.findViewById(R.id.image_ratio_tv3);
        this.f7495r = (TextView) view.findViewById(R.id.calibrate_tv1);
        this.f7497s = (TextView) view.findViewById(R.id.calibrate_tv2);
        this.f7499t = (TextView) view.findViewById(R.id.calibrate_tv3);
        this.f7495r.setOnClickListener(new View.OnClickListener() { // from class: d4.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7447a.K(view2);
            }
        });
        this.f7497s.setOnClickListener(new View.OnClickListener() { // from class: d4.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7449a.L(view2);
            }
        });
        this.f7499t.setOnClickListener(new View.OnClickListener() { // from class: d4.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7451a.M(view2);
            }
        });
        this.f7489o.setOnClickListener(new p());
        this.f7491p.setOnClickListener(new q());
        this.f7493q.setOnClickListener(new r());
        this.f7501u.setOnClickListener(new s());
        this.f7503v.setOnClickListener(new t());
        this.f7505w.setOnClickListener(new u());
        this.f7507x.setOnClickListener(new v());
        this.f7509y.setOnClickListener(new w());
        this.f7510z.setOnClickListener(new a());
        this.K.setOnClickListener(new View.OnClickListener() { // from class: d4.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7453a.N(view2);
            }
        });
        this.L.setOnClickListener(new View.OnClickListener() { // from class: d4.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7455a.O(view2);
            }
        });
        this.M.setOnClickListener(new View.OnClickListener() { // from class: d4.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7457a.P(view2);
            }
        });
        this.A.setOnClickListener(new View.OnClickListener() { // from class: d4.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7459a.Q(view2);
            }
        });
        this.H.setText("720P@25FPS" + getString(R.string.default_s));
        this.I.setText("720P@30FPS" + getString(R.string.fluid));
        this.J.setText("2K@25FPS" + getString(R.string.high_resolution));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view) {
        this.f7498s0.setLevelCor(1);
        b4.a.n().J(this.f7498s0);
        new Handler().postDelayed(new k(), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(View view) {
        this.f7494q0.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        this.f7494q0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(View view) {
        this.K.setSelected(!r2.isSelected());
        this.f7487n.o1(this.K.isSelected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(View view) {
        this.L.setSelected(!r2.isSelected());
        this.f7487n.q1(this.L.isSelected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(View view) {
        this.M.setSelected(!r2.isSelected());
        this.f7487n.p1(this.M.isSelected());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(View view) {
        this.f7494q0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(int i7) {
        com.hy.syma.helper.i iVar = this.f7485m;
        iVar.k(iVar.f5837c);
        x xVar = this.f7494q0;
        if (xVar == null || !xVar.f(i7, (String) this.f7486m0.get(i7))) {
            return;
        }
        this.f7490o0 = i7;
        B(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(int i7) {
        com.hy.syma.helper.i iVar = this.f7485m;
        iVar.k(iVar.f5837c);
        this.f7488n0 = i7;
        x xVar = this.f7494q0;
        if (xVar == null || !xVar.c(i7, (String) this.f7484l0.get(i7))) {
            return;
        }
        G();
        E(this.f7488n0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(boolean z7, boolean z8) {
        this.f7463b.setSelected(z7);
        if (z7) {
            if (z8) {
                this.f7487n.w1(this.f7467d.getProgress() + this.Z);
                this.f7487n.y1(this.f7465c.getProgress() + this.f7462a0);
                this.f7487n.v1(this.f7469e.getProgress() + this.f7464b0);
            }
            this.f7467d.setProgress(this.W - this.Z);
            this.f7465c.setProgress(this.X - this.f7462a0);
            this.f7469e.setProgress(this.W - this.f7464b0);
            this.f7467d.setEnabled(false);
            this.f7465c.setEnabled(false);
        } else {
            if (z8) {
                if (this.f7502u0) {
                    this.f7467d.setProgress(this.R - this.Z);
                    this.f7465c.setProgress(this.T - this.f7462a0);
                    this.f7469e.setProgress(this.Q - this.f7464b0);
                } else {
                    this.f7467d.setProgress(this.f7487n.S() - this.Z);
                    this.f7465c.setProgress(this.f7487n.U() - this.f7462a0);
                    this.f7469e.setProgress(this.f7487n.R() - this.f7464b0);
                }
            }
            this.f7467d.setEnabled(true);
            this.f7465c.setEnabled(true);
        }
        if (z8) {
            this.f7487n.G1(z7);
        }
    }

    private void f0() {
        com.hy.syma.model.b bVar = this.f7496r0;
        if (bVar != null && bVar.h() == 9 && this.f7484l0.size() >= 3) {
            this.F.setVisibility(0);
            if (this.f7484l0.size() >= 4) {
                this.G.setVisibility(0);
            }
        }
        B(this.f7490o0);
        E(this.f7488n0);
        A(this.f7487n.o0(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String z() {
        return this.f7478i0 == 0 ? "ft" : "m";
    }

    public void R() {
        SettingHelper settingHelper;
        if (getContext() == null || (settingHelper = this.f7487n) == null) {
            return;
        }
        this.f7478i0 = settingHelper.p0();
        I();
    }

    public void T() {
        int iH = H(this.f7467d.getProgress() + this.Z);
        int iH2 = H(this.f7465c.getProgress() + this.f7462a0);
        int iH3 = H(this.f7469e.getProgress() + this.f7464b0);
        Log.i("fragment", "saveData：" + iH3 + ", tmpRadius:" + iH2 + ", tmpHeight:" + iH + "; unitId:" + this.f7478i0 + "; heightSeekBar.getProgress():" + this.f7467d.getProgress());
        FlySendBaseInfo flySendBaseInfo = new FlySendBaseInfo();
        this.f7480j0 = flySendBaseInfo;
        flySendBaseInfo.setLimhigh(iH);
        this.f7480j0.setLimdistance(iH2);
        this.f7480j0.setGohomehigh(iH3);
        this.f7480j0.setMagDec(0);
        if (t4.h.b(this.f7496r0)) {
            b4.a.n().A(this.f7480j0);
        } else {
            b4.a.n().u(this.f7480j0);
        }
        this.f7487n.X0(iH);
        this.f7487n.Y0(iH2);
        this.f7487n.W0(iH3);
        Intent intent = new Intent();
        intent.setAction("com.hy.syma.RefreshRadiusBroadCastReceiver");
        intent.putExtra("def_maxRadius", iH2);
        getActivity().sendBroadcast(intent);
    }

    public void W(e0.f fVar) {
        this.f7482k0 = fVar;
    }

    public void X(List list) {
        this.f7486m0 = list;
    }

    public void Z(x xVar) {
        this.f7494q0 = xVar;
    }

    public void a0(int i7) {
        this.f7492p0 = i7;
    }

    public void b0(List list) {
        this.f7484l0 = list;
    }

    public void c0(int i7) {
        this.f7488n0 = i7;
    }

    public void d0(boolean z7) {
        this.f7500t0 = z7;
    }

    public void e0(int i7) {
        this.f7490o0 = i7;
    }

    public void g0(int i7) {
        StringBuilder sb = new StringBuilder();
        sb.append("updateView start:");
        TextView textView = this.f7481k;
        sb.append(textView != null ? textView.getText().toString() : "null");
        Log.i("ParameterFragment", sb.toString());
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.f7474g0);
        Log.i("ParameterFragment", "screen:" + i7);
        if (i7 == 1) {
            constraintSet.setGuidelinePercent(R.id.line_c_v_50, 0.04f);
            constraintSet.setGuidelinePercent(R.id.line_c_v_30, 0.26f);
            constraintSet.connect(R.id.distance_seek_bar, 3, R.id.max_distance_tv, 4);
            constraintSet.connect(R.id.distance_seek_bar, 4, -1, 4);
            constraintSet.connect(R.id.height_seek_bar, 3, R.id.max_height_tv, 4);
            constraintSet.connect(R.id.height_seek_bar, 4, -1, 4);
            constraintSet.connect(R.id.gohome_height_seek_bar, 3, R.id.gohome_height_title, 4);
            constraintSet.connect(R.id.gohome_height_seek_bar, 4, -1, 4);
            constraintSet.setVisibility(R.id.storage_settings_tv, 8);
            constraintSet.setVisibility(R.id.storage_set_tv3, 8);
            constraintSet.setVisibility(R.id.storage_set_tv4, 8);
        } else {
            constraintSet.setVisibility(R.id.storage_settings_tv, 0);
            constraintSet.setVisibility(R.id.storage_set_tv3, 0);
            constraintSet.setVisibility(R.id.storage_set_tv4, 0);
            constraintSet.setGuidelinePercent(R.id.line_c_v_50, 0.5f);
            constraintSet.setGuidelinePercent(R.id.line_c_v_30, 0.3f);
            constraintSet.connect(R.id.distance_seek_bar, 3, R.id.max_distance_tv, 3);
            constraintSet.connect(R.id.distance_seek_bar, 4, R.id.max_distance_tv, 4);
            constraintSet.connect(R.id.height_seek_bar, 3, R.id.max_height_tv, 3);
            constraintSet.connect(R.id.height_seek_bar, 4, R.id.max_height_tv, 4);
        }
        constraintSet.applyTo(this.f7474g0);
        this.P.setSelected(this.f7504v0);
        if (this.f7500t0) {
            this.A.setVisibility(0);
            this.B.setVisibility(0);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateView end:");
        TextView textView2 = this.f7481k;
        sb2.append(textView2 != null ? textView2.getText().toString() : "null");
        Log.i("ParameterFragment", sb2.toString());
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g0(configuration.orientation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i("TAG", "设置页 parameter onCreate");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Log.i("ParameterFragment", "设置页 parameter onCreateView " + this);
        if (this.f7508x0 == null) {
            this.f7508x0 = layoutInflater.inflate(R.layout.include_fly_setting, viewGroup, false);
            this.f7506w0 = (int) getResources().getDimension(R.dimen.x10);
            com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getContext());
            this.f7485m = iVarE;
            iVarE.h();
            SettingHelper settingHelperO = SettingHelper.O(getContext());
            this.f7487n = settingHelperO;
            this.f7496r0 = settingHelperO.h();
            J(this.f7508x0);
        }
        if (this.f7508x0.getParent() != null) {
            ((ViewGroup) this.f7508x0.getParent()).removeAllViewsInLayout();
        }
        g0(getResources().getConfiguration().orientation);
        Log.i("ParameterFragment", "设置页 parameter onCreateView end");
        return this.f7508x0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Log.i("ParameterFragment", "onresume start:" + ((Object) this.f7481k.getText()));
        f0();
        if (this.f7478i0 != this.f7487n.p0()) {
            I();
        }
        Log.i("ParameterFragment", "onresume end:" + ((Object) this.f7481k.getText()));
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i7, boolean z7) {
            s0.this.f7479j.setText((i7 + s0.this.Z) + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = s0.this.f7469e.getProgress() + s0.this.f7464b0;
            int progress2 = seekBar.getProgress() + s0.this.Z;
            if (progress > progress2) {
                Log.i("ParameterFragment", "heightSeekBar onStopTrackingTouch:" + progress2);
                t4.d0.e(s0.this.getContext(), R.string.gohome_max_tips);
                s0 s0Var = s0.this;
                s0Var.f7469e.setProgress(progress2 - s0Var.f7464b0);
                s0.this.f7481k.setText(progress2 + "");
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i7, boolean z7) {
            Log.i("ParameterFragment", "gohomeHeightSeekBar onProgressChanged:" + (s0.this.f7464b0 + i7));
            s0.this.f7481k.setText((i7 + s0.this.f7464b0) + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress() + s0.this.f7464b0;
            int progress2 = s0.this.f7467d.getProgress() + s0.this.Z;
            if (progress > progress2) {
                Log.i("ParameterFragment", "gohomeHeightSeekBar onStopTrackingTouch:" + progress2);
                t4.d0.e(s0.this.getContext(), R.string.gohome_max_tips);
                s0 s0Var = s0.this;
                s0Var.f7469e.setProgress(progress2 - s0Var.f7464b0);
                s0.this.f7481k.setText(progress2 + "");
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    class d implements SeekBar.OnSeekBarChangeListener {
        d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i7, boolean z7) {
            s0.this.f7473g.setText((i7 + s0.this.f7462a0) + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
