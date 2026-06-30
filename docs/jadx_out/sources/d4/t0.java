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
import com.hy.syma.helper.SettingHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class t0 extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CircularProgressView f7535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConstraintLayout f7537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f7538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f7539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f7540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Handler f7542n = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            if (t0.this.f7535g.getProgress() < t0.this.f7535g.getMaxProgress()) {
                t0.this.f7535g.setProgress(t0.this.f7535g.getProgress() + 10.0f);
            }
            t0 t0Var = t0.this;
            t0Var.f7539k = SettingHelper.O(t0Var.getActivity()).F();
            if (t0.this.f7539k.size() <= 0) {
                sendEmptyMessageDelayed(0, 200L);
            } else if (t0.this.f7540l != null) {
                t0.this.f7540l.a(t0.this.f7539k, t0.this.f7541m);
                SettingHelper.O(t0.this.getContext()).j1(new ArrayList());
            }
        }
    }

    public interface b {
        void a(ArrayList arrayList, boolean z7);
    }

    private void k(View view) {
        this.f7535g = (CircularProgressView) view.findViewById(R.id.progress_view);
        this.f7536h = (TextView) view.findViewById(R.id.content_tv);
        this.f7537i = (ConstraintLayout) view.findViewById(R.id.constraint_layout);
        this.f7538j = (TextView) view.findViewById(R.id.bottom_tv);
    }

    public void l(b bVar) {
        this.f7540l = bVar;
    }

    public void m(boolean z7) {
        this.f7541m = z7;
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_calibrate_progress, viewGroup, false);
        k(viewInflate);
        e();
        this.f7538j.setText(this.f12314e);
        this.f7535g.setProgress(0.0f);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f7535g.l();
        this.f7542n.removeCallbacksAndMessages(null);
    }

    @Override // u4.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f7535g.k();
        this.f7542n.sendEmptyMessageDelayed(0, 100L);
    }
}
