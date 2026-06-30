package com.hy.syma.activity2.language;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.activity.LauncherActivity;
import com.hy.syma.helper.SettingHelper;
import java.util.ArrayList;
import k3.l;
import o3.g;

/* JADX INFO: loaded from: classes.dex */
public class LanguageActivity extends BaseActivity {
    private TextView A;
    private ImageView B;
    private ConstraintLayout C;
    private CardView D;
    private Guideline E;
    private ImageView F;
    private TextView G;
    private CardView H;
    private Guideline I;
    private ImageView J;
    private TextView K;
    private CardView L;
    private RecyclerView M;
    private CardView N;
    private SettingHelper O;
    private g P;
    private View S;
    private View T;
    private View U;
    private View V;
    private View W;
    private View X;
    private View Y;
    private View Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private View f5461a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f5462b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private View f5463b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f5464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Guideline f5465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Guideline f5466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f5467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f5468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CardView f5469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Guideline f5470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Guideline f5471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f5472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f5473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CardView f5474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Guideline f5475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f5476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f5477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f5478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CardView f5479r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Guideline f5480s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f5481t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f5482u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f5483v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f5484w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f5485x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f5486y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f5487z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5460a = "LanguageActivity";
    private int Q = 0;
    private boolean R = false;

    private void f0(View view) {
        this.f5462b = (ImageView) view.findViewById(R.id.back_img);
        this.f5464c = (TextView) view.findViewById(R.id.title_tv);
        this.f5465d = (Guideline) view.findViewById(R.id.line_h_12);
        this.f5466e = (Guideline) view.findViewById(R.id.line_s_v_852);
        this.f5467f = (ImageView) view.findViewById(R.id.sound_img);
        this.f5468g = (TextView) view.findViewById(R.id.sound_tv);
        this.f5469h = (CardView) view.findViewById(R.id.sound_card_view);
        this.f5470i = (Guideline) view.findViewById(R.id.line_v_88);
        this.f5471j = (Guideline) view.findViewById(R.id.line_s_v_851);
        this.f5472k = (ImageView) view.findViewById(R.id.attitude_img);
        this.f5473l = (TextView) view.findViewById(R.id.attitude_tv);
        this.f5474m = (CardView) view.findViewById(R.id.attitude_card_view);
        this.f5475n = (Guideline) view.findViewById(R.id.line_s_v_85);
        this.f5476o = (ImageView) view.findViewById(R.id.language_img);
        this.f5477p = (TextView) view.findViewById(R.id.language_choose_tv);
        this.f5478q = (TextView) view.findViewById(R.id.language_tv);
        this.f5479r = (CardView) view.findViewById(R.id.language_card_view);
        this.f5480s = (Guideline) view.findViewById(R.id.line_s_v_853);
        this.f5481t = (ImageView) view.findViewById(R.id.voice_tip_img);
        this.f5482u = (TextView) view.findViewById(R.id.voice_tip_tv);
        this.f5483v = (ImageView) view.findViewById(R.id.voice_tip_bottom_img);
        this.f5484w = (TextView) view.findViewById(R.id.voice_chinese_tv);
        this.f5485x = (ImageView) view.findViewById(R.id.voice_chinese_img);
        this.f5486y = (TextView) view.findViewById(R.id.voice_cantonese_tv);
        this.f5487z = (ImageView) view.findViewById(R.id.voice_cantonese_img);
        this.A = (TextView) view.findViewById(R.id.voice_english_tv);
        this.B = (ImageView) view.findViewById(R.id.voice_english_img);
        this.C = (ConstraintLayout) view.findViewById(R.id.voice_tip_layout);
        this.D = (CardView) view.findViewById(R.id.voice_tip_card_view);
        this.E = (Guideline) view.findViewById(R.id.line_s_v_8521);
        this.F = (ImageView) view.findViewById(R.id.screen_img);
        this.G = (TextView) view.findViewById(R.id.screen_tv);
        this.H = (CardView) view.findViewById(R.id.screen_card_view);
        this.I = (Guideline) view.findViewById(R.id.line_s_v_8522);
        this.J = (ImageView) view.findViewById(R.id.sensor_screen_img);
        this.K = (TextView) view.findViewById(R.id.sensor_screen_tv);
        this.L = (CardView) view.findViewById(R.id.sensor_screen_card_view);
        this.M = (RecyclerView) view.findViewById(R.id.language_list_rv);
        this.N = (CardView) view.findViewById(R.id.language_list_card_view);
        this.S = view.findViewById(R.id.back_img);
        this.T = view.findViewById(R.id.sound_img);
        this.U = view.findViewById(R.id.language_card_view);
        this.V = view.findViewById(R.id.voice_tip_img);
        this.W = view.findViewById(R.id.voice_chinese_tv);
        this.X = view.findViewById(R.id.voice_chinese_img);
        this.Y = view.findViewById(R.id.voice_cantonese_tv);
        this.Z = view.findViewById(R.id.voice_cantonese_img);
        this.f5461a0 = view.findViewById(R.id.voice_english_tv);
        this.f5463b0 = view.findViewById(R.id.voice_english_img);
        this.S.setOnClickListener(new View.OnClickListener() { // from class: k3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8734a.j0(view2);
            }
        });
        this.T.setOnClickListener(new View.OnClickListener() { // from class: k3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8735a.l0(view2);
            }
        });
        this.U.setOnClickListener(new View.OnClickListener() { // from class: k3.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8736a.m0(view2);
            }
        });
        this.V.setOnClickListener(new View.OnClickListener() { // from class: k3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8737a.n0(view2);
            }
        });
        this.W.setOnClickListener(new View.OnClickListener() { // from class: k3.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8738a.o0(view2);
            }
        });
        this.X.setOnClickListener(new View.OnClickListener() { // from class: k3.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8739a.p0(view2);
            }
        });
        this.Y.setOnClickListener(new View.OnClickListener() { // from class: k3.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8740a.q0(view2);
            }
        });
        this.Z.setOnClickListener(new View.OnClickListener() { // from class: k3.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8741a.r0(view2);
            }
        });
        this.f5461a0.setOnClickListener(new View.OnClickListener() { // from class: k3.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8742a.s0(view2);
            }
        });
        this.f5463b0.setOnClickListener(new View.OnClickListener() { // from class: k3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8733a.k0(view2);
            }
        });
    }

    private void g0() {
        Intent intent = new Intent();
        intent.setClass(this, LauncherActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }

    private void h0() {
        ArrayList arrayList = new ArrayList();
        String strQ = this.O.Q();
        boolean zIsEmpty = TextUtils.isEmpty(strQ);
        if (zIsEmpty) {
            this.f5477p.setText(R.string.auto);
        }
        int iOrdinal = 0;
        for (l lVar : l.values()) {
            arrayList.add(lVar);
            if (!zIsEmpty && !lVar.equals(l.AUTO) && lVar.b().getLanguage().equals(strQ)) {
                this.f5477p.setText(lVar.c());
                iOrdinal = lVar.ordinal();
            }
        }
        g gVar = new g(arrayList, this, new g.b() { // from class: k3.a
            @Override // o3.g.b
            public final void a(View view, int i7) {
                this.f8732a.t0(view, i7);
            }
        });
        this.P = gVar;
        gVar.d(iOrdinal);
        this.M.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.M.setItemAnimator(null);
        this.M.setAdapter(this.P);
    }

    private void i0() {
        boolean zD0 = this.O.D0();
        this.R = zD0;
        this.f5481t.setSelected(zD0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void s0(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.language_card_view /* 2131296934 */:
                if (this.N.getVisibility() != 0) {
                    this.N.setVisibility(0);
                    this.f5476o.setImageResource(R$drawable.xiala);
                } else {
                    this.N.setVisibility(4);
                    this.f5476o.setImageResource(R$drawable.xiala1);
                }
                break;
            case R.id.sound_img /* 2131297568 */:
                this.O.U1(!this.f5467f.isSelected());
                u0();
                break;
            case R.id.voice_tip_img /* 2131297868 */:
                boolean z7 = !this.R;
                this.R = z7;
                this.f5481t.setSelected(z7);
                break;
            default:
                switch (id) {
                    case R.id.voice_cantonese_img /* 2131297852 */:
                    case R.id.voice_cantonese_tv /* 2131297853 */:
                        this.Q = 1;
                        v0();
                        break;
                    case R.id.voice_chinese_img /* 2131297854 */:
                    case R.id.voice_chinese_tv /* 2131297855 */:
                        this.Q = 0;
                        v0();
                        break;
                    case R.id.voice_english_img /* 2131297856 */:
                    case R.id.voice_english_tv /* 2131297857 */:
                        this.Q = 2;
                        v0();
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(View view, int i7) {
        if (((l) this.P.a().get(i7)).b() != null) {
            this.O.u1(((l) this.P.a().get(i7)).b().getLanguage());
        } else {
            this.O.u1("");
        }
        this.f5477p.setText(((l) this.P.a().get(i7)).c());
        g0();
    }

    private void u0() {
        if (this.O.C0()) {
            this.f5467f.setSelected(true);
        } else {
            this.f5467f.setSelected(false);
        }
    }

    private void v0() {
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_language);
        f0(getWindow().getDecorView());
        this.f5464c.setText(R.string.language);
        this.O = SettingHelper.O(this);
        i0();
        h0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.R != this.O.D0()) {
            this.O.V1(this.R);
        }
    }
}
