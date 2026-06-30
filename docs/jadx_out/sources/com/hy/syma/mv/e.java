package com.hy.syma.mv;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentTabHost;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.circularProgressView.CircularProgressView;
import i5.l;
import i5.m;
import i5.n;
import i5.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends u4.a {
    private static int[] J = {R.string.hot, R.string.collection, R.string.film, R.string.laugh, R.string.high_pop, R.string.customs, R.string.foreign, R.string.online_music};
    private l A;
    private r B;
    private o3.i E;
    private View F;
    private View G;
    private View H;
    private View I;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f6097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Guideline f6098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f6099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f6100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f6101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView f6102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImageView f6103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TabWidget f6104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f6105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FrameLayout f6106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ConstraintLayout f6107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FragmentTabHost f6108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f6109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private RecyclerView f6110t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConstraintLayout f6111u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CircularProgressView f6112v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f6113w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private h f6114x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private g f6115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f6116z = new ArrayList();
    private t3.a[] C = {t3.a.Popular_Classic, t3.a.Collection, t3.a.Movie_soundtrack, t3.a.Funny_paragraph, t3.a.Hip_hop_rap, t3.a.Elegant_country, t3.a.Exotic_customs};
    private View[] D = new View[J.length];

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().length() > 0) {
                e.this.f6102l.setVisibility(0);
            } else {
                e.this.f6102l.setVisibility(4);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }

    class b implements TabHost.OnTabChangeListener {
        b() {
        }

        @Override // android.widget.TabHost.OnTabChangeListener
        public void onTabChanged(String str) {
            if (e.this.f6111u.getVisibility() == 0) {
                e.this.f6111u.setVisibility(4);
            }
        }
    }

    class c implements k {
        c() {
        }

        @Override // com.hy.syma.mv.k
        public void a(com.hy.syma.model.l lVar) {
            if (lVar.h()) {
                e.this.f6115y.a(lVar);
            } else {
                e.this.f6115y.f(lVar);
            }
        }

        @Override // com.hy.syma.mv.k
        public void b(int i7, com.hy.syma.model.l lVar) {
        }

        @Override // com.hy.syma.mv.k
        public void c(com.hy.syma.model.l lVar) {
            e.this.f6114x.c(lVar);
            e.this.onDestroy();
        }
    }

    class d implements n {
        d() {
        }

        @Override // i5.n
        public void a(m mVar) {
            char[] charArray = e.this.f6101k.getText().toString().toCharArray();
            List listD = e.this.f6115y.d();
            for (int i7 = 0; i7 < listD.size(); i7++) {
                for (char c8 : charArray) {
                    if (((com.hy.syma.model.l) listD.get(i7)).e().contains(String.valueOf(c8))) {
                        mVar.onNext((com.hy.syma.model.l) listD.get(i7));
                    }
                }
            }
            mVar.onComplete();
        }
    }

    /* JADX INFO: renamed from: com.hy.syma.mv.e$e, reason: collision with other inner class name */
    class C0047e implements r {
        C0047e() {
        }

        @Override // i5.r
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(com.hy.syma.model.l lVar) {
            if (e.this.f6116z.contains(lVar)) {
                return;
            }
            e.this.f6116z.add(lVar);
        }

        @Override // i5.r
        public void onComplete() {
            e.this.f6112v.setVisibility(4);
            e.this.f6113w.setVisibility(4);
            if (e.this.f6116z.size() <= 0) {
                e.this.f6109s.setVisibility(0);
            } else {
                e.this.E.i(e.this.f6116z);
                e.this.E.notifyDataSetChanged();
                e.this.f6110t.setVisibility(0);
            }
            e.this.f6101k.setEnabled(true);
            e.this.f6102l.setEnabled(true);
            e.this.f6099i.setEnabled(true);
        }

        @Override // i5.r
        public void onError(Throwable th) {
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            e.this.f6116z.clear();
            e.this.f6112v.setVisibility(0);
            e.this.f6113w.setVisibility(0);
            e.this.f6110t.setVisibility(4);
            e.this.f6109s.setVisibility(4);
            e.this.f6101k.setEnabled(false);
            e.this.f6102l.setEnabled(false);
            e.this.f6099i.setEnabled(false);
            e.this.f6111u.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void E(View view) {
        int id = view.getId();
        if (id == R.id.delete_img) {
            this.f6101k.setText("");
            this.f6102l.setVisibility(4);
        } else if (id == R.id.music_back_img) {
            dismiss();
        } else if (id == R.id.search_img && this.f6101k.getText().toString().length() > 0) {
            this.A.subscribe(this.B);
        }
    }

    private void v(View view) {
        this.f6097g = (ImageView) view.findViewById(R.id.music_back_img);
        this.f6098h = (Guideline) view.findViewById(R.id.search_line);
        this.f6099i = (ImageView) view.findViewById(R.id.search_img);
        this.f6100j = (ImageView) view.findViewById(R.id.search_line_img);
        this.f6101k = (EditText) view.findViewById(R.id.search_et);
        this.f6102l = (ImageView) view.findViewById(R.id.delete_img);
        this.f6103m = (ImageView) view.findViewById(R.id.music_top_img);
        this.f6104n = (TabWidget) view.findViewById(android.R.id.tabs);
        this.f6105o = view.findViewById(R.id.view_2);
        this.f6106p = (FrameLayout) view.findViewById(android.R.id.tabcontent);
        this.f6107q = (ConstraintLayout) view.findViewById(R.id.mv_layout);
        this.f6108r = (FragmentTabHost) view.findViewById(android.R.id.tabhost);
        this.f6109s = (TextView) view.findViewById(R.id.search_nothing_tv);
        this.f6110t = (RecyclerView) view.findViewById(R.id.search_view);
        this.f6111u = (ConstraintLayout) view.findViewById(R.id.search_layout);
        this.f6112v = (CircularProgressView) view.findViewById(R.id.progress_view);
        this.f6113w = (TextView) view.findViewById(R.id.bottom_tv);
        this.F = view.findViewById(R.id.music_back_img);
        this.G = view.findViewById(R.id.search_img);
        this.H = view.findViewById(R.id.delete_img);
        this.I = view.findViewById(R.id.select_file);
        this.F.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.mv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f6093a.A(view2);
            }
        });
        this.G.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.mv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f6094a.B(view2);
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.mv.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f6095a.D(view2);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.mv.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f6096a.E(view2);
            }
        });
    }

    private void w() {
        this.f6101k.setFocusable(true);
        this.f6101k.setFocusableInTouchMode(true);
        this.f6101k.requestFocus();
        this.f6101k.addTextChangedListener(new a());
    }

    private void y() {
        this.A = l.create(new d());
        this.B = new C0047e();
    }

    private void z() {
        this.f6108r.setup(getActivity(), getChildFragmentManager(), android.R.id.tabcontent);
        int i7 = 0;
        while (i7 < J.length - 1) {
            this.D[i7] = LayoutInflater.from(getActivity()).inflate(R.layout.tab_base, (ViewGroup) null);
            ((TextView) this.D[i7].findViewById(R.id.name_tv)).setText(J[i7]);
            Bundle bundle = new Bundle();
            bundle.putInt("aac_type", this.C[i7].ordinal());
            FragmentTabHost fragmentTabHost = this.f6108r;
            fragmentTabHost.addTab(fragmentTabHost.newTabSpec("sub" + i7).setIndicator(this.D[i7]), f.class, bundle);
            i7++;
        }
        this.D[i7] = LayoutInflater.from(getActivity()).inflate(R.layout.tab_base, (ViewGroup) null);
        ((ImageView) this.D[i7].findViewById(R.id.line_img)).setVisibility(4);
        ((TextView) this.D[i7].findViewById(R.id.name_tv)).setText(J[i7]);
        FragmentTabHost fragmentTabHost2 = this.f6108r;
        fragmentTabHost2.addTab(fragmentTabHost2.newTabSpec("sub" + i7).setIndicator(this.D[i7]), MusicOnlineFragment.class, null);
        this.f6108r.setOnTabChangedListener(new b());
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6114x = h.a();
        this.f6115y = g.c(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_music_home, viewGroup, false);
        v(viewInflate);
        e();
        z();
        x();
        w();
        y();
        return viewInflate;
    }

    @Override // u4.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.hy.syma.helper.g.a(getContext()).b();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public void x() {
        this.E = new o3.i(getActivity(), new ArrayList(), new c());
        this.f6110t.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f6110t.setHasFixedSize(true);
        this.f6110t.setAdapter(this.E);
        this.f6110t.setItemAnimator(null);
        this.E.notifyDataSetChanged();
    }
}
