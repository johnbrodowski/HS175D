package d4;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import com.hy.hs_fly2.R;
import com.hy.syma.activity.FlyRecorderNewActivity;
import com.hy.syma.activity.SystemLogActivity;
import com.hy.syma.helper.SettingHelper;
import d4.e0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a1 extends Fragment {
    private SettingHelper A;
    private List B;
    private v3.a C;
    int J;
    e0.f K;
    private View M;
    private View N;
    private View O;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f7291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f7292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f7293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f7294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f7295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f7296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f7298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f7299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f7300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f7301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f7302m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f7303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f7304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f7305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f7306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f7307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f7308s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f7309t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConstraintLayout f7310u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ConstraintLayout f7311v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ConstraintLayout f7312w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ConstraintLayout f7313x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Guideline f7314y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.hy.syma.helper.i f7315z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7290a = 1;
    private int D = 0;
    private int E = 0;
    private float F = 0.0f;
    private float G = 0.0f;
    private float H = 0.0f;
    private float I = 0.0f;
    private Handler L = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            a1 a1Var = a1.this;
            a1Var.J = a1Var.A.p0();
            a1.this.f7297h.setText(a1.this.D + "");
            a1.this.f7293d.setText(a1.this.E + " min");
            TextView textView = a1.this.f7301l;
            a1 a1Var2 = a1.this;
            textView.setText(t4.z.c(a1Var2.J, a1Var2.H));
            TextView textView2 = a1.this.f7295f;
            a1 a1Var3 = a1.this;
            textView2.setText(t4.z.c(a1Var3.J, a1Var3.F));
            TextView textView3 = a1.this.f7305p;
            a1 a1Var4 = a1.this;
            textView3.setText(t4.z.c(a1Var4.J, a1Var4.G));
            TextView textView4 = a1.this.f7309t;
            a1 a1Var5 = a1.this;
            textView4.setText(t4.z.d(a1Var5.J, a1Var5.I));
        }
    }

    private void r(View view) {
        this.f7291b = (TextView) view.findViewById(R.id.all_flight_records);
        this.f7292c = (TextView) view.findViewById(R.id.find_drone);
        this.f7293d = (TextView) view.findViewById(R.id.flight_time_tv);
        this.f7294e = (TextView) view.findViewById(R.id.flight_time);
        this.f7295f = (TextView) view.findViewById(R.id.flight_distance_tv);
        this.f7296g = (TextView) view.findViewById(R.id.flight_distance);
        this.f7297h = (TextView) view.findViewById(R.id.flights_tv);
        this.f7298i = (TextView) view.findViewById(R.id.flights);
        this.f7299j = (ImageView) view.findViewById(R.id.max_mileage_iv);
        this.f7300k = (TextView) view.findViewById(R.id.max_mileage_tv);
        this.f7301l = (TextView) view.findViewById(R.id.max_mileage_data_tv);
        this.f7302m = view.findViewById(R.id.line1);
        this.f7303n = (ImageView) view.findViewById(R.id.max_altitude_iv);
        this.f7304o = (TextView) view.findViewById(R.id.max_altitude_tv);
        this.f7305p = (TextView) view.findViewById(R.id.max_altitude_data_tv);
        this.f7306q = view.findViewById(R.id.line2);
        this.f7307r = (ImageView) view.findViewById(R.id.max_speed_iv);
        this.f7308s = (TextView) view.findViewById(R.id.max_speed_tv);
        this.f7309t = (TextView) view.findViewById(R.id.max_speed_data_tv);
        this.f7310u = (ConstraintLayout) view.findViewById(R.id.left_1_layout);
        this.f7311v = (ConstraintLayout) view.findViewById(R.id.left_2_layout);
        this.f7312w = (ConstraintLayout) view.findViewById(R.id.right_layout);
        this.f7313x = (ConstraintLayout) view.findViewById(R.id.main_layout);
        this.f7314y = (Guideline) view.findViewById(R.id.line_50);
        this.M = view.findViewById(R.id.all_flight_records);
        this.N = view.findViewById(R.id.find_drone);
        this.O = view.findViewById(R.id.system_log);
        this.M.setOnClickListener(new View.OnClickListener() { // from class: d4.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7635a.t(view2);
            }
        });
        this.N.setOnClickListener(new View.OnClickListener() { // from class: d4.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7655a.u(view2);
            }
        });
        this.O.setOnClickListener(new View.OnClickListener() { // from class: d4.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7657a.v(view2);
            }
        });
    }

    private void s() {
        if (this.B == null) {
            this.B = this.C.e();
        }
        this.D = this.B.size();
        this.E = 0;
        this.F = 0.0f;
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            v3.b bVar = (v3.b) this.B.get(i7);
            String strJ = bVar.j();
            if (strJ != null && !strJ.isEmpty()) {
                String str = strJ.split(":")[0];
                if (Integer.parseInt(str) > 0) {
                    this.E += Integer.parseInt(str);
                }
            }
            this.F += bVar.c();
            if (bVar.a() > this.G) {
                this.G = bVar.a();
            }
            if (bVar.c() > this.H) {
                this.H = bVar.c();
            }
            if (bVar.h() > this.I) {
                this.I = bVar.h();
            }
        }
        this.L.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void v(View view) {
        int id = view.getId();
        if (id == R.id.all_flight_records) {
            startActivity(new Intent(getContext(), (Class<?>) FlyRecorderNewActivity.class));
            return;
        }
        if (id != R.id.find_drone) {
            if (id != R.id.system_log) {
                return;
            }
            startActivity(new Intent(getContext(), (Class<?>) SystemLogActivity.class));
        } else {
            e0.f fVar = this.K;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y(configuration.orientation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.include_fly_track, viewGroup, false);
        r(viewInflate);
        this.f7313x = (ConstraintLayout) viewInflate.findViewById(R.id.main_layout);
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getContext());
        this.f7315z = iVarE;
        iVarE.h();
        this.A = SettingHelper.O(getContext());
        this.C = v3.a.c(getContext());
        y(getResources().getConfiguration().orientation);
        this.L.sendEmptyMessage(1);
        Log.i("TAG", "设置页 track onCreateView end");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        s();
    }

    public void x(e0.f fVar) {
        this.K = fVar;
    }

    public void y(int i7) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.f7313x);
        if (i7 == 1) {
            constraintSet.setGuidelinePercent(R.id.line_50, 0.0f);
            constraintSet.setGuidelinePercent(R.id.line_50_0, 1.0f);
            constraintSet.setVerticalBias(R.id.left_1_layout, 0.0f);
            constraintSet.connect(R.id.right_layout, 3, R.id.left_1_layout, 4);
            constraintSet.connect(R.id.left_2_layout, 3, R.id.right_layout, 4);
            constraintSet.setMargin(R.id.right_layout, 3, (int) getResources().getDimension(R.dimen.x20));
            constraintSet.setMargin(R.id.left_2_layout, 3, (int) getResources().getDimension(R.dimen.x20));
        } else {
            constraintSet.setGuidelinePercent(R.id.line_50, 0.5f);
            constraintSet.setGuidelinePercent(R.id.line_50_0, 0.5f);
            constraintSet.setVerticalBias(R.id.left_1_layout, 0.16f);
            constraintSet.setMargin(R.id.right_layout, 3, 0);
            constraintSet.setMargin(R.id.left_2_layout, 3, (int) getResources().getDimension(R.dimen.x10));
            constraintSet.connect(R.id.right_layout, 3, R.id.left_1_layout, 3);
            constraintSet.connect(R.id.left_2_layout, 3, R.id.left_1_layout, 4);
        }
        constraintSet.applyTo(this.f7313x);
        if (i7 == 1) {
            this.f7292c.setVisibility(8);
        } else {
            this.f7292c.setVisibility(0);
        }
    }
}
