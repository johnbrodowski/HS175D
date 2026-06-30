package com.hy.syma.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import zendesk.support.requestlist.RequestListActivity;

/* JADX INFO: loaded from: classes.dex */
public class ReportSuccessActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f4320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f4321b;

    private void V(View view) {
        this.f4320a = (TextView) view.findViewById(R.id.check_tv);
        View viewFindViewById = view.findViewById(R.id.check_tv);
        this.f4321b = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5323a.W(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(View view) {
        X();
    }

    private void X() {
        RequestListActivity.builder().show(this, new e7.a[0]);
        finish();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_send_success);
        V(getWindow().getDecorView());
    }
}
