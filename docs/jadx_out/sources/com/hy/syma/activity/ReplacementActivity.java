package com.hy.syma.activity;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import d4.b1;
import zendesk.core.AnonymousIdentity;
import zendesk.core.Identity;
import zendesk.core.Zendesk;
import zendesk.support.CreateRequest;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.Support;

/* JADX INFO: loaded from: classes.dex */
public class ReplacementActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4260a = "ReportActivity";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4261b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f4262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f4263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConstraintLayout f4264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f4265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CardView f4266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EditText f4267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CardView f4268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Button f4269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.hy.syma.helper.i f4270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    SettingHelper f4271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d4.b1 f4272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f4273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f4274o;

    class b extends d5.f {
        b() {
        }

        @Override // d5.f
        public void onError(d5.a aVar) {
            t4.d0.e(ReplacementActivity.this, R.string.fail_to_upload);
            d4.b1 b1Var = ReplacementActivity.this.f4272m;
            if (b1Var != null) {
                b1Var.dismiss();
                ReplacementActivity.this.f4272m = null;
            }
        }

        @Override // d5.f
        public void onSuccess(Request request) {
            Log.i("Support", " request.getId: " + request.getId() + " " + request.getType() + " " + request.getCreatedAt() + " " + request.getUpdatedAt() + " " + request.getCommentCount() + " " + request.getPublicUpdatedAt());
            ReplacementActivity.this.f4271l.R1(request);
            t4.d0.e(ReplacementActivity.this, R.string.success_to_upload);
            d4.b1 b1Var = ReplacementActivity.this.f4272m;
            if (b1Var != null) {
                b1Var.dismiss();
                ReplacementActivity.this.f4272m = null;
            }
            ReplacementActivity.this.startActivity(new Intent(ReplacementActivity.this, (Class<?>) ReportSuccessActivity.class));
            ReplacementActivity.this.finish();
        }
    }

    private void W(View view) {
        this.f4262c = (ImageView) view.findViewById(R.id.back_img);
        this.f4263d = (TextView) view.findViewById(R.id.title);
        this.f4264e = (ConstraintLayout) view.findViewById(R.id.top_layout);
        this.f4265f = (EditText) view.findViewById(R.id.email_et);
        this.f4266g = (CardView) view.findViewById(R.id.email_card);
        this.f4267h = (EditText) view.findViewById(R.id.order_number_et);
        this.f4268i = (CardView) view.findViewById(R.id.order_number_card);
        this.f4269j = (Button) view.findViewById(R.id.send);
        this.f4273n = view.findViewById(R.id.back_img);
        this.f4274o = view.findViewById(R.id.send);
        this.f4273n.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5124a.X(view2);
            }
        });
        this.f4274o.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5138a.Y(view2);
            }
        });
    }

    private void Z() {
        d4.b1 b1VarF = d4.b1.e(this, R.layout.dialog_progress_delay, new int[]{R.id.constraint_layout}).f(new a());
        this.f4272m = b1VarF;
        b1VarF.i();
        Identity identityBuild = new AnonymousIdentity.Builder().withNameIdentifier(this.f4265f.getText().toString()).withEmailIdentifier(this.f4265f.getText().toString()).build();
        Zendesk zendesk2 = Zendesk.INSTANCE;
        zendesk2.setIdentity(identityBuild);
        Support support = Support.INSTANCE;
        support.init(zendesk2);
        RequestProvider requestProvider = support.provider().requestProvider();
        CreateRequest createRequest = new CreateRequest();
        PackageInfo packageInfoB = t4.a0.b(this);
        createRequest.setSubject("HS GPS V5 replacement");
        createRequest.setDescription((((("Email:" + ((Object) this.f4265f.getText()) + "\n") + "Order number:" + ((Object) this.f4267h.getText()) + "\n") + "AppVersion:" + packageInfoB.versionName + "\n") + "DroneType:" + ((Object) getPackageManager().getApplicationLabel(packageInfoB.applicationInfo)) + "\n") + "AppName:" + getString(packageInfoB.applicationInfo.labelRes) + "\n");
        requestProvider.createRequest(createRequest, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void Y(View view) {
        int id = view.getId();
        if (id == R.id.back_img) {
            onBackPressed();
            return;
        }
        if (id != R.id.send) {
            return;
        }
        String string = this.f4265f.getText().toString();
        if (string.length() == 0) {
            t4.d0.e(this, R.string.please_enter_email);
            return;
        }
        if (!t4.j.a(string)) {
            t4.d0.e(this, R.string.input_email_bad_format);
        } else if (this.f4267h.getText().length() <= 0) {
            t4.d0.e(this, R.string.input_order_number_bad_format);
        } else {
            this.f4271l.f1(this.f4265f.getText().toString());
            Z();
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_replacement);
        W(getWindow().getDecorView());
        SettingHelper settingHelperO = SettingHelper.O(this);
        this.f4271l = settingHelperO;
        this.f4265f.setText(settingHelperO.A());
        this.f4270k = com.hy.syma.helper.i.e(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    class a implements b1.a {
        a() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
        }
    }
}
