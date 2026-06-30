package com.hy.syma.mv;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.model.l;

/* JADX INFO: loaded from: classes.dex */
public class f extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f6122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f6123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f6124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o3.i f6125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6126e;

    class a implements k {
        a() {
        }

        @Override // com.hy.syma.mv.k
        public void a(l lVar) {
            if (lVar.h()) {
                f.this.f6124c.a(lVar);
            } else {
                f.this.f6124c.f(lVar);
            }
        }

        @Override // com.hy.syma.mv.k
        public void b(int i7, l lVar) {
        }

        @Override // com.hy.syma.mv.k
        public void c(l lVar) {
            f.this.f6123b.c(lVar);
        }
    }

    private void d(View view) {
        this.f6122a = (RecyclerView) view.findViewById(R.id.mv_music_view);
    }

    public void e() {
        this.f6126e = getArguments().getInt("aac_type");
        this.f6125d = new o3.i(getActivity(), this.f6124c.b(this.f6126e), new a());
        this.f6122a.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f6122a.setHasFixedSize(true);
        this.f6122a.setAdapter(this.f6125d);
        this.f6122a.setItemAnimator(null);
        this.f6125d.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6123b = h.a();
        this.f6124c = g.c(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_music_base, viewGroup, false);
        d(viewInflate);
        e();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f6124c.g(this.f6126e, this.f6125d.f());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6125d.i(this.f6124c.b(this.f6126e));
        this.f6125d.notifyDataSetChanged();
        Log.i("onResume", "type: " + this.f6126e + " " + this.f6125d.f().size());
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z7) {
        super.setUserVisibleHint(z7);
        Log.i("onResume", "type: " + z7 + " " + this.f6126e);
    }
}
