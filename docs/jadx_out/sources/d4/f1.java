package d4;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.circularProgressView.CircularProgressView;

/* JADX INFO: loaded from: classes.dex */
public class f1 extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CircularProgressView f7386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f7388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f7389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f7390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f7391l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f7392m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Thread f7393n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f7394o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f7395p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f7396q;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f7397a;

        /* JADX INFO: renamed from: d4.f1$a$a, reason: collision with other inner class name */
        class RunnableC0062a implements Runnable {

            /* JADX INFO: renamed from: d4.f1$a$a$a, reason: collision with other inner class name */
            class RunnableC0063a implements Runnable {
                RunnableC0063a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    f1.this.f7386g.setProgress(f1.this.f7386g.getProgress() + 10.0f);
                }
            }

            RunnableC0062a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (f1.this.f7386g.getProgress() < f1.this.f7386g.getMaxProgress() && !Thread.interrupted()) {
                    a.this.f7397a.post(new RunnableC0063a());
                    SystemClock.sleep(250L);
                }
            }
        }

        a(Handler handler) {
            this.f7397a = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f1.this.f7386g == null) {
                return;
            }
            if (!f1.this.f7386g.i()) {
                f1.this.f7386g.setProgress(0.0f);
                f1.this.f7393n = new Thread(new RunnableC0062a());
                f1.this.f7393n.start();
            }
            f1.this.f7386g.k();
        }
    }

    private void l(View view) {
        this.f7386g = (CircularProgressView) view.findViewById(R.id.progress_view);
        this.f7387h = (TextView) view.findViewById(R.id.content_tv);
        this.f7388i = (TextView) view.findViewById(R.id.submit_tv);
        this.f7389j = (TextView) view.findViewById(R.id.cancel_tv);
        this.f7390k = (TextView) view.findViewById(R.id.download_tv);
        this.f7391l = (TextView) view.findViewById(R.id.bottom_tv);
        this.f7392m = (TextView) view.findViewById(R.id.progress_center_tv);
        this.f7394o = view.findViewById(R.id.submit_tv);
        this.f7395p = view.findViewById(R.id.cancel_tv);
        this.f7396q = view.findViewById(R.id.download_tv);
        this.f7394o.setOnClickListener(new View.OnClickListener() { // from class: d4.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7343a.m(view2);
            }
        });
        this.f7395p.setOnClickListener(new View.OnClickListener() { // from class: d4.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7346a.n(view2);
            }
        });
        this.f7396q.setOnClickListener(new View.OnClickListener() { // from class: d4.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7378a.o(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void o(View view) {
        int id = view.getId();
        if (id == R.id.cancel_tv) {
            dismiss();
            return;
        }
        if (id != R.id.download_tv) {
            if (id != R.id.submit_tv) {
                return;
            }
            dismiss();
            return;
        }
        this.f7392m.setVisibility(0);
        this.f7386g.setVisibility(0);
        this.f7391l.setVisibility(0);
        this.f7387h.setVisibility(4);
        this.f7388i.setVisibility(4);
        this.f7390k.setVisibility(4);
        this.f7389j.setVisibility(4);
    }

    private void v(long j7) {
        Thread thread = this.f7393n;
        if (thread != null && thread.isAlive()) {
            this.f7393n.interrupt();
        }
        Handler handler = new Handler();
        handler.postDelayed(new a(handler), j7);
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_custom_setting, viewGroup, false);
        l(viewInflate);
        e();
        this.f7391l.setText(this.f12314e);
        v(200L);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public void q(int i7, int i8) {
        this.f7391l.setText(String.format(getResources().getString(i7), Integer.valueOf(i8)));
    }

    public void r(int i7) {
        if (this.f7392m.getVisibility() != 0) {
            this.f7392m.setVisibility(0);
        }
        this.f7392m.setText(i7 + "%");
    }

    public void s(int i7) {
        this.f7387h.setText(i7);
    }

    public void t() {
        this.f7392m.setVisibility(4);
        this.f7386g.setVisibility(4);
        this.f7391l.setVisibility(4);
        this.f7388i.setVisibility(4);
        this.f7387h.setVisibility(0);
        this.f7390k.setVisibility(0);
        this.f7389j.setVisibility(0);
    }

    public void u() {
        this.f7386g.setVisibility(4);
        this.f7391l.setVisibility(4);
        this.f7392m.setVisibility(4);
        this.f7387h.setVisibility(0);
        this.f7388i.setVisibility(0);
    }
}
