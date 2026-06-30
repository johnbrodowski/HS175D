package com.hy.syma.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class ShowLogActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f4449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4450b = "ShowPDFActivity";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f4452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f4453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f4454f;

    private void U() {
        this.f4451c = getIntent().getStringExtra("file_path");
    }

    private void V() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.f4451c), "GB2312"));
            while (true) {
                int i7 = bufferedReader.read();
                if (i7 <= -1) {
                    bufferedReader.close();
                    this.f4453e.setText(stringBuffer.toString());
                    return;
                }
                stringBuffer.append((char) i7);
            }
        } catch (IOException unused) {
        }
    }

    private void W() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.back_layout);
        this.f4449a = linearLayout;
        linearLayout.setOnClickListener(this);
        this.f4452d = (TextView) findViewById(R.id.pdf_title);
        this.f4453e = (TextView) findViewById(R.id.tv);
        ImageView imageView = (ImageView) findViewById(R.id.share_img);
        this.f4454f = imageView;
        imageView.setOnClickListener(this);
        File file = new File(this.f4451c);
        if (file.exists()) {
            this.f4452d.setText(file.getName());
            V();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f4449a) {
            onBackPressed();
        } else if (view == this.f4454f) {
            t4.l.a(this, new File(this.f4451c), "share");
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_log);
        U();
        W();
        SettingHelper.O(this);
    }
}
