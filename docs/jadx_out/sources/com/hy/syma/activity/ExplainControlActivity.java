package com.hy.syma.activity;

import android.os.Bundle;
import android.view.View;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class ExplainControlActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f3466a;

    private void V(View view) {
        View viewFindViewById = view.findViewById(R.id.iv_back);
        this.f3466a = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5390a.W(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] */
    public void W(View view) {
        if (view.getId() == R.id.iv_back) {
            onBackPressed();
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_explain_control);
        V(getWindow().getDecorView());
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
    }
}
