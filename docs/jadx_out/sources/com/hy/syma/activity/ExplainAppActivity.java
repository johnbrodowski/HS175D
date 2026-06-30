package com.hy.syma.activity;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.SettingHelper;

/* JADX INFO: loaded from: classes.dex */
public class ExplainAppActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConstraintLayout f3464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f3465b;

    private void V(View view) {
        this.f3464a = (ConstraintLayout) view.findViewById(R.id.main_layout);
        View viewFindViewById = view.findViewById(R.id.iv_back);
        this.f3465b = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5374a.W(view2);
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
        setContentView(R.layout.activity_explain_app);
        V(getWindow().getDecorView());
        SettingHelper.O(this);
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        this.f3464a.setBackgroundResource(R$drawable.yaokongshuoming);
    }
}
