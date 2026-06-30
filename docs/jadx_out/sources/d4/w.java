package d4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.helper.e;
import com.hy.syma.model.GalleryInfo;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends Fragment implements r4.d, com.hy.syma.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f3.b f7579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GridLayoutManager f7580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q4.a f7581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o3.f f7582d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView f7585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private t4.f f7586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f7587i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e.InterfaceC0099e f7589k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f7591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r4.c f7592n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected f f7595q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.hy.syma.model.b f7598t;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7583e = 10.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7584f = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7588j = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7590l = 6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f7593o = "FolderBaseFragment";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f7596r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected lgPro f7597s = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f7599u = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            w.this.h();
        }
    }

    class c implements n5.p {
        c() {
        }

        @Override // n5.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(GalleryInfo galleryInfo) {
            return galleryInfo.E();
        }
    }

    class d implements i5.n {
        d() {
        }

        @Override // i5.n
        public void a(i5.m mVar) {
            w.this.j();
            Log.i("FolderBaseFragment", w.this.f7588j + " searchFilesByType end");
            ArrayList<GalleryInfo> arrayListK = w.this.f7582d.k();
            Log.i("FolderBaseFragment", w.this.f7588j + " galleryInfoList size " + arrayListK.size());
            Collections.sort(arrayListK, w.this.f7581c);
            int i7 = 0;
            int i8 = 0;
            for (GalleryInfo galleryInfo : arrayListK) {
                String strA = t4.c0.a(galleryInfo.B());
                Log.i("FolderBaseFragment", w.this.f7588j + " getLastModified:" + galleryInfo.B() + "  time:" + strA);
                if (!w.this.f7582d.m().contains(strA)) {
                    w.this.f7582d.m().add(strA);
                    w.this.f7582d.e(i7, 2);
                    i7++;
                }
                w.this.f7582d.e(i8, 0);
                i8++;
            }
            Log.i("FolderBaseFragment", w.this.f7588j + " addViewType end");
            w.this.f7582d.e(0, 1);
            w.this.f7582d.r().addAll(w.this.f7582d.s());
            w.this.f7582d.l().addAll(w.this.f7582d.m());
            w.this.f7582d.j().addAll(arrayListK);
            mVar.onComplete();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7604a;

        static {
            int[] iArr = new int[t3.c.values().length];
            f7604a = iArr;
            try {
                iArr[t3.c.CMD_PHOTO_THUMB_LIST_GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7604a[t3.c.CMD_VIDEO_THUMB_DATA_GET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7604a[t3.c.MAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface f {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str, boolean z7, lgPro.lgFileItem[] lgfileitemArr) {
        for (int i7 = 0; i7 < lgfileitemArr.length; i7++) {
            String str2 = str + "/" + lgfileitemArr[i7].Name;
            File file = new File(str2);
            Log.i("FolderBaseFragment", "filePath " + z7 + " :" + str2 + "; file.exists():" + file.exists());
            if (!file.exists()) {
                GalleryInfo galleryInfo = new GalleryInfo();
                galleryInfo.L(true);
                galleryInfo.M(z7 ? ".jpg" : ".mp4");
                galleryInfo.J(lgfileitemArr[i7].Name);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
                try {
                    long time = simpleDateFormat.parse(lgfileitemArr[i7].Name.substring(0, r5.length() - 4)).getTime();
                    Log.i("FolderBaseFragment", "filePath time:" + Long.valueOf(time));
                    galleryInfo.I(time);
                    this.f7582d.k().add(galleryInfo);
                } catch (ParseException e8) {
                    throw new RuntimeException(e8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        i5.l.create(new d()).filter(new c()).subscribeOn(d6.a.b()).observeOn(k5.a.a()).subscribe(new b());
    }

    private boolean i(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return false;
        }
        for (int i7 = 0; i7 < fileArrListFiles.length; i7++) {
            if (fileArrListFiles[i7].getName().contains(".mp4") || fileArrListFiles[i7].getName().contains(".jpg") || fileArrListFiles[i7].getName().contains(".jpeg")) {
                GalleryInfo galleryInfo = new GalleryInfo();
                galleryInfo.K(fileArrListFiles[i7].getAbsolutePath());
                galleryInfo.M(fileArrListFiles[i7].getAbsolutePath());
                galleryInfo.J(fileArrListFiles[i7].getName());
                galleryInfo.I(fileArrListFiles[i7].lastModified());
                this.f7582d.k().add(galleryInfo);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        int i7 = this.f7588j;
        if (i7 == 1) {
            i(t4.f.o(1));
            return;
        }
        if (i7 == 0) {
            i(t4.f.o(0));
            return;
        }
        if (i7 == 3) {
            if (this.f7592n.b() && SettingHelper.O(getContext()).j()) {
                k(true);
            } else if (this.f7597s.sdCarIsOnline()) {
                l(true);
            }
            i(t4.f.w(1));
            return;
        }
        if (i7 == 2) {
            if (this.f7592n.b() && SettingHelper.O(getContext()).j()) {
                k(false);
            } else if (this.f7597s.sdCarIsOnline()) {
                l(false);
            }
            i(t4.f.w(0));
        }
    }

    private boolean k(boolean z7) {
        String strW;
        String str;
        l4.a aVarH = l4.a.h(getContext());
        try {
            String str2 = "/mnt/";
            com.hy.syma.model.b bVar = this.f7598t;
            if (bVar != null && bVar.h() == 10) {
                str2 = "/mnt/sdcard/";
            }
            if (z7) {
                t4.f.p(null);
                strW = t4.f.w(1);
                str = str2 + "thumb/photo/";
            } else {
                t4.f.p(null);
                strW = t4.f.w(0);
                str = str2 + "thumb/video/";
            }
            List listI = aVarH.i(str);
            for (int i7 = 0; i7 < listI.size(); i7++) {
                String str3 = strW + "/" + (z7 ? ((x6.g) listI.get(i7)).a() : ((x6.g) listI.get(i7)).a().replace(".jpg", ".mp4"));
                File file = new File(str3);
                Log.i("FolderBaseFragment", "filePath:" + str3 + "; file.exists():" + file.exists());
                if (!file.exists()) {
                    x6.g gVar = (x6.g) listI.get(i7);
                    GalleryInfo galleryInfo = new GalleryInfo();
                    galleryInfo.L(true);
                    galleryInfo.M(z7 ? ".jpg" : ".mp4");
                    galleryInfo.J(gVar.a());
                    galleryInfo.H(str + gVar.a());
                    galleryInfo.I(gVar.d().getTimeInMillis());
                    this.f7582d.k().add(galleryInfo);
                }
            }
            return true;
        } catch (IOException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    private boolean l(final boolean z7) {
        final String strW;
        if (z7) {
            t4.f.p(null);
            strW = t4.f.w(1);
        } else {
            t4.f.p(null);
            strW = t4.f.w(0);
        }
        Log.i("FolderBaseFragment", "searchSDFilesByLG " + z7);
        com.hy.syma.helper.e.f().d(z7, new e.InterfaceC0044e() { // from class: d4.v
            @Override // com.hy.syma.helper.e.InterfaceC0044e
            public final void a(lgPro.lgFileItem[] lgfileitemArr) {
                this.f7575a.e(strW, z7, lgfileitemArr);
            }
        });
        return false;
    }

    @Override // com.hy.syma.view.a
    public void F(View view, int i7) {
        this.f7589k.c(i7);
    }

    @Override // r4.d
    public void S(com.hy.syma.model.g gVar) {
        int i7 = e.f7604a[t3.c.values()[gVar.a()].ordinal()];
    }

    @Override // com.hy.syma.view.a, f3.a
    public void a(View view, int i7) {
        if (!this.f7582d.t()) {
            this.f7589k.a(true, this.f7582d.n());
            return;
        }
        if (this.f7582d.v() && ((GalleryInfo) this.f7582d.k().get(i7)).F()) {
            t4.d0.e(getContext(), R.string.not_download);
            return;
        }
        this.f7582d.F(i7);
        int iQ = this.f7582d.q(i7);
        Log.d("onItemClick", "onItemClick " + i7 + " " + iQ);
        this.f7582d.notifyItemChanged(iQ);
        this.f7589k.a(false, this.f7582d.n());
    }

    public void f(int i7, RecyclerView recyclerView, TextView textView) {
        this.f7588j = i7;
        this.f7585g = recyclerView;
        this.f7587i = textView;
        recyclerView.setLayoutManager(this.f7580b);
        this.f7583e = getResources().getDimension(R.dimen.f3353x1);
        f3.b bVar = new f3.b(this.f7585g, this.f7580b);
        this.f7579a = bVar;
        this.f7585g.addOnScrollListener(bVar);
        this.f7585g.setHasFixedSize(true);
        this.f7585g.addItemDecoration(new com.hy.syma.view.b(this.f7583e));
        ((SimpleItemAnimator) this.f7585g.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7585g.getItemAnimator().setChangeDuration(0L);
        this.f7585g.setAdapter(this.f7582d);
        this.f7594p = false;
    }

    public void g() {
        this.f7587i.setText(R.string.loading);
        this.f7587i.setVisibility(0);
        this.f7582d.f();
        this.f7582d.notifyDataSetChanged();
        this.f7599u.sendEmptyMessageDelayed(0, 100L);
    }

    public void m(e.InterfaceC0099e interfaceC0099e) {
        this.f7589k = interfaceC0099e;
    }

    public void n(boolean z7) {
        g();
    }

    public void o(f fVar) {
        this.f7595q = fVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7598t = SettingHelper.O(getContext()).h();
        this.f7592n = r4.c.a(getContext());
        this.f7582d = new o3.f(getActivity(), this);
        this.f7581c = new q4.a();
        this.f7580b = new GridLayoutManager(getActivity(), this.f7590l);
        this.f7591m = new ArrayList();
        for (int i7 = 0; i7 < this.f7590l; i7++) {
            this.f7591m.add(new GalleryInfo(true));
        }
        this.f7586h = t4.f.p(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f7592n.n(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i7;
        super.onResume();
        this.f7592n.f(this);
        o3.f fVar = this.f7582d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
        if (this.f7594p && (i7 = this.f7588j) != 1 && i7 != 0) {
            this.f7582d.notifyDataSetChanged();
        } else {
            if (this.f7582d.t()) {
                return;
            }
            this.f7594p = true;
            g();
        }
    }

    public void p(Intent intent, int i7, ArrayList arrayList, ArrayList arrayList2) {
        Bundle bundle = new Bundle();
        bundle.putInt("image_index", i7);
        intent.putExtras(bundle);
        com.hy.syma.helper.c.c().d(arrayList);
        com.hy.syma.helper.c.c().e(arrayList2);
        startActivity(intent);
    }

    class b implements i5.r {
        b() {
        }

        @Override // i5.r
        public void onComplete() {
            Log.i("FolderBaseFragment", w.this.f7588j + " onComplete");
            if (w.this.f7582d.k().size() <= 0) {
                w.this.f7587i.setVisibility(0);
                w.this.f7587i.setText(R.string.there_is_nothing);
                return;
            }
            w.this.f7587i.setVisibility(4);
            o3.f fVar = w.this.f7582d;
            fVar.I(fVar.k().size());
            w wVar = w.this;
            wVar.f7579a.a(wVar.f7584f);
            w.this.f7582d.notifyDataSetChanged();
        }

        @Override // i5.r
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(GalleryInfo galleryInfo) {
        }

        @Override // i5.r
        public void onError(Throwable th) {
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
        }
    }

    @Override // r4.d
    public void update(byte[] bArr) {
    }
}
