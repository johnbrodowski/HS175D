package com.hy.syma.activity2;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.BuildConfig;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.activity.SystemLogActivity;
import com.hy.syma.activity2.avatar.AvatarChangeActivity;
import com.hy.syma.activity2.language.LanguageActivity;
import com.hy.syma.activity2.login.LoginActivity;
import com.hy.syma.activity2.recover.RecoverPlaneActivity;
import com.hy.syma.helper.SettingHelper;
import d4.b1;
import java.util.ArrayList;
import t4.c0;
import t4.d0;

/* JADX INFO: loaded from: classes.dex */
public class CenterActivity extends BaseActivity implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f5405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f5406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f5407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f5408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f5409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f5410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f5411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f5412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f5413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f5414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f5415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SettingHelper f5416l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList f5418n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f5420p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f5421q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f5422r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f5423s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f5424t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f5425u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f5426v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f5427w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f5428x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f5429y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f5417m = z3.a.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5419o = 0;

    class a implements b1.a {
        a() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, b1 b1Var) {
            if (i7 == R.id.cancel_tv) {
                b1Var.dismiss();
                return;
            }
            if (i7 != R.id.submit_tv) {
                return;
            }
            b1Var.dismiss();
            CenterActivity.this.f5416l.z1(false);
            CenterActivity.this.f5416l.d2("");
            CenterActivity.this.f5416l.V0("");
            Intent intent = new Intent(CenterActivity.this, (Class<?>) LoginActivity.class);
            intent.putExtra("extra_login_LAUNCH", true);
            CenterActivity.this.startActivity(intent);
            HyApplication.h().n();
        }
    }

    private void f0(View view) {
        this.f5405a = (ImageView) view.findViewById(R.id.back_img);
        this.f5406b = (ImageView) view.findViewById(R.id.avatar_img);
        this.f5407c = (TextView) view.findViewById(R.id.user_name_tv);
        this.f5408d = (TextView) view.findViewById(R.id.login_tv);
        this.f5409e = (TextView) view.findViewById(R.id.title_tv);
        this.f5410f = (TextView) view.findViewById(R.id.flight_recode_tv);
        this.f5411g = (ImageView) view.findViewById(R.id.clear_cash_img);
        this.f5412h = (TextView) view.findViewById(R.id.recover_plane_tv);
        this.f5413i = (TextView) view.findViewById(R.id.logout_tv);
        this.f5414j = (TextView) view.findViewById(R.id.version_tv);
        this.f5415k = (ImageView) view.findViewById(R.id.logout_img);
        this.f5420p = view.findViewById(R.id.avatar_img);
        this.f5421q = view.findViewById(R.id.flight_recode_tv);
        this.f5422r = view.findViewById(R.id.clear_cash_img);
        this.f5423s = view.findViewById(R.id.recover_plane_tv);
        this.f5424t = view.findViewById(R.id.help_and_feedback_tv);
        this.f5425u = view.findViewById(R.id.language_tv);
        this.f5426v = view.findViewById(R.id.login_tv);
        this.f5427w = view.findViewById(R.id.logout_img);
        this.f5428x = view.findViewById(R.id.logout_tv);
        this.f5429y = view.findViewById(R.id.back_img);
        this.f5420p.setOnClickListener(new View.OnClickListener() { // from class: i3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8491a.j0(view2);
            }
        });
        this.f5421q.setOnClickListener(new View.OnClickListener() { // from class: i3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8492a.k0(view2);
            }
        });
        this.f5422r.setOnClickListener(new View.OnClickListener() { // from class: i3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8493a.l0(view2);
            }
        });
        this.f5423s.setOnClickListener(new View.OnClickListener() { // from class: i3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8494a.m0(view2);
            }
        });
        this.f5424t.setOnClickListener(new View.OnClickListener() { // from class: i3.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8495a.n0(view2);
            }
        });
        this.f5425u.setOnClickListener(new View.OnClickListener() { // from class: i3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8496a.o0(view2);
            }
        });
        this.f5426v.setOnClickListener(new View.OnClickListener() { // from class: i3.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8497a.p0(view2);
            }
        });
        this.f5427w.setOnClickListener(new View.OnClickListener() { // from class: i3.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8498a.q0(view2);
            }
        });
        this.f5428x.setOnClickListener(new View.OnClickListener() { // from class: i3.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8499a.r0(view2);
            }
        });
        this.f5429y.setOnClickListener(new View.OnClickListener() { // from class: i3.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8500a.s0(view2);
            }
        });
    }

    private String g0() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e8) {
            e8.printStackTrace();
            return BuildConfig.VERSION_NAME;
        }
    }

    private int h0(int i7) {
        return this.f5417m[i7];
    }

    private void i0() {
        this.f5416l.Z().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void s0(View view) {
        switch (view.getId()) {
            case R.id.avatar_img /* 2131296392 */:
                if (!this.f5416l.y0()) {
                    d0.e(this, R.string.no_login);
                } else {
                    startActivity(new Intent(this, (Class<?>) AvatarChangeActivity.class));
                }
                break;
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.clear_cash_img /* 2131296506 */:
                u0(!this.f5411g.isSelected(), true);
                break;
            case R.id.flight_recode_tv /* 2131296684 */:
                Log.d("onBackPressed", "onBackPressed:flight_recode_tv ");
                startActivity(new Intent(this, (Class<?>) SystemLogActivity.class));
                break;
            case R.id.language_tv /* 2131296942 */:
                startActivity(new Intent(this, (Class<?>) LanguageActivity.class));
                break;
            case R.id.login_tv /* 2131297035 */:
                v0();
                break;
            case R.id.logout_img /* 2131297039 */:
            case R.id.logout_tv /* 2131297040 */:
                b1.e(this, R.layout.dialog_logout, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new a()).i();
                break;
            case R.id.recover_plane_tv /* 2131297357 */:
                startActivity(new Intent(this, (Class<?>) RecoverPlaneActivity.class));
                break;
        }
    }

    private void t0(int i7) {
        for (int i8 = 0; i8 < this.f5418n.size(); i8++) {
            if (i8 == i7) {
                ((ImageView) this.f5418n.get(i8)).setSelected(true);
            } else {
                ((ImageView) this.f5418n.get(i8)).setSelected(false);
            }
        }
    }

    private void u0(boolean z7, boolean z8) {
        this.f5411g.setSelected(z7);
        if (z8) {
            this.f5416l.P1(z7);
        }
    }

    private void v0() {
        Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
        intent.putExtra("extra_login_LAUNCH_back", true);
        startActivity(intent);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_center);
        f0(getWindow().getDecorView());
        this.f5416l = SettingHelper.O(this);
        i0();
        this.f5409e.setText(R.string.self);
        this.f5414j.setText(g0());
        u0(this.f5416l.j0(), false);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i7) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i7, float f7, int i8) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i7) {
        t0(i7);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.f5416l.y0()) {
            this.f5407c.setText(R.string.center_not_logged_in);
            this.f5408d.setEnabled(true);
            this.f5406b.setImageResource(h0(0));
            this.f5413i.setVisibility(8);
            this.f5415k.setVisibility(8);
            return;
        }
        this.f5408d.setBackground(null);
        this.f5408d.setText(String.format(getResources().getString(R.string.add_day), Integer.valueOf(c0.k(this.f5416l.o()))));
        this.f5408d.setCompoundDrawablePadding(0);
        this.f5408d.setEnabled(false);
        this.f5407c.setText(this.f5416l.r0());
        this.f5407c.setVisibility(0);
        this.f5406b.setImageResource(h0(this.f5416l.c()));
        this.f5413i.setVisibility(0);
        this.f5415k.setVisibility(0);
    }
}
