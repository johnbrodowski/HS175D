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
public class u0 extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CircularProgressView f7569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConstraintLayout f7571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f7572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f7573k = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            if (u0.this.f7569g.getProgress() < u0.this.f7569g.getMaxProgress()) {
                u0.this.f7569g.setProgress(u0.this.f7569g.getProgress() + 10.0f);
            }
            sendEmptyMessageDelayed(0, 200L);
        }
    }

    private void g(View view) {
        this.f7569g = (CircularProgressView) view.findViewById(R.id.progress_view);
        this.f7570h = (TextView) view.findViewById(R.id.content_tv);
        this.f7571i = (ConstraintLayout) view.findViewById(R.id.constraint_layout);
        this.f7572j = (TextView) view.findViewById(R.id.bottom_tv);
    }

    public void h(int i7) {
        if (this.f7572j.getVisibility() == 0) {
            this.f7572j.setText(i7);
        } else {
            this.f7570h.setText(i7);
        }
    }

    public void i() {
        this.f7573k.removeCallbacksAndMessages(null);
        this.f7569g.setVisibility(4);
        this.f7572j.setVisibility(4);
        this.f7570h.setVisibility(0);
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_calibrate_progress, viewGroup, false);
        g(viewInflate);
        e();
        this.f7572j.setText(this.f12314e);
        this.f7569g.setProgress(0.0f);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f7569g.l();
        this.f7573k.removeCallbacksAndMessages(null);
    }

    @Override // u4.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f7569g.k();
        this.f7573k.sendEmptyMessageDelayed(0, 100L);
    }
}
