package com.hy.syma.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(View view) {
        startActivity(new Intent(this, (Class<?>) ActionVideoActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(View view) {
        startActivity(new Intent(this, (Class<?>) ActionVideoActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(View view) {
        startActivity(new Intent(this, (Class<?>) HelpActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(View view) {
        startActivity(new Intent(this, (Class<?>) HelpActivity.class));
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_action);
        findViewById(R.id.back_img).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f4974a.Z(view);
            }
        });
        findViewById(R.id.caozuo_img).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f4990a.a0(view);
            }
        });
        findViewById(R.id.caozuo_tv).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5006a.b0(view);
            }
        });
        findViewById(R.id.jieshao_img).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5023a.c0(view);
            }
        });
        findViewById(R.id.jieshao_tv).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5038a.d0(view);
            }
        });
    }
}
