package com.hy.syma.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;

/* JADX INFO: loaded from: classes.dex */
public class PolicyActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f4223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f4224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f4225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f4226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4227e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PolicyActivity.this.finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HyApplication.h().f();
        }
    }

    private void a() {
        this.f4223a = (TextView) findViewById(R.id.policy_title);
        this.f4224b = (TextView) findViewById(R.id.policy_content);
        int width = (getWindowManager().getDefaultDisplay().getWidth() * 3) / 5;
        int height = (getWindowManager().getDefaultDisplay().getHeight() * 4) / 5;
        ViewGroup.LayoutParams layoutParams = this.f4224b.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.f4224b.setLayoutParams(layoutParams);
        TextView textView = (TextView) findViewById(R.id.policy_agree);
        this.f4225c = textView;
        textView.setOnClickListener(new a());
        TextView textView2 = (TextView) findViewById(R.id.policy_no);
        this.f4226d = textView2;
        textView2.setOnClickListener(new b());
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        requestWindowFeature(1);
        setFinishOnTouchOutside(false);
        setContentView(R.layout.activity_policy);
        a();
        String stringExtra = getIntent().getStringExtra("policy_title");
        this.f4227e = stringExtra;
        if (stringExtra.equalsIgnoreCase(getString(R.string.policy_privacy_title))) {
            this.f4223a.setText(this.f4227e);
            this.f4224b.setText(Html.fromHtml(getString(R.string.policy_privacy_text), 63));
        } else if (this.f4227e.equalsIgnoreCase(getString(R.string.user_notice_title))) {
            this.f4223a.setText(this.f4227e);
            this.f4224b.setText(Html.fromHtml(getString(R.string.user_notice_text), 63));
        }
    }
}
