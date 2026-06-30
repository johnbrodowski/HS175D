package d4;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import d4.b1;
import d4.s0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f7349b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TabLayout f7351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ViewPager f7352e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f f7355h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ConstraintLayout f7358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f7359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f7360m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private s0.x f7364q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f7366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f7367t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f7368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f7369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FragmentStatePagerAdapter f7370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    FragmentActivity f7371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageView f7372y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f7373z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7348a = "MainFlySetFragment";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f7350c = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7365r = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    s0 f7356i = new s0();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    d4.c f7357j = new d4.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a1 f7353f = new a1();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    k0 f7354g = new k0();

    class a implements View.OnKeyListener {
        a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i7, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 1 || i7 != 4) {
                return false;
            }
            e0.this.j();
            return true;
        }
    }

    class b implements b1.a {
        b() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                f fVar = e0.this.f7355h;
                if (fVar != null) {
                    fVar.onClose();
                }
                e0.this.f7356i.T();
            }
            b1Var.dismiss();
            e0.this.e();
        }
    }

    class c extends FragmentStatePagerAdapter {
        c(FragmentManager fragmentManager, int i7) {
            super(fragmentManager, i7);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            Log.i("MainFlySetFragment", "设置页 Adapter getCount");
            return e0.this.f7350c.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i7) {
            Log.i("MainFlySetFragment", "设置页 Adapter getItem：" + i7);
            return (Fragment) e0.this.f7350c.get(i7);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i7) {
            Log.i("MainFlySetFragment", "设置页 Adapter getPageTitle");
            return e0.this.f7349b[i7];
        }
    }

    class d extends FragmentStatePagerAdapter {
        d(FragmentManager fragmentManager, int i7) {
            super(fragmentManager, i7);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            Log.i("MainFlySetFragment", "设置页 Adapter getCount");
            return e0.this.f7350c.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i7) {
            Log.i("MainFlySetFragment", "设置页 Adapter getItem：" + i7);
            return (Fragment) e0.this.f7350c.get(i7);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i7) {
            Log.i("MainFlySetFragment", "设置页 Adapter getPageTitle");
            return e0.this.f7349b[i7];
        }
    }

    public interface e {
        boolean a(int i7, int i8);
    }

    public interface f {
        void a();

        void onClose();
    }

    public e0(FragmentActivity fragmentActivity) {
        this.f7371x = fragmentActivity;
    }

    private void f() {
        this.f7350c.clear();
        if (this.f7367t == null) {
            this.f7349b = new String[]{this.f7371x.getResources().getString(R.string.parameter), this.f7371x.getResources().getString(R.string.track), this.f7371x.getResources().getString(R.string.more)};
        } else {
            this.f7349b = new String[]{this.f7371x.getResources().getString(R.string.parameter), this.f7371x.getResources().getString(R.string.frequency_select), this.f7371x.getResources().getString(R.string.track), this.f7371x.getResources().getString(R.string.more)};
        }
        this.f7356i.W(this.f7355h);
        this.f7356i.Z(this.f7364q);
        this.f7350c.add(this.f7356i);
        List list = this.f7367t;
        if (list != null) {
            this.f7357j.l(list);
            this.f7357j.k(this.f7368u);
            this.f7357j.j(this.f7366s);
            this.f7350c.add(this.f7357j);
        }
        this.f7353f.x(this.f7355h);
        this.f7350c.add(this.f7353f);
        this.f7350c.add(this.f7354g);
        this.f7352e.setOffscreenPageLimit(3);
        c cVar = new c(this.f7371x.getSupportFragmentManager(), 1);
        this.f7370w = cVar;
        this.f7352e.setAdapter(cVar);
        this.f7351d.K(this.f7352e, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        j();
    }

    public void e() {
        this.f7369v.setVisibility(8);
    }

    public View i(View view) {
        Log.i("MainFlySetFragment", "设置页 onCreateView");
        this.f7369v = view;
        this.f7351d = (TabLayout) view.findViewById(R.id.tab_layout);
        this.f7352e = (ViewPager) view.findViewById(R.id.view_pager);
        this.f7358k = (ConstraintLayout) view;
        this.f7372y = (ImageView) view.findViewById(R.id.back_img);
        this.f7373z = (ImageView) view.findViewById(R.id.back2_img);
        this.f7372y.setOnClickListener(new View.OnClickListener() { // from class: d4.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7342a.g(view2);
            }
        });
        this.f7373z.setOnClickListener(new View.OnClickListener() { // from class: d4.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7345a.h(view2);
            }
        });
        Log.i("MainFlySetFragment", "设置页 onCreateView init start");
        f();
        Log.i("MainFlySetFragment", "设置页 onCreateView init end");
        s(this.f7371x.getResources().getConfiguration().orientation);
        view.setOnKeyListener(new a());
        Log.i("MainFlySetFragment", "设置页 onCreateView end");
        return view;
    }

    public void j() {
        if (SettingHelper.O(this.f7371x).y().equals("LG")) {
            b1.e(this.f7371x, R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new b()).h(this.f7371x.getString(R.string.save_set), R.id.content_tv).i();
            return;
        }
        f fVar = this.f7355h;
        if (fVar != null) {
            fVar.onClose();
        }
        this.f7356i.T();
        e();
    }

    public void k(Bundle bundle) {
        Log.i("MainFlySetFragment", "设置页 onCreate");
        this.f7361n = bundle.getInt("extra_dialog_record_index");
        this.f7362o = bundle.getInt("extra_dialog_steam_index");
        this.f7359l = bundle.getStringArrayList("extra_dialog_record_data");
        this.f7360m = bundle.getStringArrayList("extra_dialog_steam_data");
        this.f7363p = bundle.getInt("EXTRA_DIALOG_RATIO_INDEX");
        this.f7365r = bundle.getBoolean("EXTRA_DIALOG_SHOW_UPDATE_HOME_KEY");
        s0 s0Var = this.f7356i;
        if (s0Var != null) {
            s0Var.b0(this.f7359l);
            this.f7356i.X(this.f7360m);
            this.f7356i.c0(this.f7361n);
            this.f7356i.a0(this.f7363p);
            this.f7356i.d0(this.f7365r);
            this.f7356i.e0(this.f7362o);
        }
        Log.i("MainFlySetFragment", "设置页 onCreate end" + this.f7359l);
    }

    public void l(e eVar) {
        this.f7366s = eVar;
        d4.c cVar = this.f7357j;
        if (cVar != null) {
            cVar.j(eVar);
        }
    }

    public void m(int i7) {
        this.f7368u = i7;
        d4.c cVar = this.f7357j;
        if (cVar != null) {
            cVar.k(i7);
        }
    }

    public void n(List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("setChannelList ");
        sb.append(list == null ? "0" : Integer.valueOf(list.size()));
        Log.i("MainFlySetFragment", sb.toString());
        d4.c cVar = this.f7357j;
        if (cVar != null) {
            cVar.l(list);
            this.f7357j.k(this.f7368u);
            this.f7357j.j(this.f7366s);
        }
        if (this.f7367t != null || list == null) {
            return;
        }
        this.f7367t = list;
        this.f7349b = new String[]{this.f7371x.getResources().getString(R.string.parameter), this.f7371x.getResources().getString(R.string.frequency_select), this.f7371x.getResources().getString(R.string.track), this.f7371x.getResources().getString(R.string.more)};
        if (!this.f7350c.contains(this.f7357j)) {
            this.f7350c.add(1, this.f7357j);
        }
        d dVar = new d(this.f7371x.getSupportFragmentManager(), 1);
        this.f7370w = dVar;
        this.f7352e.setAdapter(dVar);
        this.f7351d.K(this.f7352e, false);
    }

    public void o(f fVar) {
        this.f7355h = fVar;
        a1 a1Var = this.f7353f;
        if (a1Var != null) {
            a1Var.x(fVar);
        }
        s0 s0Var = this.f7356i;
        if (s0Var != null) {
            s0Var.W(fVar);
        }
    }

    public void p(s0.x xVar) {
        this.f7364q = xVar;
        s0 s0Var = this.f7356i;
        if (s0Var != null) {
            s0Var.Z(xVar);
        }
    }

    public void q() {
        this.f7356i.R();
        this.f7369v.setVisibility(0);
    }

    public void r(String str) {
        k0 k0Var = this.f7354g;
        if (k0Var != null) {
            k0Var.q(str);
        }
    }

    public void s(int i7) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.f7358k);
        if (i7 == 1) {
            constraintSet.setGuidelinePercent(R.id.line1, 0.0f);
            constraintSet.setGuidelinePercent(R.id.line2, 0.9f);
            constraintSet.setVisibility(R.id.back_img, 4);
            constraintSet.setVisibility(R.id.back2_img, 0);
            this.f7351d.setTabMode(0);
        } else {
            constraintSet.setGuidelinePercent(R.id.line1, 0.2f);
            constraintSet.setGuidelinePercent(R.id.line2, 0.8f);
            constraintSet.setVisibility(R.id.back_img, 0);
            constraintSet.setVisibility(R.id.back2_img, 4);
            this.f7351d.setTabMode(2);
        }
        constraintSet.applyTo(this.f7358k);
    }
}
