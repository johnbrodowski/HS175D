package com.hy.syma.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.net.MailTo;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.model.GalleryInfo;
import d4.b0;
import d4.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class FolderActivity extends BaseActivity {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final String f3524v0 = "FolderActivity";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static boolean f3525w0 = true;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static boolean f3526x0 = false;
    private ImageView A;
    private TextView B;
    private ConstraintLayout C;
    private Guideline D;
    private ImageView E;
    private TextView F;
    private ConstraintLayout G;
    private ImageView H;
    private ConstraintLayout I;
    private ImageView J;
    private TextView K;
    private o3.e L;
    private b4.a M;
    private int P;
    private int Q;
    private SettingHelper R;
    private boolean S;
    private d4.u0 U;
    private View W;
    private View X;
    private View Y;
    private View Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f3527a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private View f3528a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f3529b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private View f3530b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f3531c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private View f3532c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f3533d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private View f3534d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f3535e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private View f3536e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f3537f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f3538f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f3539g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private View f3540g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f3541h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f3542h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f3543i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f3544i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Toolbar f3545j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f3546j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TabLayout f3547k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private View f3548k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ViewPager f3549l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private View f3550l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f3551m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private View f3552m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f3553n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private View f3554n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f3555o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private View f3556o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f3557p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View f3558p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ConstraintLayout f3559q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private View f3560q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f3561r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View f3562r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ConstraintLayout f3563s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private View f3564s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f3565t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private View f3566t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConstraintLayout f3567u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private View f3568u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f3569v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f3570w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f3571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f3572y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ConstraintLayout f3573z;
    private boolean N = false;
    private boolean O = false;
    e.InterfaceC0099e T = new b();
    private Handler V = new e();

    class a implements TabLayout.d {
        a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g gVar) {
            if (FolderActivity.this.L == null) {
                Log.e(FolderActivity.f3524v0, "folderPagerAdapter NULL!!");
                return;
            }
            if (FolderActivity.this.L.f() != null && FolderActivity.this.L.f().t()) {
                FolderActivity.this.j1();
            }
            FolderActivity.this.L.h(gVar.g());
            FolderActivity.this.k1(gVar.g());
            if (gVar.g() == 0 && FolderActivity.this.L.f().p() != 3) {
                FolderActivity.this.L.f().J(3);
                FolderActivity.this.L.f().w();
                FolderActivity.this.L.g().setVisibility(FolderActivity.this.L.f().j().size() > 0 ? 0 : 4);
                FolderActivity.this.f3571x.setImageResource(R$drawable.t_12);
                FolderActivity.this.A.setImageResource(R$drawable.t_15);
            }
            FolderActivity.this.q1(0);
            FolderActivity.this.n1(false);
            FolderActivity.this.L.f().K(false);
            FolderActivity.this.L.f().notifyDataSetChanged();
            FolderActivity.this.p1(4);
            FolderActivity.this.o1(4);
            FolderActivity.this.L.g().setVisibility(FolderActivity.this.L.f().k().size() <= 0 ? 0 : 4);
        }
    }

    class b implements e.InterfaceC0099e {
        b() {
        }

        @Override // o3.e.InterfaceC0099e
        public void a(boolean z7, int i7) {
            if (z7) {
                return;
            }
            if (FolderActivity.this.L.f().v()) {
                FolderActivity.this.m1(i7);
                return;
            }
            FolderActivity.this.l1(i7);
            if (FolderActivity.this.L.f().u()) {
                FolderActivity.this.f3539g.setSelected(true);
            } else {
                FolderActivity.this.f3539g.setSelected(false);
            }
        }

        @Override // o3.e.InterfaceC0099e
        public void b(boolean z7) {
            Log.i(FolderActivity.f3524v0, "onChangeDownLoadStatus inDownLoad:" + z7);
            FolderActivity.this.O = z7;
        }

        @Override // o3.e.InterfaceC0099e
        public void c(int i7) {
            if (FolderActivity.this.L.f().v()) {
                return;
            }
            if (FolderActivity.this.L.f().t()) {
                FolderActivity.this.h1(false);
            } else {
                FolderActivity.this.h1(true);
            }
        }
    }

    class c implements f.a {
        c() {
        }

        @Override // d4.f.a
        public void a() {
            Uri uri;
            String[] strArr;
            if (FolderActivity.this.S) {
                uri = Uri.parse("battery-jp@holystone.com");
                strArr = new String[]{"battery-jp@holystone.com"};
            } else {
                uri = Uri.parse("battery@holystone.com");
                strArr = new String[]{"battery@holystone.com"};
            }
            Intent intent = new Intent("android.intent.action.SEND", uri);
            intent.setData(Uri.parse(MailTo.MAILTO_SCHEME));
            intent.setType("message/rfc822");
            intent.putExtra("android.intent.extra.TEXT", FolderActivity.this.getResources().getString(R.string.get_back_centent));
            intent.putExtra("android.intent.extra.EMAIL", strArr);
            intent.putExtra("android.intent.extra.SUBJECT", FolderActivity.this.getResources().getString(R.string.get_back_centent));
            FolderActivity.this.startActivity(Intent.createChooser(intent, "Please choose the email"));
        }

        @Override // d4.f.a
        public void b() {
        }
    }

    class d implements b0.a {
        d() {
        }

        @Override // d4.b0.a
        public void a() {
            FolderActivity.this.L.e();
            FolderActivity.this.q1(0);
            FolderActivity.this.L.f().K(false);
            FolderActivity.this.n1(false);
            FolderActivity.this.p1(4);
        }

        @Override // d4.b0.a
        public void b() {
        }
    }

    class e extends Handler {
        e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
        }
    }

    private void H0(View view) {
        this.f3527a = (ImageView) view.findViewById(R.id.back_img);
        this.f3529b = (TextView) view.findViewById(R.id.photo_tv);
        this.f3531c = (TextView) view.findViewById(R.id.video_tv);
        this.f3533d = (TextView) view.findViewById(R.id.photo_sd_tv);
        this.f3535e = (TextView) view.findViewById(R.id.video_sd_tv);
        this.f3537f = (TextView) view.findViewById(R.id.create_tv);
        this.f3539g = (ImageView) view.findViewById(R.id.select_all_img);
        this.f3541h = (ImageView) view.findViewById(R.id.delete_img);
        this.f3543i = (ImageView) view.findViewById(R.id.cancel_img);
        this.f3545j = (Toolbar) view.findViewById(R.id.tool_bar);
        this.f3547k = (TabLayout) view.findViewById(R.id.tab_layout);
        this.f3549l = (ViewPager) view.findViewById(R.id.view_pager);
        this.f3551m = (TextView) view.findViewById(R.id.create_num_tv);
        this.f3553n = (TextView) view.findViewById(R.id.create_next_tv);
        this.f3555o = (TextView) view.findViewById(R.id.select_tv);
        this.f3557p = (TextView) view.findViewById(R.id.select_all_tv);
        this.f3559q = (ConstraintLayout) view.findViewById(R.id.select_all_layout);
        this.f3561r = (TextView) view.findViewById(R.id.delete_tv);
        this.f3563s = (ConstraintLayout) view.findViewById(R.id.delete_layout);
        this.f3565t = (TextView) view.findViewById(R.id.cancel_tv);
        this.f3567u = (ConstraintLayout) view.findViewById(R.id.cancel_layout);
        this.f3569v = (TextView) view.findViewById(R.id.create_back_tv);
        this.f3570w = (TextView) view.findViewById(R.id.select_back_tv);
        this.f3571x = (ImageView) view.findViewById(R.id.p720_img);
        this.f3572y = (TextView) view.findViewById(R.id.p720_tv);
        this.f3573z = (ConstraintLayout) view.findViewById(R.id.p720_layout);
        this.A = (ImageView) view.findViewById(R.id.k2_img);
        this.B = (TextView) view.findViewById(R.id.k2_tv);
        this.C = (ConstraintLayout) view.findViewById(R.id.k2_layout);
        this.D = (Guideline) view.findViewById(R.id.center_line);
        this.E = (ImageView) view.findViewById(R.id.cancel_create_img);
        this.F = (TextView) view.findViewById(R.id.cancel_create_tv);
        this.G = (ConstraintLayout) view.findViewById(R.id.cancel_create_layout);
        this.H = (ImageView) view.findViewById(R.id.share_img);
        this.I = (ConstraintLayout) view.findViewById(R.id.share_layout);
        this.J = (ImageView) view.findViewById(R.id.getback);
        this.K = (TextView) view.findViewById(R.id.getback_tv);
        this.W = view.findViewById(R.id.select_tv);
        this.X = view.findViewById(R.id.select_all_tv);
        this.Y = view.findViewById(R.id.delete_tv);
        this.Z = view.findViewById(R.id.cancel_tv);
        this.f3528a0 = view.findViewById(R.id.create_back_tv);
        this.f3530b0 = view.findViewById(R.id.select_back_tv);
        this.f3532c0 = view.findViewById(R.id.p720_img);
        this.f3534d0 = view.findViewById(R.id.p720_tv);
        this.f3536e0 = view.findViewById(R.id.k2_img);
        this.f3538f0 = view.findViewById(R.id.k2_tv);
        this.f3540g0 = view.findViewById(R.id.getback);
        this.f3542h0 = view.findViewById(R.id.share_img);
        this.f3544i0 = view.findViewById(R.id.share_tv);
        this.f3546j0 = view.findViewById(R.id.back_img);
        this.f3548k0 = view.findViewById(R.id.delete_img);
        this.f3550l0 = view.findViewById(R.id.cancel_img);
        this.f3552m0 = view.findViewById(R.id.select_all_img);
        this.f3554n0 = view.findViewById(R.id.photo_tv);
        this.f3556o0 = view.findViewById(R.id.video_tv);
        this.f3558p0 = view.findViewById(R.id.photo_sd_tv);
        this.f3560q0 = view.findViewById(R.id.video_sd_tv);
        this.f3562r0 = view.findViewById(R.id.create_tv);
        this.f3564s0 = view.findViewById(R.id.create_next_tv);
        this.f3566t0 = view.findViewById(R.id.cancel_create_img);
        this.f3568u0 = view.findViewById(R.id.cancel_create_tv);
        this.W.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5024a.I0(view2);
            }
        });
        this.X.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5054a.J0(view2);
            }
        });
        this.Y.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5147a.U0(view2);
            }
        });
        this.Z.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5162a.a1(view2);
            }
        });
        this.f3528a0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5178a.b1(view2);
            }
        });
        this.f3530b0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5210a.c1(view2);
            }
        });
        this.f3532c0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5225a.d1(view2);
            }
        });
        this.f3534d0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5240a.e1(view2);
            }
        });
        this.f3536e0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5286a.f1(view2);
            }
        });
        this.f3538f0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5300a.g1(view2);
            }
        });
        this.f3540g0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5194a.K0(view2);
            }
        });
        this.f3542h0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5316a.L0(view2);
            }
        });
        this.f3544i0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5330a.M0(view2);
            }
        });
        this.f3546j0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5345a.N0(view2);
            }
        });
        this.f3548k0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5360a.O0(view2);
            }
        });
        this.f3550l0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5375a.P0(view2);
            }
        });
        this.f3552m0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5391a.Q0(view2);
            }
        });
        this.f3554n0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4976a.R0(view2);
            }
        });
        this.f3556o0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4992a.S0(view2);
            }
        });
        this.f3558p0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5039a.T0(view2);
            }
        });
        this.f3560q0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5070a.V0(view2);
            }
        });
        this.f3562r0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5086a.W0(view2);
            }
        });
        this.f3564s0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5102a.X0(view2);
            }
        });
        this.f3566t0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5118a.Y0(view2);
            }
        });
        this.f3568u0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5131a.Z0(view2);
            }
        });
    }

    private void i1() {
        if (this.L.f().p() != 1) {
            m1(0);
            this.L.f().J(1);
            this.L.f().w();
            this.L.f().K(false);
            this.L.f().notifyDataSetChanged();
            this.L.g().setVisibility(this.L.f().i().size() > 0 ? 4 : 0);
            this.f3571x.setImageResource(R$drawable.t_12);
            this.A.setImageResource(R$drawable.t_15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        q1(0);
        o1(4);
        p1(4);
        this.L.f().H(false);
        this.L.f().G(false);
        if (!this.N) {
            this.L.f().J(3);
            this.L.f().w();
        }
        this.L.f().K(false);
        this.L.f().notifyDataSetChanged();
        if (this.L.f().k().size() == 0) {
            TextView textViewG = this.L.g();
            textViewG.setVisibility(0);
            textViewG.setText(R.string.there_is_nothing);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k1(int i7) {
        if (i7 == 0) {
            this.f3529b.setTextColor(getResources().getColor(R.color.head_read));
            this.f3529b.setTypeface(Typeface.defaultFromStyle(1));
            this.f3531c.setTextColor(getResources().getColor(R.color.white));
            this.f3531c.setTypeface(Typeface.defaultFromStyle(0));
            this.f3533d.setTextColor(getResources().getColor(R.color.white));
            this.f3533d.setTypeface(Typeface.defaultFromStyle(0));
            this.f3535e.setTextColor(getResources().getColor(R.color.white));
            this.f3535e.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        if (i7 == 1) {
            this.f3529b.setTextColor(getResources().getColor(R.color.white));
            this.f3529b.setTypeface(Typeface.defaultFromStyle(0));
            this.f3531c.setTextColor(getResources().getColor(R.color.head_read));
            this.f3531c.setTypeface(Typeface.defaultFromStyle(1));
            this.f3533d.setTextColor(getResources().getColor(R.color.white));
            this.f3533d.setTypeface(Typeface.defaultFromStyle(0));
            this.f3535e.setTextColor(getResources().getColor(R.color.white));
            this.f3535e.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        if (i7 == 2) {
            this.f3529b.setTextColor(getResources().getColor(R.color.white));
            this.f3529b.setTypeface(Typeface.defaultFromStyle(0));
            this.f3531c.setTextColor(getResources().getColor(R.color.white));
            this.f3531c.setTypeface(Typeface.defaultFromStyle(0));
            this.f3533d.setTextColor(getResources().getColor(R.color.head_read));
            this.f3533d.setTypeface(Typeface.defaultFromStyle(1));
            this.f3535e.setTextColor(getResources().getColor(R.color.white));
            this.f3535e.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        if (i7 != 3) {
            return;
        }
        this.f3529b.setTextColor(getResources().getColor(R.color.white));
        this.f3529b.setTypeface(Typeface.defaultFromStyle(0));
        this.f3531c.setTextColor(getResources().getColor(R.color.white));
        this.f3531c.setTypeface(Typeface.defaultFromStyle(0));
        this.f3533d.setTextColor(getResources().getColor(R.color.white));
        this.f3533d.setTypeface(Typeface.defaultFromStyle(0));
        this.f3535e.setTextColor(getResources().getColor(R.color.head_read));
        this.f3535e.setTypeface(Typeface.defaultFromStyle(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1(int i7) {
        this.f3551m.setText(String.format(getResources().getString(R.string.create_num_1), Integer.valueOf(i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m1(int i7) {
        this.f3551m.setText(String.format(getResources().getString(R.string.create_num_2), Integer.valueOf(i7), Integer.valueOf(this.N ? 10 : 3)));
        if (i7 == 0) {
            this.f3553n.setTextColor(getResources().getColor(R.color.white));
        } else {
            this.f3553n.setTextColor(getResources().getColor(R.color.head_read));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o1(int i7) {
        this.f3570w.setVisibility(i7);
        this.G.setVisibility(i7);
        this.I.setVisibility(i7);
        this.f3553n.setVisibility(i7 == 0 ? 0 : 8);
        this.f3573z.setVisibility(i7);
        this.C.setVisibility(i7);
        this.f3571x.setVisibility(4);
        this.f3572y.setVisibility(4);
        this.A.setVisibility(4);
        this.B.setVisibility(4);
        if (this.L.f() != null) {
            this.L.f().H(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void g1(View view) {
        if (this.O) {
        }
        switch (view.getId()) {
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.cancel_create_img /* 2131296455 */:
            case R.id.cancel_create_tv /* 2131296457 */:
                q1(0);
                this.L.f().J(3);
                this.L.f().w();
                this.L.f().K(false);
                this.L.f().notifyDataSetChanged();
                n1(false);
                o1(4);
                if (!this.N) {
                    this.L.f().J(3);
                    this.L.f().w();
                    this.L.g().setVisibility(this.L.f().j().size() <= 0 ? 0 : 4);
                }
                this.f3571x.setImageResource(R$drawable.t_12);
                this.A.setImageResource(R$drawable.t_15);
                break;
            case R.id.cancel_img /* 2131296458 */:
            case R.id.cancel_tv /* 2131296460 */:
                h1(false);
                break;
            case R.id.create_back_tv /* 2131296538 */:
                p1(4);
                o1(0);
                m1(0);
                this.L.f().K(false);
                this.L.f().notifyDataSetChanged();
                break;
            case R.id.delete_img /* 2131296566 */:
            case R.id.delete_tv /* 2131296572 */:
                if (f3525w0) {
                    Log.d(f3524v0, "delete_img :" + this.L.f().n());
                }
                if (this.L.f().n() <= 0) {
                    t4.d0.f(this, R.string.select_files, 0);
                } else {
                    String string = this.L.f().n() > 1 ? getString(R.string.delete_files, Integer.valueOf(this.L.f().n())) : getString(R.string.delete_file);
                    Bundle bundle = new Bundle();
                    bundle.putString("extra_dialog_title_key", string.toString());
                    bundle.putBoolean("extra_dialog_cancelable", false);
                    this.mDialogFactory.c(bundle, new d());
                }
                break;
            case R.id.getback /* 2131296720 */:
                int i7 = this.Q + 1;
                this.Q = i7;
                this.R.S0(i7);
                if (this.Q >= 5) {
                    this.J.setVisibility(8);
                    this.K.setVisibility(8);
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("extra_dialog_title_key", getResources().getString(R.string.get_back_check));
                bundle2.putBoolean("extra_dialog_cancelable", false);
                this.mDialogFactory.b(bundle2, d4.f.k(), new c());
                break;
            case R.id.k2_img /* 2131296927 */:
            case R.id.k2_tv /* 2131296929 */:
                if (this.L.f().p() != 2) {
                    m1(0);
                    this.L.f().J(2);
                    this.L.f().w();
                    this.L.f().K(false);
                    this.L.f().notifyDataSetChanged();
                    this.L.g().setVisibility(this.L.f().h().size() <= 0 ? 0 : 4);
                    this.f3571x.setImageResource(R$drawable.t_15);
                    this.A.setImageResource(R$drawable.t_12);
                }
                break;
            case R.id.p720_img /* 2131297258 */:
            case R.id.p720_tv /* 2131297260 */:
                if (!this.N) {
                    i1();
                }
                break;
            case R.id.photo_sd_tv /* 2131297287 */:
                k1(2);
                this.f3549l.setCurrentItem(2, true);
                break;
            case R.id.photo_tv /* 2131297288 */:
                k1(0);
                this.f3549l.setCurrentItem(0, true);
                break;
            case R.id.select_all_img /* 2131297517 */:
            case R.id.select_all_tv /* 2131297519 */:
                if (this.L.f().u()) {
                    this.L.f().K(false);
                    this.L.f().notifyDataSetChanged();
                    this.f3539g.setSelected(false);
                } else {
                    this.L.f().K(true);
                    this.f3539g.setSelected(true);
                    this.L.f().notifyDataSetChanged();
                }
                l1(this.L.f().n());
                break;
            case R.id.select_back_tv /* 2131297520 */:
                o1(4);
                p1(0);
                l1(0);
                this.L.f().J(3);
                this.L.g().setVisibility(this.L.f().k().size() <= 0 ? 0 : 4);
                this.L.f().w();
                this.L.f().K(false);
                this.L.f().notifyDataSetChanged();
                break;
            case R.id.select_tv /* 2131297525 */:
                h1(true);
                break;
            case R.id.share_img /* 2131297535 */:
            case R.id.share_tv /* 2131297537 */:
                if (this.L.f().n() > 9) {
                    t4.d0.e(this, R.string.share_max_9);
                } else if (this.L.f().n() > 0) {
                    ArrayList arrayListO = this.L.f().o();
                    Iterator it = arrayListO.iterator();
                    while (it.hasNext()) {
                        if (!new File(((GalleryInfo) it.next()).D()).exists()) {
                            t4.d0.e(this, R.string.not_download);
                            break;
                        }
                    }
                    h1(false);
                    Intent intent = new Intent(this, (Class<?>) ShareActivity.class);
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("image_index", -1);
                    intent.putExtras(bundle3);
                    com.hy.syma.helper.c.c().d(arrayListO);
                    startActivity(intent);
                }
                break;
            case R.id.video_sd_tv /* 2131297833 */:
                k1(3);
                this.f3549l.setCurrentItem(3, true);
                break;
            case R.id.video_tv /* 2131297835 */:
                k1(1);
                this.f3549l.setCurrentItem(1, true);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p1(int i7) {
        this.f3559q.setVisibility(i7);
        this.f3563s.setVisibility(i7);
        this.f3567u.setVisibility(i7);
        this.f3569v.setVisibility(i7);
        this.I.setVisibility(i7);
        this.f3539g.setSelected(false);
        if (this.L.f() != null) {
            this.L.f().H(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(int i7) {
        this.f3537f.setVisibility(i7);
        this.f3555o.setVisibility(i7);
    }

    public void h1(boolean z7) {
        if (z7) {
            q1(4);
            p1(0);
            n1(true);
            l1(0);
            return;
        }
        q1(0);
        this.L.f().K(false);
        n1(false);
        p1(4);
    }

    public void n1(boolean z7) {
        this.L.f().G(z7);
        this.L.f().notifyDataSetChanged();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Log.i(f3524v0, "onBackPressed downLoad:" + this.O);
        if (this.O) {
            return;
        }
        if (this.L.f().t()) {
            j1();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_folder);
        H0(getWindow().getDecorView());
        this.M = b4.a.n();
        this.L = new o3.e(getSupportFragmentManager(), this.T, false);
        SettingHelper settingHelperO = SettingHelper.O(this);
        this.R = settingHelperO;
        this.S = Locale.forLanguageTag(settingHelperO.Q()).equals(Locale.JAPANESE);
        this.f3547k.setTabGravity(0);
        this.f3547k.setTabMode(0);
        this.f3549l.setOffscreenPageLimit(3);
        this.f3549l.setAdapter(this.L);
        this.f3547k.setupWithViewPager(this.f3549l);
        this.f3529b.setSelected(true);
        this.f3531c.setSelected(false);
        this.f3547k.d(new a());
        this.P = this.R.l0();
        this.Q = this.R.k();
        k1(0);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.M.p();
        this.V.removeCallbacksAndMessages(null);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.M.s(null);
        d4.u0 u0Var = this.U;
        if (u0Var != null && u0Var.isVisible() && f3526x0) {
            this.V.sendEmptyMessage(0);
        }
    }
}
