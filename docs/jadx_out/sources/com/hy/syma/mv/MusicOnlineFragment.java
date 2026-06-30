package com.hy.syma.mv;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hy.hs_fly2.R;
import com.hy.syma.circularProgressView.CircularProgressView;
import com.hy.syma.model.l;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.libsdl.app.MusicInfo;
import org.libsdl.app.MusicInfoService;
import rx.Subscriber;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;
import t4.d0;

/* JADX INFO: loaded from: classes.dex */
public class MusicOnlineFragment extends Fragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f6067p = "MusicOnlineFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f6068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircularProgressView f6069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f6070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f6071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f6072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f6073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i4.e f6074g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o3.i f6076i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Subscription f6079l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f6082o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6075h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6077j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6078k = 20;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Handler f6080m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i4.d f6081n = new i4.d(new b());

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 != 0) {
                if (i7 != 1) {
                    return;
                }
                MusicOnlineFragment.this.f6069b.setVisibility(4);
                MusicOnlineFragment.this.f6070c.setVisibility(4);
                MusicOnlineFragment.this.f6071d.setVisibility(0);
                return;
            }
            Object obj = message.obj;
            if (obj != null) {
                List list = (List) obj;
                MusicOnlineFragment.this.f6076i.i(list);
                MusicOnlineFragment.this.f6076i.notifyDataSetChanged();
                MusicOnlineFragment.this.f6073f.h(list);
                MusicOnlineFragment.this.f6069b.setVisibility(4);
                MusicOnlineFragment.this.f6070c.setVisibility(4);
                MusicOnlineFragment.this.f6071d.setVisibility(4);
            }
        }
    }

    class b implements i4.b {
        b() {
        }

        @Override // i4.b
        public void a(int i7) {
            Log.w(MusicOnlineFragment.f6067p, "DownloadListener progress = " + i7);
        }

        @Override // i4.b
        public void onStart() {
            Log.w(MusicOnlineFragment.f6067p, "DownloadListener onStart = ");
        }
    }

    class c extends Subscriber {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f6088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f6090c;

        c(l lVar, String str, int i7) {
            this.f6088a = lVar;
            this.f6089b = str;
            this.f6090c = i7;
        }

        @Override // rx.Observer
        public void onCompleted() {
            Log.w(MusicOnlineFragment.f6067p, "onCompleted = ");
            this.f6088a.m(this.f6089b);
            MusicOnlineFragment.this.f6076i.notifyItemChanged(this.f6090c, this.f6088a);
            MusicOnlineFragment.this.f6069b.setVisibility(4);
            MusicOnlineFragment.this.f6070c.setVisibility(4);
            MusicOnlineFragment.this.f6068a.setEnabled(true);
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            Log.w(MusicOnlineFragment.f6067p, "onError = " + th.toString());
            MusicOnlineFragment.this.f6069b.setVisibility(4);
            MusicOnlineFragment.this.f6070c.setVisibility(4);
            d0.e(MusicOnlineFragment.this.getActivity(), R.string.check_internet);
            MusicOnlineFragment.this.f6068a.setEnabled(true);
        }

        @Override // rx.Observer
        public void onNext(Object obj) {
            Log.w(MusicOnlineFragment.f6067p, "onNext = " + obj);
        }
    }

    class d implements k {
        d() {
        }

        @Override // com.hy.syma.mv.k
        public void a(l lVar) {
            if (lVar.h()) {
                MusicOnlineFragment.this.f6073f.a(lVar);
            } else {
                MusicOnlineFragment.this.f6073f.f(lVar);
            }
        }

        @Override // com.hy.syma.mv.k
        public void b(int i7, l lVar) {
            MusicOnlineFragment.this.f6068a.setEnabled(false);
            MusicOnlineFragment.this.n(i7, lVar);
        }

        @Override // com.hy.syma.mv.k
        public void c(l lVar) {
            MusicOnlineFragment.this.f6072e.c(lVar);
        }
    }

    private void m(View view) {
        this.f6068a = (RecyclerView) view.findViewById(R.id.mv_music_view);
        this.f6069b = (CircularProgressView) view.findViewById(R.id.progress_view);
        this.f6070c = (TextView) view.findViewById(R.id.bottom_tv);
        this.f6071d = (TextView) view.findViewById(R.id.check_tv);
        View viewFindViewById = view.findViewById(R.id.check_tv);
        this.f6082o = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.mv.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f6143a.q(view2);
            }
        });
    }

    private void o(final int i7, final int i8) {
        this.f6079l = ((MusicInfoService) this.f6074g.b().create(MusicInfoService.class)).getPageList(i7, i8).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Subscriber() { // from class: com.hy.syma.mv.MusicOnlineFragment.1
            @Override // rx.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onNext(String str) {
                Log.d(MusicOnlineFragment.f6067p, "onNext str= " + str);
                List<MusicInfo> list = (List) new Gson().fromJson(str, new TypeToken<List<MusicInfo>>() { // from class: com.hy.syma.mv.MusicOnlineFragment.1.1
                }.getType());
                Log.d(MusicOnlineFragment.f6067p, "handler str= " + list.toString());
                ArrayList arrayList = new ArrayList();
                String strT = t4.f.p(MusicOnlineFragment.this.getActivity()).t();
                for (MusicInfo musicInfo : list) {
                    l lVar = new l(musicInfo);
                    if (strT != null) {
                        if (new File(strT.concat(((musicInfo.getDuration() / 1000) + "_").concat(musicInfo.getName().concat(".aac")))).exists()) {
                            lVar.m(strT.concat(((musicInfo.getDuration() / 1000) + "_").concat(musicInfo.getName().concat(".aac"))));
                        }
                    }
                    arrayList.add(lVar);
                    Log.w(MusicOnlineFragment.f6067p, "handler onlineMusicInfo= " + arrayList.get(arrayList.size() - 1));
                }
                MusicOnlineFragment.this.f6080m.sendMessage(MusicOnlineFragment.this.f6080m.obtainMessage(0, arrayList));
            }

            @Override // rx.Observer
            public void onCompleted() {
                Log.w(MusicOnlineFragment.f6067p, "onCompleted = " + i7 + " " + i8);
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                Log.e(MusicOnlineFragment.f6067p, "onError  = " + th.toString() + " " + i7 + " " + i8);
                if (MusicOnlineFragment.this.f6075h) {
                    List listS = t4.f.p(MusicOnlineFragment.this.getActivity()).s(false);
                    if (listS == null || listS.size() <= 0) {
                        MusicOnlineFragment.this.f6080m.sendMessageDelayed(MusicOnlineFragment.this.f6080m.obtainMessage(1, th.toString()), 600L);
                    } else {
                        MusicOnlineFragment.this.f6080m.sendMessage(MusicOnlineFragment.this.f6080m.obtainMessage(0, listS));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(View view) {
        r();
    }

    private void r() {
        this.f6069b.setVisibility(0);
        this.f6070c.setVisibility(0);
        this.f6071d.setVisibility(4);
        o(this.f6077j, this.f6078k);
    }

    public void n(int i7, l lVar) {
        Log.i(f6067p, "download = " + lVar.f());
        String str = t4.f.p(getActivity()).u() + (lVar.d().getDuration() / 1000) + "_" + lVar.e() + ".aac";
        this.f6069b.setVisibility(0);
        this.f6070c.setVisibility(0);
        this.f6081n.a(lVar.f(), str, new c(lVar, str, i7));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6072e = h.a();
        this.f6073f = g.c(getActivity());
        this.f6074g = i4.e.a();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_music_online, viewGroup, false);
        m(viewInflate);
        p();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Subscription subscription = this.f6079l;
        if (subscription != null && !subscription.isUnsubscribed()) {
            this.f6079l.unsubscribe();
        }
        this.f6075h = false;
        this.f6080m.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6076i.i(this.f6073f.e());
        this.f6076i.notifyDataSetChanged();
        Log.i("onResume", "type:  " + this.f6076i.f().size());
        if (this.f6076i.f().size() > 0) {
            this.f6069b.setVisibility(4);
            this.f6070c.setVisibility(4);
            this.f6071d.setVisibility(4);
        } else {
            this.f6069b.setVisibility(4);
            this.f6070c.setVisibility(4);
            this.f6071d.setVisibility(0);
            o(this.f6077j, this.f6078k);
        }
        this.f6075h = true;
    }

    public void p() {
        this.f6076i = new o3.i(getActivity(), this.f6073f.d(), new d());
        this.f6068a.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f6068a.setHasFixedSize(true);
        this.f6068a.setAdapter(this.f6076i);
        this.f6068a.setItemAnimator(null);
        this.f6076i.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z7) {
        super.setUserVisibleHint(z7);
    }
}
