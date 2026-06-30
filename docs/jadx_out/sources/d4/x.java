package d4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.akexorcist.roundcornerprogressbar.RoundCornerProgressBar;
import com.hy.hs_fly2.R;
import com.hy.syma.activity.ImagePagerActivity;
import com.hy.syma.model.GalleryInfo;
import d4.w;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class x extends w {
    TextView A;
    boolean B;
    private Handler C = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    RecyclerView f7616v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7617w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    RoundCornerProgressBar f7618x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f7619y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ConstraintLayout f7620z;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                x.this.f7619y.setText(message.arg1 + "%");
                x.this.f7618x.setProgress((float) message.arg1);
                if (message.arg1 != 100) {
                    x xVar = x.this;
                    if (!xVar.f7596r || xVar.f7620z.getVisibility() == 0) {
                        return;
                    }
                    x.this.f7620z.setVisibility(0);
                    x.this.f7589k.b(true);
                    return;
                }
                x xVar2 = x.this;
                xVar2.f7596r = false;
                xVar2.f7620z.setVisibility(8);
                if (message.obj != null) {
                    t4.q.b(x.this.getContext(), ((File) message.obj).getPath());
                }
                x.this.f7582d.notifyDataSetChanged();
                x.this.f7589k.b(false);
                w.f fVar = x.this.f7595q;
                if (fVar != null) {
                    fVar.b();
                }
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            x.this.s();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GalleryInfo f7624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7625b;

        d(GalleryInfo galleryInfo, String str) {
            this.f7624a = galleryInfo;
            this.f7625b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.this.f7596r = true;
            com.hy.syma.helper.e.f().e(1, this.f7624a.C(), this.f7625b, x.this.C, 1);
        }
    }

    class e extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f7630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Handler f7631e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f7632f;

        e(int i7, String str, String str2, String str3, Handler handler, int i8) {
            this.f7627a = i7;
            this.f7628b = str;
            this.f7629c = str2;
            this.f7630d = str3;
            this.f7631e = handler;
            this.f7632f = i8;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                l4.a.h(x.this.getContext()).c(this.f7627a, this.f7628b, this.f7629c, this.f7630d, this.f7631e, this.f7632f);
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }

    class f extends Thread {
        f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            l4.a.h(x.this.getContext()).a();
        }
    }

    public x(boolean z7) {
        this.B = false;
        this.B = z7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (this.f7597s.CntState() == 5) {
            this.f7597s.SdDlStop();
        } else {
            com.hy.syma.helper.k.a().b(new f());
        }
        this.f7596r = false;
        if (this.f7620z.getVisibility() != 8) {
            this.f7620z.setVisibility(8);
            this.f7589k.b(false);
        }
    }

    private void t(int i7, String str, String str2, String str3, Handler handler, int i8) {
        this.f7596r = true;
        com.hy.syma.helper.k.a().b(new e(i7, str, str2, str3, handler, i8));
    }

    @Override // com.hy.syma.view.a
    public void C(View view, int i7) {
        if (this.f7582d.t()) {
            return;
        }
        GalleryInfo galleryInfo = (GalleryInfo) this.f7582d.k().get(i7);
        t4.f.p(getContext());
        String strW = t4.f.w(1);
        String str = strW + "/" + galleryInfo.C();
        if (new File(str).exists()) {
            return;
        }
        if (this.f7597s.CntState() == 5) {
            com.hy.syma.helper.k.a().b(new Thread(new d(galleryInfo, str)));
            return;
        }
        com.hy.syma.model.b bVar = this.f7598t;
        String str2 = "/mnt/";
        if (bVar != null && bVar.h() == 10) {
            str2 = "/mnt/sdcard/";
        }
        String str3 = str2 + "video/";
        if (galleryInfo.C().contains(".jpg")) {
            str3 = str2 + "photo/";
        }
        t(i7, str3, galleryInfo.C(), strW, this.C, 1);
    }

    @Override // d4.w, com.hy.syma.view.a, f3.a
    public void a(View view, int i7) {
        super.a(view, i7);
        if (this.f7582d.t()) {
            return;
        }
        p(new Intent(getActivity(), (Class<?>) ImagePagerActivity.class), i7, this.f7582d.k(), this.f7582d.s());
    }

    @Override // d4.w, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7582d.J(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_folder_base, viewGroup, false);
        this.f7616v = (RecyclerView) viewInflate.findViewById(R.id.recycler_view);
        this.f7617w = (TextView) viewInflate.findViewById(R.id.nothing_tv);
        this.f7618x = (RoundCornerProgressBar) viewInflate.findViewById(R.id.download_progress);
        this.f7619y = (TextView) viewInflate.findViewById(R.id.download_progress_tv);
        this.f7620z = (ConstraintLayout) viewInflate.findViewById(R.id.download_layout);
        this.A = (TextView) viewInflate.findViewById(R.id.cancel_btn);
        f(this.B ? 3 : 1, this.f7616v, this.f7617w);
        this.f7620z.setOnClickListener(new b());
        this.A.setOnClickListener(new c());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
