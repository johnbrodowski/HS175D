package com.hy.syma.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class SettingNewActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f4431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f4432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f4433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f4434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f4435e;

    private void X(View view) {
        this.f4431a = (ImageView) view.findViewById(R.id.back_img);
        this.f4432b = (TextView) view.findViewById(R.id.contact_us);
        this.f4433c = view.findViewById(R.id.back_img);
        this.f4434d = view.findViewById(R.id.app_help);
        this.f4435e = view.findViewById(R.id.help_video);
        this.f4433c.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5032a.Z(view2);
            }
        });
        this.f4434d.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5047a.a0(view2);
            }
        });
        this.f4435e.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5063a.b0(view2);
            }
        });
    }

    private void Y(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void b0(View view) {
        int id = view.getId();
        if (id != R.id.app_help) {
            if (id == R.id.back_img) {
                onBackPressed();
                return;
            } else {
                if (id != R.id.help_video) {
                    return;
                }
                Y("https://www.youtube.com/embed/Nb2n2dtpArU?si=NX9gL-gruCcytH7r?&rel=0");
                return;
            }
        }
        Intent intent = new Intent(this, (Class<?>) ShowPDFActivity.class);
        intent.putExtra("fileName", getFilesDir().toString() + "/790APP指引.pdf");
        intent.putExtra("title", getString(R.string.app_help));
        startActivity(intent);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_setting);
        X(getWindow().getDecorView());
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
