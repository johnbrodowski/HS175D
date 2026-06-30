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
import com.hy.syma.activity.ScalePlayerActivity;
import com.hy.syma.model.GalleryInfo;
import d4.w;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class y extends w {
    TextView A;
    boolean B;
    private Handler C = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    RecyclerView f7636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7637w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    RoundCornerProgressBar f7638x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f7639y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ConstraintLayout f7640z;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                y.this.f7639y.setText(message.arg1 + "%");
                y.this.f7638x.setProgress((float) message.arg1);
                if (message.arg1 != 100) {
                    y yVar = y.this;
                    if (!yVar.f7596r || yVar.f7640z.getVisibility() == 0) {
                        return;
                    }
                    y.this.f7640z.setVisibility(0);
                    y.this.f7589k.b(true);
                    return;
                }
                y yVar2 = y.this;
                yVar2.f7596r = false;
                yVar2.f7640z.setVisibility(8);
                if (message.obj != null) {
                    t4.q.c(y.this.getContext(), ((File) message.obj).getPath());
                }
                y.this.f7582d.notifyDataSetChanged();
                y.this.f7589k.b(false);
                w.f fVar = y.this.f7595q;
                if (fVar != null) {
                    fVar.a();
                }
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y.this.s();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GalleryInfo f7644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7645b;

        d(GalleryInfo galleryInfo, String str) {
            this.f7644a = galleryInfo;
            this.f7645b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.f7596r = true;
            com.hy.syma.helper.e.f().e(2, this.f7644a.C(), this.f7645b, y.this.C, 1);
        }
    }

    class e extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f7650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Handler f7651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f7652f;

        e(int i7, String str, String str2, String str3, Handler handler, int i8) {
            this.f7647a = i7;
            this.f7648b = str;
            this.f7649c = str2;
            this.f7650d = str3;
            this.f7651e = handler;
            this.f7652f = i8;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                l4.a.h(y.this.getContext()).c(this.f7647a, this.f7648b, this.f7649c, this.f7650d, this.f7651e, this.f7652f);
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
            l4.a.h(y.this.getContext()).a();
        }
    }

    public y(boolean z7) {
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
        if (this.f7640z.getVisibility() != 8) {
            this.f7640z.setVisibility(8);
            this.f7589k.b(false);
        }
    }

    private void t(int i7, String str, String str2, String str3, Handler handler, int i8) {
        this.f7596r = true;
        com.hy.syma.helper.k.a().b(new e(i7, str, str2, str3, handler, i8));
    }

    @Override // d4.w, com.hy.syma.view.a, f3.a
    public void a(View view, int i7) {
        super.a(view, i7);
        if (this.f7582d.t()) {
            return;
        }
        GalleryInfo galleryInfo = (GalleryInfo) this.f7582d.k().get(i7);
        if (!galleryInfo.F()) {
            p(new Intent(getActivity(), (Class<?>) ScalePlayerActivity.class), i7, this.f7582d.k(), this.f7582d.s());
            return;
        }
        t4.f.p(getContext());
        String strW = t4.f.w(0);
        String strReplace = galleryInfo.C().replace(".jpg", ".mp4");
        String str = strW + "/" + strReplace;
        if (new File(str).exists()) {
            p(new Intent(getActivity(), (Class<?>) ScalePlayerActivity.class), i7, this.f7582d.k(), this.f7582d.s());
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
        t(i7, str2 + "/video/", strReplace, strW, this.C, 1);
    }

    @Override // d4.w, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7582d.J(3);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_folder_base, viewGroup, false);
        this.f7636v = (RecyclerView) viewInflate.findViewById(R.id.recycler_view);
        this.f7637w = (TextView) viewInflate.findViewById(R.id.nothing_tv);
        this.f7638x = (RoundCornerProgressBar) viewInflate.findViewById(R.id.download_progress);
        this.f7639y = (TextView) viewInflate.findViewById(R.id.download_progress_tv);
        this.f7640z = (ConstraintLayout) viewInflate.findViewById(R.id.download_layout);
        this.A = (TextView) viewInflate.findViewById(R.id.cancel_btn);
        f(this.B ? 2 : 0, this.f7636v, this.f7637w);
        this.f7640z.setOnClickListener(new b());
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

    @Override // com.hy.syma.view.a
    public void C(View view, int i7) {
    }
}
