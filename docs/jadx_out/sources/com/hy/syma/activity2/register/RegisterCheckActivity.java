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
import com.hy.syma.HyApplication;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.activity2.login.LoginActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.UserInfoService;
import com.hy.syma.network.WebRetrofitManager;
import java.io.IOException;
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
import t4.u;

/* JADX INFO: loaded from: classes.dex */
public class RegisterCheckActivity extends BaseActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Guideline f5571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Guideline f5572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Guideline f5573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f5574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f5575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private EditText f5576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f5577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f5578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f5579m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private WebRetrofitManager f5580n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f5581o;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f5586t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f5587u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5567a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5568b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5569c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5570d = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5582p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5583q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f5584r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f5585s = new d();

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
            return u.f10963a.toCharArray();
        }

        @Override // android.text.method.DigitsKeyListener, android.text.method.KeyListener
        public int getInputType() {
            return 128;
        }
    }

    class c implements Callback {
        c() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            RegisterCheckActivity.this.f5585s.sendMessage(RegisterCheckActivity.this.f5585s.obtainMessage(1, "register:" + th.toString() + "\n" + call.toString()));
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful()) {
                RegisterCheckActivity.this.f5585s.sendMessage(RegisterCheckActivity.this.f5585s.obtainMessage(1, response.toString()));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(((ResponseBody) response.body()).bytes()));
                Log.d("setPwd", "jsonObject:" + jSONObject.toString());
                String string = jSONObject.getString("code");
                if (string.equals("200")) {
                    RegisterCheckActivity.this.f5585s.sendEmptyMessage(0);
                } else if (string.equals("-101")) {
                    RegisterCheckActivity.this.f5585s.sendEmptyMessage(3);
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            } catch (JSONException e9) {
                e9.printStackTrace();
            }
        }
    }

    class d extends Handler {
        d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                d0.e(RegisterCheckActivity.this, R.string.register_success);
                SettingHelper settingHelperO = SettingHelper.O(RegisterCheckActivity.this);
                settingHelperO.c2(RegisterCheckActivity.this.f5584r);
                settingHelperO.d2(RegisterCheckActivity.this.f5581o);
                RegisterCheckActivity.this.f5585s.sendEmptyMessageDelayed(2, 1000L);
                return;
            }
            if (i7 == 1) {
                d0.e(RegisterCheckActivity.this, R.string.network_error);
                return;
            }
            if (i7 != 2) {
                if (i7 != 3) {
                    return;
                }
                d0.e(RegisterCheckActivity.this, R.string.repeat_register);
            } else {
                Intent intent = new Intent(RegisterCheckActivity.this, (Class<?>) LoginActivity.class);
                intent.putExtra("extra_login_LAUNCH", RegisterCheckActivity.this.f5583q);
                HyApplication.h().m(RegisterActivity.class.getName());
                RegisterCheckActivity.this.startActivity(intent);
                RegisterCheckActivity.this.finish();
            }
        }
    }

    private void a0(View view) {
        this.f5571e = (Guideline) view.findViewById(R.id.line_031);
        this.f5572f = (Guideline) view.findViewById(R.id.line_36);
        this.f5573g = (Guideline) view.findViewById(R.id.line_76);
        this.f5574h = (ImageView) view.findViewById(R.id.back_img);
        this.f5575i = (EditText) view.findViewById(R.id.password_et);
        this.f5576j = (EditText) view.findViewById(R.id.password_et1);
        this.f5577k = (EditText) view.findViewById(R.id.phone_email_et);
        this.f5578l = (TextView) view.findViewById(R.id.register_tv);
        this.f5579m = (TextView) view.findViewById(R.id.login_type_tv);
        this.f5586t = view.findViewById(R.id.register_tv);
        this.f5587u = view.findViewById(R.id.back_img);
        this.f5586t.setOnClickListener(new View.OnClickListener() { // from class: n3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9206a.c0(view2);
            }
        });
        this.f5587u.setOnClickListener(new View.OnClickListener() { // from class: n3.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f9207a.d0(view2);
            }
        });
    }

    private void b0() {
        String string = this.f5575i.getText().toString();
        String string2 = this.f5576j.getText().toString();
        if (!string.equals(string2)) {
            d0.e(this, R.string.pwd_check_error);
        } else if (string2.length() < 8 || string2.length() > 16) {
            d0.e(this, R.string.password_8_to_16);
        } else {
            e0();
        }
    }

    private void e0() {
        RequestBody requestBodyCreate;
        h4.b bVar = new h4.b("12345678");
        this.f5581o = this.f5575i.getText().toString();
        Log.d("setPwd", "setPwd:" + this.f5577k.getText().toString());
        try {
            requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new f().f(bVar, new h4.d(this.f5584r, this.f5581o, this.f5582p ? "phone" : NotificationCompat.CATEGORY_EMAIL)));
        } catch (JSONException e8) {
            e8.printStackTrace();
            requestBodyCreate = null;
        }
        ((UserInfoService) this.f5580n.getRetrofit().create(UserInfoService.class)).register(requestBodyCreate).enqueue(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void d0(View view) {
        int id = view.getId();
        if (id == R.id.back_img) {
            onBackPressed();
        } else {
            if (id != R.id.register_tv) {
                return;
            }
            b0();
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_register_check);
        a0(getWindow().getDecorView());
        this.f5580n = WebRetrofitManager.getInstance();
        boolean booleanExtra = getIntent().getBooleanExtra("extra_login_type", false);
        this.f5582p = booleanExtra;
        if (booleanExtra) {
            this.f5579m.setText(R.string.register_type_phone);
        } else {
            this.f5579m.setText(R.string.register_type_email);
        }
        String stringExtra = getIntent().getStringExtra("extra_login_name");
        this.f5584r = stringExtra;
        this.f5577k.setText(stringExtra);
        this.f5583q = getIntent().getBooleanExtra("extra_login_LAUNCH", false);
        this.f5575i.setKeyListener(new a());
        this.f5576j.setKeyListener(new b());
    }
}
