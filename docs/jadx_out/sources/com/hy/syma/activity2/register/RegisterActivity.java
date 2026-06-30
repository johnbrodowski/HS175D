package com.hy.syma.activity2.register;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.app.NotificationCompat;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.UserInfoService;
import com.hy.syma.network.WebRetrofitManager;
import d4.b1;
import e5.f;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import t4.d0;
import t4.u;

/* JADX INFO: loaded from: classes.dex */
public class RegisterActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Guideline f5537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Guideline f5538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Guideline f5539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f5540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EditText f5541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f5542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f5543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f5544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f5545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f5546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f5547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f5548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WebRetrofitManager f5549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f5550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SettingHelper f5551o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b1 f5553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f5554r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f5558v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f5559w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f5560x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f5561y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f5562z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f5552p = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5555s = 60;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Handler f5556t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5557u = false;

    class a extends DigitsKeyListener {
        a() {
        }

        @Override // android.text.method.DigitsKeyListener, android.text.method.NumberKeyListener
        protected char[] getAcceptedChars() {
            return u.f10964b.toCharArray();
        }

        @Override // android.text.method.DigitsKeyListener, android.text.method.KeyListener
        public int getInputType() {
            return 128;
        }
    }

    class b implements Callback {
        b() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            RegisterActivity.this.f5556t.sendMessage(RegisterActivity.this.f5556t.obtainMessage(1, "register:" + th.toString() + "\n" + call.toString()));
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            Log.d("getVerificationPhone", "getVerificationPhone:" + call.request().toString());
            if (!response.isSuccessful()) {
                RegisterActivity.this.f5556t.sendMessage(RegisterActivity.this.f5556t.obtainMessage(1, response.toString()));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(((ResponseBody) response.body()).bytes()));
                String string = jSONObject.getString("code");
                if (string.equals("200")) {
                    RegisterActivity.this.f5556t.sendMessage(RegisterActivity.this.f5556t.obtainMessage(16, jSONObject.getString("params")));
                } else if (string.equals("msg_register_repeat")) {
                    RegisterActivity.this.f5556t.sendEmptyMessage(17);
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            } catch (JSONException e9) {
                e9.printStackTrace();
            }
        }
    }

    class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                RegisterActivity.this.f5556t.removeMessages(3);
                RegisterActivity.this.f5543g.setEnabled(true);
                RegisterActivity.this.f5543g.setText(R.string.get_verification);
                d0.e(RegisterActivity.this, R.string.network_error);
            }
            if (i7 == 7) {
                d0.g(RegisterActivity.this, (String) message.obj);
                if (RegisterActivity.this.f5553q != null && RegisterActivity.this.f5553q.isAdded()) {
                    RegisterActivity.this.f5553q.dismiss();
                    RegisterActivity.this.f5553q = null;
                }
                RegisterActivity.this.f5556t.removeMessages(3);
                RegisterActivity.this.f5543g.setEnabled(true);
                RegisterActivity.this.f5543g.setText(R.string.get_verification);
                return;
            }
            if (i7 == 3) {
                RegisterActivity.this.f5555s--;
                if (RegisterActivity.this.f5555s <= 0) {
                    RegisterActivity.this.f5543g.setEnabled(true);
                    RegisterActivity.this.f5543g.setText(R.string.get_verification);
                    return;
                }
                sendEmptyMessageDelayed(3, 1000L);
                RegisterActivity.this.f5543g.setText(RegisterActivity.this.f5555s + " s");
                return;
            }
            if (i7 == 4) {
                if (RegisterActivity.this.f5553q != null && RegisterActivity.this.f5553q.isAdded()) {
                    RegisterActivity.this.f5553q.dismiss();
                    RegisterActivity.this.f5553q = null;
                }
                RegisterActivity.this.q0();
                return;
            }
            if (i7 == 5) {
                if (RegisterActivity.this.f5553q == null || !RegisterActivity.this.f5553q.isAdded()) {
                    return;
                }
                RegisterActivity.this.f5553q.dismiss();
                RegisterActivity.this.f5553q = null;
                d0.e(RegisterActivity.this, R.string.verification_error);
                return;
            }
            switch (i7) {
                case 16:
                    Object obj = message.obj;
                    if (obj != null) {
                        RegisterActivity.this.f5550n = (String) obj;
                    }
                    RegisterActivity.this.f5552p = System.currentTimeMillis();
                    d0.e(RegisterActivity.this, R.string.sent_successfully);
                    break;
                case 17:
                    RegisterActivity.this.f5556t.removeMessages(3);
                    RegisterActivity.this.f5543g.setEnabled(true);
                    RegisterActivity.this.f5543g.setText(R.string.get_verification);
                    d0.e(RegisterActivity.this, R.string.repeat_register);
                    break;
                case 18:
                    d0.e(RegisterActivity.this, R.string.repeat_register);
                    break;
                case 19:
                    RegisterActivity.this.n0();
                    break;
            }
        }
    }

    class d implements Callback {
        d() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            Log.e("getVerificationPhone", "getVerificationPhone:" + th.toString());
            RegisterActivity.this.f5556t.sendEmptyMessage(1);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0066 -> B:20:0x0078). Please report as a decompilation issue!!! */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            Log.d("getVerificationPhone", "getVerificationPhone:" + response.toString());
            try {
                if (!response.isSuccessful()) {
                    RegisterActivity.this.f5556t.sendEmptyMessage(1);
                    return;
                }
                try {
                    String string = new JSONObject(new String(((ResponseBody) response.body()).bytes())).getString("code");
                    if (string.equals("200")) {
                        RegisterActivity.this.f5556t.sendEmptyMessage(18);
                    } else if (string.equals("-102")) {
                        RegisterActivity.this.f5556t.sendEmptyMessage(19);
                    }
                } catch (JSONException e8) {
                    e8.printStackTrace();
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
    }

    private void i0(View view) {
        this.f5537a = (Guideline) view.findViewById(R.id.line_031);
        this.f5538b = (Guideline) view.findViewById(R.id.line_36);
        this.f5539c = (Guideline) view.findViewById(R.id.line_76);
        this.f5540d = (ImageView) view.findViewById(R.id.back_img);
        this.f5541e = (EditText) view.findViewById(R.id.phone_email_et);
        this.f5542f = (EditText) view.findViewById(R.id.verification_et);
        this.f5543g = (TextView) view.findViewById(R.id.get_verification_tv);
        this.f5544h = (TextView) view.findViewById(R.id.register_tv);
        this.f5545i = (TextView) view.findViewById(R.id.login_info_tv);
        this.f5546j = (ImageView) view.findViewById(R.id.login_type_right_img);
        this.f5547k = (TextView) view.findViewById(R.id.login_type_right_tv);
        this.f5548l = (TextView) view.findViewById(R.id.login_type_tv);
        this.f5558v = view.findViewById(R.id.get_verification_tv);
        this.f5559w = view.findViewById(R.id.register_tv);
        this.f5560x = view.findViewById(R.id.back_img);
        this.f5561y = view.findViewById(R.id.login_type_right_img);
        this.f5562z = view.findViewById(R.id.login_type_right_tv);
        this.f5558v.setOnClickListener(new View.OnClickListener() { // from class: n3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9201a.r0(view2);
            }
        });
        this.f5559w.setOnClickListener(new View.OnClickListener() { // from class: n3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9202a.s0(view2);
            }
        });
        this.f5560x.setOnClickListener(new View.OnClickListener() { // from class: n3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9203a.t0(view2);
            }
        });
        this.f5561y.setOnClickListener(new View.OnClickListener() { // from class: n3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9204a.u0(view2);
            }
        });
        this.f5562z.setOnClickListener(new View.OnClickListener() { // from class: n3.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9205a.v0(view2);
            }
        });
    }

    private void l0() {
        if (this.f5542f.getText().toString().isEmpty() || this.f5542f.getText().toString().equals("")) {
            d0.e(this, R.string.not_verification);
            return;
        }
        if (m0()) {
            if (!u.b(this.f5541e.getText().toString())) {
                d0.e(this, R.string.phone_format_error);
                return;
            }
        } else if (!u.a(this.f5541e.getText().toString())) {
            d0.e(this, R.string.email_format_error);
            return;
        }
        if (System.currentTimeMillis() - this.f5552p > 180000) {
            d0.e(this, R.string.code_time_out_3);
        } else if (this.f5542f.getText().toString().toLowerCase().equals(this.f5550n)) {
            q0();
        } else {
            d0.e(this, R.string.verification_error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        String strF;
        String string = this.f5541e.getText().toString();
        this.f5554r = string;
        if (p0(string)) {
            this.f5556t.sendEmptyMessage(3);
            this.f5555s = 60;
            this.f5543g.setEnabled(false);
            h4.b bVar = new h4.b("12345678");
            try {
                strF = new p4.c().f(bVar, this.f5541e.getText().toString());
            } catch (JSONException e8) {
                e8.printStackTrace();
                strF = null;
            }
            ((UserInfoService) this.f5549m.getRetrofit().create(UserInfoService.class)).emailRegisterCode(RequestBody.create(MediaType.parse("text/plain"), strF)).enqueue(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void v0(View view) {
        switch (view.getId()) {
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.get_verification_tv /* 2131296719 */:
                if (p0(this.f5541e.getText().toString())) {
                    y0();
                    break;
                }
                break;
            case R.id.login_type_right_img /* 2131297036 */:
            case R.id.login_type_right_tv /* 2131297037 */:
                if (!m0()) {
                    x0(true);
                    k0();
                } else {
                    x0(false);
                    j0();
                }
                break;
            case R.id.register_tv /* 2131297362 */:
                l0();
                break;
        }
    }

    private boolean p0(String str) {
        if (f.d(str)) {
            d0.e(this, R.string.user_id_null);
            return false;
        }
        if (u.a(this.f5541e.getText().toString())) {
            return true;
        }
        d0.e(this, R.string.email_format_error);
        return false;
    }

    private void y0() {
        RequestBody requestBodyCreate;
        d0.e(this, R.string.sending_verification_code);
        this.f5554r = this.f5541e.getText().toString();
        try {
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new p4.f().f(new h4.b("12345678"), new h4.d(this.f5554r, "", m0() ? "phone" : NotificationCompat.CATEGORY_EMAIL)));
        } catch (JSONException e8) {
            e8.printStackTrace();
            requestBodyCreate = null;
        }
        ((UserInfoService) this.f5549m.getRetrofit().create(UserInfoService.class)).updatePassword(requestBodyCreate).enqueue(new d());
    }

    public void j0() {
        this.f5546j.setImageResource(R$drawable.fly_shouji);
        this.f5547k.setText(R.string.register_type_phone);
        this.f5548l.setText(R.string.register_type_email);
        this.f5541e.setHint(R.string.login_email);
        this.f5541e.setInputType(1);
        this.f5542f.setInputType(1);
        this.f5545i.setVisibility(4);
    }

    public void k0() {
        this.f5546j.setImageResource(R$drawable.fly_youxiang);
        this.f5547k.setText(R.string.register_type_email);
        this.f5548l.setText(R.string.register_type_phone);
        this.f5541e.setHint(R.string.login_phone);
        this.f5541e.setInputType(2);
        this.f5542f.setInputType(2);
        this.f5545i.setVisibility(0);
    }

    public boolean m0() {
        return this.f5557u;
    }

    public void o0() {
        this.f5546j.setVisibility(4);
        this.f5547k.setVisibility(4);
        this.f5545i.setVisibility(4);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_register);
        i0(getWindow().getDecorView());
        this.f5549m = WebRetrofitManager.getInstance();
        w0();
        this.f5551o = SettingHelper.O(this);
        this.f5542f.setKeyListener(new a());
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f5556t.removeCallbacksAndMessages(null);
    }

    public void q0() {
        SettingHelper.O(this).t1(this.f5557u ? "username" : NotificationCompat.CATEGORY_EMAIL);
        Intent intent = new Intent(this, (Class<?>) RegisterCheckActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("extra_login_LAUNCH", getIntent().getBooleanExtra("extra_login_LAUNCH", false));
        bundle.putBoolean("extra_login_type", m0());
        bundle.putString("extra_login_name", this.f5541e.getText().toString());
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void w0() {
        o0();
        j0();
    }

    public void x0(boolean z7) {
        this.f5557u = z7;
    }
}
