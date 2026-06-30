package com.hy.syma.activity2.login;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.activity.StartUpActivity;
import com.hy.syma.activity2.CenterActivity;
import com.hy.syma.activity2.register.RegisterActivity;
import com.hy.syma.activity2.register.RetrievePasswordActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.RetrofitManager;
import com.hy.syma.network.UserInfoService;
import d4.b1;
import java.io.IOException;
import java.util.Locale;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p4.f;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import t4.d0;
import t4.k;
import t4.u;

/* JADX INFO: loaded from: classes.dex */
public class LoginActivity extends BaseActivity {
    private View B;
    private View C;
    private View D;
    private View E;
    private View F;
    private View G;
    private View H;
    private View I;
    private View J;
    private View K;
    private View L;
    private View M;
    private View N;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f5493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f5494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EditText f5495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f5496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f5497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f5498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView f5499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImageView f5500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f5501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f5502o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f5503p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f5504q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f5505r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f5506s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f5507t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private RetrofitManager f5508u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    SettingHelper f5509v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f5510w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f5511x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5488a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5489b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5490c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5491d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5492e = "LoginActivity";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5512y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f5513z = false;
    private Handler A = new e();

    class a extends DigitsKeyListener {
        a() {
        }

        @Override // android.text.method.DigitsKeyListener, android.text.method.NumberKeyListener
        protected char[] getAcceptedChars() {
            return u.f10963a.toCharArray();
        }

        @Override // android.text.method.DigitsKeyListener, android.text.method.KeyListener
        public int getInputType() {
            return 128;
        }
    }

