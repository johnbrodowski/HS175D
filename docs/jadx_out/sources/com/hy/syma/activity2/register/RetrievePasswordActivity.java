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
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.hy.hs_fly2.R;
import com.hy.syma.activity2.login.LoginActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.UserInfoService;
import com.hy.syma.network.WebRetrofitManager;
import d4.b1;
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
public class RetrievePasswordActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f5592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f5593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EditText f5594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EditText f5595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f5596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f5597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebRetrofitManager f5598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f5599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SettingHelper f5600i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f5602k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b1 f5604m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f5606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f5607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f5608q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f5601j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5603l = 60;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Handler f5605n = new c();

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

    class b extends DigitsKeyListener {
        b() {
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

    class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                RetrievePasswordActivity.this.f5605n.removeMessages(3);
                RetrievePasswordActivity.this.f5596e.setEnabled(true);
                RetrievePasswordActivity.this.f5596e.setText(R.string.get_verification);
                d0.e(RetrievePasswordActivity.this, R.string.network_error);
            }
            if (i7 == 2) {
                RetrievePasswordActivity.this.o0();
                return;
            }
            if (i7 == 3) {
                RetrievePasswordActivity.this.f5603l--;
                if (RetrievePasswordActivity.this.f5603l <= 0) {
                    RetrievePasswordActivity.this.f5596e.setEnabled(true);
                    RetrievePasswordActivity.this.f5596e.setText(R.string.get_verification);
                    return;
                }
                sendEmptyMessageDelayed(3, 1000L);
                RetrievePasswordActivity.this.f5596e.setText(RetrievePasswordActivity.this.f5603l + " s");
                return;
            }
            if (i7 == 4) {
                if (RetrievePasswordActivity.this.f5604m != null && RetrievePasswordActivity.this.f5604m.isAdded()) {
                    RetrievePasswordActivity.this.f5604m.dismiss();
                    RetrievePasswordActivity.this.f5604m = null;
                }
                RetrievePasswordActivity.this.s0();
                return;
            }
            if (i7 == 5) {
                if (RetrievePasswordActivity.this.f5604m == null || !RetrievePasswordActivity.this.f5604m.isAdded()) {
                    return;
                }
                RetrievePasswordActivity.this.f5604m.dismiss();
                RetrievePasswordActivity.this.f5604m = null;
                d0.e(RetrievePasswordActivity.this, R.string.verification_error);
                return;
            }
            if (i7 == 7) {
                d0.g(RetrievePasswordActivity.this, (String) message.obj);
                RetrievePasswordActivity.this.f5605n.removeMessages(3);
                if (RetrievePasswordActivity.this.f5604m != null && RetrievePasswordActivity.this.f5604m.isAdded()) {
                    RetrievePasswordActivity.this.f5604m.dismiss();
                    RetrievePasswordActivity.this.f5604m = null;
                }
                RetrievePasswordActivity.this.f5596e.setEnabled(true);
                RetrievePasswordActivity.this.f5596e.setText(R.string.get_verification);
                return;
            }
            if (i7 == 8) {
                d0.e(RetrievePasswordActivity.this, R.string.retrieve_password_success);
                RetrievePasswordActivity.this.f5605n.sendEmptyMessageDelayed(2, 1000L);
                return;
            }
            if (i7 == 9) {
                RetrievePasswordActivity.this.f5605n.removeMessages(3);
                RetrievePasswordActivity.this.f5596e.setEnabled(true);
                RetrievePasswordActivity.this.f5596e.setText(R.string.get_verification);
                d0.e(RetrievePasswordActivity.this, R.string.account_no_exist);
                return;
            }
            switch (i7) {
                case 16:
                    Object obj = message.obj;
                    if (obj != null) {
                        RetrievePasswordActivity.this.f5599h = (String) obj;
                    }
                    RetrievePasswordActivity.this.f5601j = System.currentTimeMillis();
                    d0.e(RetrievePasswordActivity.this, R.string.sent_successfully);
                    break;
                case 17:
                    d0.e(RetrievePasswordActivity.this, R.string.account_no_exist);
                    break;
                case 18:
                    if (!RetrievePasswordActivity.this.k0()) {
                        RetrievePasswordActivity.this.l0();
                    } else {
                        RetrievePasswordActivity.this.m0();
                    }
                    break;
                case 19:
                    d0.e(RetrievePasswordActivity.this, R.string.account_no_exist);
                    break;
            }
        }
    }

    class d implements Callback {
        d() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            RetrievePasswordActivity.this.f5605n.sendEmptyMessage(1);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful()) {
                RetrievePasswordActivity.this.f5605n.sendEmptyMessage(1);
                return;
            }
            try {
                try {
                    String string = new JSONObject(new String(((ResponseBody) response.body()).bytes())).getString("code");
                    if (string.equals("200")) {
                        RetrievePasswordActivity.this.f5605n.sendEmptyMessage(18);
                    } else if (string.equals("-102")) {
                        RetrievePasswordActivity.this.f5605n.sendEmptyMessage(19);
                    }
                } catch (JSONException e8) {
                    e8.printStackTrace();
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
    }

    class e implements Callback {
        e() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            RetrievePasswordActivity.this.f5605n.sendEmptyMessage(1);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful()) {
                RetrievePasswordActivity.this.f5605n.sendEmptyMessage(1);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(((ResponseBody) response.body()).bytes()));
                String string = jSONObject.getString("code");
                if (string.equals("200")) {
                    RetrievePasswordActivity.this.f5605n.sendMessage(RetrievePasswordActivity.this.f5605n.obtainMessage(16, jSONObject.getString("params")));
                } else if (string.equals("-102")) {
                    RetrievePasswordActivity.this.f5605n.sendEmptyMessage(17);
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            } catch (JSONException e9) {
                e9.printStackTrace();
            }
        }
    }

    class f implements Callback {
        f() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            RetrievePasswordActivity.this.f5605n.sendEmptyMessage(1);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful()) {
                RetrievePasswordActivity.this.f5605n.sendEmptyMessage(1);
                return;
            }
            try {
                try {
                    String string = new JSONObject(new String(((ResponseBody) response.body()).bytes())).getString("code");
                    if (string.equals("200")) {
                        RetrievePasswordActivity.this.f5605n.sendEmptyMessage(8);
                    } else if (string.equals("-102")) {
                        RetrievePasswordActivity.this.f5605n.sendEmptyMessage(9);
                    }
                } catch (JSONException e8) {
                    e8.printStackTrace();
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
    }

    private void j0(View view) {
        this.f5592a = (ImageView) view.findViewById(R.id.back_img);
        this.f5593b = (EditText) view.findViewById(R.id.phone_email_et);
        this.f5594c = (EditText) view.findViewById(R.id.password_et);
        this.f5595d = (EditText) view.findViewById(R.id.verification_et);
        this.f5596e = (TextView) view.findViewById(R.id.get_verification_tv);
        this.f5597f = (TextView) view.findViewById(R.id.register_tv);
        this.f5606o = view.findViewById(R.id.get_verification_tv);
        this.f5607p = view.findViewById(R.id.register_tv);
        this.f5608q = view.findViewById(R.id.back_img);
        this.f5606o.setOnClickListener(new View.OnClickListener() { // from class: n3.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9208a.p0(view2);
            }
        });
        this.f5607p.setOnClickListener(new View.OnClickListener() { // from class: n3.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9209a.q0(view2);
            }
        });
        this.f5608q.setOnClickListener(new View.OnClickListener() { // from class: n3.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9210a.r0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k0() {
        return this.f5593b.getText().toString().matches("^\\d{11}$");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        String strF;
        String string = this.f5593b.getText().toString();
        this.f5602k = string;
        if (n0(string)) {
            this.f5603l = 60;
            this.f5596e.setEnabled(false);
            this.f5605n.sendEmptyMessage(3);
            h4.b bVar = new h4.b("12345678");
            try {
                strF = new p4.c().f(bVar, this.f5593b.getText().toString());
            } catch (JSONException e8) {
                e8.printStackTrace();
                strF = null;
            }
            ((UserInfoService) this.f5598g.getRetrofit().create(UserInfoService.class)).emailPasswordCode(RequestBody.create(MediaType.parse("text/plain"), strF)).enqueue(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        Log.d("getVerificationPhone", "getVerificationPhone");
        this.f5602k = this.f5593b.getText().toString();
        this.f5603l = 60;
        this.f5596e.setEnabled(false);
        this.f5605n.sendEmptyMessage(3);
    }

    private boolean n0(String str) {
        if (e5.f.d(str)) {
            d0.e(this, R.string.user_id_null);
            return false;
        }
        if (u.a(this.f5593b.getText().toString())) {
            return true;
        }
        d0.e(this, R.string.email_format_error);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void r0(View view) {
        int id = view.getId();
        if (id == R.id.back_img) {
            onBackPressed();
            return;
        }
        if (id == R.id.get_verification_tv) {
            if (n0(this.f5593b.getText().toString())) {
                t0();
                return;
            }
            return;
        }
        if (id != R.id.register_tv) {
            return;
        }
        if (this.f5595d.getText().toString().isEmpty() || this.f5595d.getText().toString().equals("")) {
            d0.e(this, R.string.not_verification);
            return;
        }
        if (this.f5594c.getText().toString().length() < 8 || this.f5594c.getText().toString().length() > 16) {
            d0.e(this, R.string.password_8_to_16);
            return;
        }
        if (System.currentTimeMillis() - this.f5601j > 180000) {
            d0.e(this, R.string.code_time_out_3);
        } else if (this.f5595d.getText().toString().toLowerCase().equals(this.f5599h)) {
            s0();
        } else {
            d0.e(this, R.string.verification_error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        RequestBody requestBodyCreate;
        try {
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new p4.f().f(new h4.b("12345678"), new h4.d(this.f5593b.getText().toString(), this.f5594c.getText().toString(), k0() ? "phone" : NotificationCompat.CATEGORY_EMAIL)));
        } catch (JSONException e8) {
            e8.printStackTrace();
            requestBodyCreate = null;
        }
        ((UserInfoService) this.f5598g.getRetrofit().create(UserInfoService.class)).updatePassword(requestBodyCreate).enqueue(new f());
    }

    private void t0() {
        RequestBody requestBodyCreate;
        d0.e(this, R.string.sending_verification_code);
        this.f5602k = this.f5593b.getText().toString();
        try {
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new p4.f().f(new h4.b("12345678"), new h4.d(this.f5602k, "", k0() ? "phone" : NotificationCompat.CATEGORY_EMAIL)));
        } catch (JSONException e8) {
            e8.printStackTrace();
            requestBodyCreate = null;
        }
        ((UserInfoService) this.f5598g.getRetrofit().create(UserInfoService.class)).updatePassword(requestBodyCreate).enqueue(new d());
    }

    public void o0() {
        startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_retrieve_password);
        j0(getWindow().getDecorView());
        this.f5598g = WebRetrofitManager.getInstance();
        this.f5600i = SettingHelper.O(this);
        this.f5594c.setKeyListener(new a());
        this.f5595d.setKeyListener(new b());
    }
}
