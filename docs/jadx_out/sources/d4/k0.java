package d4;

import android.os.Bundle;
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
import com.hy.syma.helper.SettingHelper;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends Fragment {
    private com.hy.syma.helper.i A;
    private SettingHelper B;
    private r4.c C;
    private int D = 0;
    com.hy.syma.model.b E;
    com.hy.syma.usb.a F;
    private View G;
    private View H;
    private View I;
    private View J;
    private View K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f7420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f7421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f7422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f7423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f7424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f7425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f7426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Guideline f7428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Guideline f7429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f7430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f7431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f7432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f7433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f7434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f7435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ConstraintLayout f7436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f7437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f7438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f7439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f7440u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f7441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f7442w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f7443x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f7444y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f7445z;

    private void g(View view) {
        this.f7420a = (TextView) view.findViewById(R.id.unit);
        this.f7421b = (TextView) view.findViewById(R.id.kmh_tv);
        this.f7422c = (TextView) view.findViewById(R.id.ms_tv);
        this.f7423d = (TextView) view.findViewById(R.id.mph_tv);
        this.f7424e = (TextView) view.findViewById(R.id.voice_prompt);
        this.f7425f = (ImageView) view.findViewById(R.id.voice_prompt_iv);
        this.f7426g = (TextView) view.findViewById(R.id.app_ver);
        this.f7427h = (TextView) view.findViewById(R.id.app_ver_tv);
        this.f7428i = (Guideline) view.findViewById(R.id.line_10);
        this.f7429j = (Guideline) view.findViewById(R.id.line_90);
        this.f7430k = (TextView) view.findViewById(R.id.uav_id);
        this.f7431l = (TextView) view.findViewById(R.id.uav_id_tv);
        this.f7432m = (TextView) view.findViewById(R.id.uav_ver);
        this.f7433n = (TextView) view.findViewById(R.id.uav_ver_tv);
        this.f7434o = (TextView) view.findViewById(R.id.wifi_ver);
        this.f7435p = (TextView) view.findViewById(R.id.wifi_ver_tv);
        this.f7436q = (ConstraintLayout) view.findViewById(R.id.main_layout);
        this.f7437r = (TextView) view.findViewById(R.id.rc_ver);
        this.f7438s = (TextView) view.findViewById(R.id.rc_ver_tv);
        this.f7439t = (TextView) view.findViewById(R.id.eptz_ver);
        this.f7440u = (TextView) view.findViewById(R.id.eptz_ver_tv);
        this.f7441v = (TextView) view.findViewById(R.id.show_the_route);
        this.f7442w = (TextView) view.findViewById(R.id.hw_acc_tips);
        this.f7443x = (ImageView) view.findViewById(R.id.show_the_route_iv);
        this.f7444y = (TextView) view.findViewById(R.id.cn_tv);
        this.f7445z = (TextView) view.findViewById(R.id.en_tv);
        this.G = view.findViewById(R.id.voice_prompt_iv);
        this.H = view.findViewById(R.id.mph_tv);
        this.I = view.findViewById(R.id.ms_tv);
        this.J = view.findViewById(R.id.kmh_tv);
        this.K = view.findViewById(R.id.show_the_route_iv);
        this.G.setOnClickListener(new View.OnClickListener() { // from class: d4.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7385a.i(view2);
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: d4.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7402a.j(view2);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: d4.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7404a.k(view2);
            }
        });
        this.J.setOnClickListener(new View.OnClickListener() { // from class: d4.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7408a.l(view2);
            }
        });
        this.K.setOnClickListener(new View.OnClickListener() { // from class: d4.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7410a.m(view2);
            }
        });
    }

    private void h() {
        if (this.B.y().equals("LG")) {
            this.f7420a.setVisibility(8);
            this.f7423d.setVisibility(8);
            this.f7422c.setVisibility(8);
            this.f7430k.setVisibility(8);
            this.f7431l.setVisibility(8);
            this.f7437r.setVisibility(8);
            this.f7438s.setVisibility(8);
            this.f7439t.setVisibility(8);
            this.f7440u.setVisibility(8);
            this.f7443x.setVisibility(8);
            this.f7441v.setVisibility(8);
            this.f7442w.setVisibility(8);
        } else {
            this.f7420a.setVisibility(0);
            this.f7423d.setVisibility(0);
            this.f7422c.setVisibility(0);
            this.f7430k.setVisibility(0);
            this.f7431l.setVisibility(0);
            this.f7437r.setVisibility(0);
            this.f7438s.setVisibility(0);
            this.f7439t.setVisibility(0);
            this.f7440u.setVisibility(0);
        }
        o(this.B.D0(), false);
        p(this.B.p0(), false);
        this.f7431l.setText(this.B.w());
        this.f7435p.setText(this.B.u0());
        this.f7433n.setText(this.B.x() + "(" + this.B.z() + ")");
        this.f7427h.setText(t4.a0.b(getContext()).versionName);
        this.f7438s.setText(this.F.g0());
        this.f7440u.setText("B(" + this.B.d() + "); S(" + this.B.m0() + "); H(" + this.B.I() + ")");
        r(getResources().getConfiguration().orientation);
        this.f7443x.setSelected(this.B.M());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m(View view) {
        switch (view.getId()) {
            case R.id.kmh_tv /* 2131296930 */:
                p(2, true);
                break;
            case R.id.mph_tv /* 2131297152 */:
                p(0, true);
                break;
            case R.id.ms_tv /* 2131297153 */:
                p(1, true);
                break;
            case R.id.show_the_route_iv /* 2131297546 */:
                ImageView imageView = this.f7443x;
                imageView.setSelected(true ^ imageView.isSelected());
                this.B.r1(this.f7443x.isSelected());
                break;
            case R.id.voice_prompt_iv /* 2131297862 */:
                o(!this.f7425f.isSelected(), true);
                break;
        }
    }

    private void o(boolean z7, boolean z8) {
        this.f7425f.setSelected(z7);
        if (z8) {
            this.B.V1(z7);
        }
    }

    private void p(int i7, boolean z7) {
        if (i7 == 0) {
            this.f7423d.setSelected(true);
            this.f7422c.setSelected(false);
            this.f7421b.setSelected(false);
        } else if (i7 == 1) {
            this.f7423d.setSelected(false);
            this.f7422c.setSelected(true);
            this.f7421b.setSelected(false);
        } else if (i7 == 2) {
            this.f7423d.setSelected(false);
            this.f7422c.setSelected(false);
            this.f7421b.setSelected(true);
        }
        if (z7) {
            this.B.a2(i7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.include_fly_more, viewGroup, false);
        g(viewInflate);
        SettingHelper settingHelperO = SettingHelper.O(getContext());
        this.B = settingHelperO;
        this.E = settingHelperO.h();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getContext());
        this.A = iVarE;
        iVarE.h();
        this.C = r4.c.a(getContext());
        this.F = com.hy.syma.usb.a.e0();
        h();
        Log.i("TAG", "设置页 more onCreateView end");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public void q(String str) {
        TextView textView = this.f7438s;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void r(int i7) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.f7436q);
        if (i7 == 1) {
            constraintSet.setGuidelinePercent(R.id.line_10, 0.0f);
            constraintSet.setGuidelinePercent(R.id.line_90, 1.0f);
        } else {
            constraintSet.setGuidelinePercent(R.id.line_10, 0.05f);
            constraintSet.setGuidelinePercent(R.id.line_90, 0.95f);
        }
        constraintSet.applyTo(this.f7436q);
    }
}