    class b implements b1.a {
        b() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, b1 b1Var) {
            ((BaseActivity) LoginActivity.this).soundPoolHelper.k(((BaseActivity) LoginActivity.this).soundPoolHelper.f5837c);
            b1Var.dismiss();
        }
    }

    class c implements b1.a {
        c() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, b1 b1Var) {
            ((BaseActivity) LoginActivity.this).soundPoolHelper.k(((BaseActivity) LoginActivity.this).soundPoolHelper.f5837c);
            b1Var.dismiss();
        }
    }

    class d implements Callback {
        d() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            LoginActivity.this.A.sendMessage(LoginActivity.this.A.obtainMessage(1, "register:" + th.toString() + "\n" + call.toString()));
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful()) {
                LoginActivity.this.A.sendMessage(LoginActivity.this.A.obtainMessage(1, response.toString()));
                return;
            }
            try {
                LoginActivity.this.A.sendMessage(LoginActivity.this.A.obtainMessage(0, new String(((ResponseBody) response.body()).bytes())));
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }

    class e extends Handler {
        e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 != 0) {
                if (i7 == 1) {
                    d0.e(LoginActivity.this, R.string.network_error);
                    return;
                }
                if (i7 != 2) {
                    return;
                }
                if (LoginActivity.this.f5512y) {
                    LoginActivity.this.startActivity(new Intent(LoginActivity.this, (Class<?>) StartUpActivity.class));
                } else {
                    LoginActivity.this.startActivity(new Intent(LoginActivity.this, (Class<?>) CenterActivity.class));
                }
                LoginActivity.this.finish();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject((String) message.obj);
                String string = jSONObject.getString("code");
                if (string.equals("200")) {
                    LoginActivity loginActivity = LoginActivity.this;
                    loginActivity.f5509v.c2(loginActivity.f5510w);
                    LoginActivity loginActivity2 = LoginActivity.this;
                    loginActivity2.f5509v.d2(loginActivity2.f5511x);
                    LoginActivity.this.f5509v.z1(true);
                    LoginActivity.this.f5509v.b2(jSONObject.getInt("params"));
                    LoginActivity.this.f5509v.H0(-1);
                    LoginActivity.this.A.sendEmptyMessageDelayed(2, 100L);
                } else if (string.equals("-102")) {
                    d0.e(LoginActivity.this, R.string.account_no_exist);
                } else {
                    d0.e(LoginActivity.this, R.string.user_pwd_error);
                }
            } catch (JSONException e8) {
                e8.printStackTrace();
                d0.e(LoginActivity.this, R.string.network_error);
            }
        }
    }

    private void H0() {
        RequestBody requestBodyCreate;
        if (s0()) {
            if (!u.b(this.f5494g.getText().toString())) {
                d0.e(this, R.string.phone_format_error);
                return;
            }
        } else if (!u.a(this.f5494g.getText().toString())) {
            d0.e(this, R.string.email_format_error);
            return;
        }
        if (this.f5494g.getText().toString().isEmpty() || this.f5494g.getText().toString().equals("")) {
            d0.e(this, R.string.user_id_null);
            return;
        }
        if (this.f5495h.getText().toString().isEmpty() || this.f5495h.getText().toString().equals("")) {
            d0.e(this, R.string.user_pwd_null);
            return;
        }
        if (!this.f5502o.isSelected()) {
            d0.e(this, R.string.chick_policy_privacy_tips);
            return;
        }
        h4.b bVar = new h4.b("12345678");
        this.f5510w = this.f5494g.getText().toString();
        String string = this.f5495h.getText().toString();
        this.f5511x = string;
        try {
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new f().f(bVar, new h4.d(this.f5510w, string, s0() ? "phone" : NotificationCompat.CATEGORY_EMAIL)));
        } catch (JSONException e8) {
            e8.printStackTrace();
            requestBodyCreate = null;
        }
        ((UserInfoService) this.f5508u.getRetrofit().create(UserInfoService.class)).login(requestBodyCreate).enqueue(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void z0(View view) {
        switch (view.getId()) {
            case R.id.back_img /* 2131296398 */:
            case R.id.visitor_tv /* 2131297850 */:
                onBackPressed();
                break;
            case R.id.forgot_password_tv /* 2131296704 */:
                startActivity(new Intent(this, (Class<?>) RetrievePasswordActivity.class));
                break;
            case R.id.login_tv /* 2131297035 */:
                H0();
                break;
            case R.id.login_type_right_img /* 2131297036 */:
            case R.id.login_type_right_tv /* 2131297037 */:
                if (!s0()) {
                    K0(true);
                    r0();
                } else {
                    K0(false);
                    q0();
                }
                break;
            case R.id.privacy_agreement_tv /* 2131297305 */:
                b1.e(this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new b()).h(getString(R.string.policy_privacy_text), R.id.content_tv).h(getString(R.string.policy_privacy_title), R.id.title_tv).i();
                break;
            case R.id.read_select_img /* 2131297347 */:
                this.f5509v.Q0(true ^ this.f5502o.isSelected());
                J0();
                break;
            case R.id.register_tv /* 2131297362 */:
                if (!this.f5502o.isSelected()) {
                    d0.e(this, R.string.chick_policy_privacy_tips);
                } else {
                    Intent intent = new Intent(this, (Class<?>) RegisterActivity.class);
                    intent.putExtra("extra_login_type", s0());
                    intent.putExtra("extra_login_LAUNCH", this.f5512y);
                    startActivity(intent);
                }
                break;
            case R.id.user_terms_tv /* 2131297821 */:
                b1.e(this, R.layout.dialog_check_scorll, new int[]{R.id.submit_tv}).f(new c()).h(getString(R.string.user_notice_text), R.id.content_tv).h(getString(R.string.user_notice_title), R.id.title_tv).i();
                break;
        }
    }

    private void p0(View view) {
        this.f5493f = (ImageView) view.findViewById(R.id.back_img);
        this.f5494g = (EditText) view.findViewById(R.id.phone_email_et);
        this.f5495h = (EditText) view.findViewById(R.id.password_et);
        this.f5496i = (TextView) view.findViewById(R.id.login_tv);
        this.f5497j = (TextView) view.findViewById(R.id.register_tv);
        this.f5498k = (TextView) view.findViewById(R.id.forgot_password_tv);
        this.f5499l = (ImageView) view.findViewById(R.id.qq_img);
        this.f5500m = (ImageView) view.findViewById(R.id.wechat_img);
        this.f5501n = (ImageView) view.findViewById(R.id.weibo_img);
        this.f5502o = (ImageView) view.findViewById(R.id.read_select_img);
        this.f5503p = (TextView) view.findViewById(R.id.read_select_tv);
        this.f5504q = (TextView) view.findViewById(R.id.user_terms_tv);
        this.f5505r = (ImageView) view.findViewById(R.id.login_type_right_img);
        this.f5506s = (TextView) view.findViewById(R.id.login_type_right_tv);
        this.f5507t = (TextView) view.findViewById(R.id.login_type_tv);
        this.B = view.findViewById(R.id.back_img);
        this.C = view.findViewById(R.id.login_tv);
        this.D = view.findViewById(R.id.register_tv);
        this.E = view.findViewById(R.id.forgot_password_tv);
        this.F = view.findViewById(R.id.qq_img);
        this.G = view.findViewById(R.id.privacy_agreement_tv);
        this.H = view.findViewById(R.id.user_terms_tv);
        this.I = view.findViewById(R.id.read_select_img);
        this.J = view.findViewById(R.id.visitor_tv);
        this.K = view.findViewById(R.id.wechat_img);
        this.L = view.findViewById(R.id.weibo_img);
        this.M = view.findViewById(R.id.login_type_right_img);
        this.N = view.findViewById(R.id.login_type_right_tv);
        this.B.setOnClickListener(new View.OnClickListener() { // from class: l3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8888a.u0(view2);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: l3.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8895a.v0(view2);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: l3.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8896a.z0(view2);
            }
        });
        this.E.setOnClickListener(new View.OnClickListener() { // from class: l3.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8897a.A0(view2);
            }
        });
        this.F.setOnClickListener(new View.OnClickListener() { // from class: l3.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8898a.B0(view2);
            }
        });
        this.G.setOnClickListener(new View.OnClickListener() { // from class: l3.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8899a.C0(view2);
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: l3.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8900a.D0(view2);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: l3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8889a.E0(view2);
            }
        });
        this.J.setOnClickListener(new View.OnClickListener() { // from class: l3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8890a.F0(view2);
            }
        });
        this.K.setOnClickListener(new View.OnClickListener() { // from class: l3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8891a.G0(view2);
            }
        });
        this.L.setOnClickListener(new View.OnClickListener() { // from class: l3.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8892a.w0(view2);
            }
        });
        this.M.setOnClickListener(new View.OnClickListener() { // from class: l3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8893a.x0(view2);
            }
        });
        this.N.setOnClickListener(new View.OnClickListener() { // from class: l3.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8894a.y0(view2);
            }
        });
    }

    public void I0() {
        if (!k.b(this.f5509v.d0(), this.f5509v.e0()) || this.f5509v.Q().equals(Locale.CHINESE.getLanguage())) {
            return;
        }
        t0();
    }

    public void J0() {
        if (this.f5509v.v0()) {
            this.f5502o.setSelected(true);
            this.f5502o.setImageResource(R$drawable.gouxuan_pre);
        } else {
            this.f5502o.setSelected(false);
            this.f5502o.setImageResource(R$drawable.gouxuan);
        }
    }

    public void K0(boolean z7) {
        this.f5513z = z7;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f5512y) {
            super.onBackPressed();
        } else {
            startActivity(new Intent(this, (Class<?>) StartUpActivity.class));
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d("onConfigurationChanged", "headPresenter--  onConfigurationChanged----------------- ");
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login);
        p0(getWindow().getDecorView());
        Log.i("LoginActivity", "onCreate");
        this.f5508u = RetrofitManager.getInstance();
        this.f5509v = SettingHelper.O(this);
        I0();
        this.f5512y = getIntent().getBooleanExtra("extra_login_LAUNCH", false);
        J0();
        this.f5495h.setKeyListener(new a());
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Log.i("LoginActivity", "onDestroy");
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (s0() && this.f5509v.P().equals("phone")) {
            this.f5494g.setText(this.f5509v.r0());
        } else {
            if (s0() || !this.f5509v.P().equals(NotificationCompat.CATEGORY_EMAIL)) {
                return;
            }
            this.f5494g.setText(this.f5509v.r0());
        }
    }

    public void q0() {
        this.f5505r.setImageResource(R$drawable.fly_shouji);
        this.f5506s.setText(R.string.login_type_phone);
        this.f5507t.setText(R.string.login_type_email);
        this.f5494g.setHint(R.string.login_email);
        this.f5494g.setText("");
        this.f5495h.setText("");
        this.f5494g.setInputType(1);
    }

    public void r0() {
        this.f5505r.setImageResource(R$drawable.fly_youxiang);
        this.f5506s.setText(R.string.login_type_email);
        this.f5507t.setText(R.string.login_type_phone);
        this.f5494g.setHint(R.string.login_phone);
        this.f5494g.setText("");
        this.f5495h.setText("");
        this.f5494g.setInputType(2);
    }

    public boolean s0() {
        return this.f5513z;
    }

    public void t0() {
        this.f5505r.setVisibility(4);
        this.f5506s.setVisibility(4);
    }
}
