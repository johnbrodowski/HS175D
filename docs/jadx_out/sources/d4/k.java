package d4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.circularProgressView.CircularProgressView;

/* JADX INFO: loaded from: classes.dex */
public class k extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CircularProgressView f7411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f7413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ConstraintLayout f7414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f7415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f7416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Handler f7417m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f7418n;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            if (k.this.f7411g.getProgress() < k.this.f7411g.getMaxProgress()) {
                k.this.f7411g.setProgress(k.this.f7411g.getProgress() + 10.0f);
            }
            sendEmptyMessageDelayed(0, 200L);
        }
    }

    public interface b {
        void a();
    }

    private void h(View view) {
        this.f7411g = (CircularProgressView) view.findViewById(R.id.progress_view);
        this.f7412h = (TextView) view.findViewById(R.id.content_tv);
        this.f7413i = (TextView) view.findViewById(R.id.submit_tv);
        this.f7414j = (ConstraintLayout) view.findViewById(R.id.constraint_layout);
        this.f7415k = (TextView) view.findViewById(R.id.bottom_tv);
        View viewFindViewById = view.findViewById(R.id.submit_tv);
        this.f7418n = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: d4.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7409a.i(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        j();
    }

    private void j() {
        dismiss();
        b bVar = this.f7416l;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void k(int i7) {
        if (this.f7415k.getVisibility() == 0) {
            this.f7415k.setText(i7);
        } else {
            this.f7412h.setText(i7);
        }
    }

    public void l(b bVar) {
        this.f7416l = bVar;
    }

    public void m() {
        this.f7417m.removeCallbacksAndMessages(null);
        this.f7411g.setVisibility(4);
        this.f7415k.setVisibility(4);
        this.f7412h.setVisibility(0);
        this.f7413i.setVisibility(0);
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_detection_progress, viewGroup, false);
        h(viewInflate);
        e();
        this.f7415k.setText(this.f12314e);
        this.f7411g.setProgress(0.0f);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f7411g.l();
        this.f7417m.removeCallbacksAndMessages(null);
    }

    @Override // u4.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f7411g.k();
        this.f7417m.sendEmptyMessageDelayed(0, 100L);
    }
}
