package com.hy.syma.activity2.avatar;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.activity.BaseActivity;
import com.hy.syma.activity2.login.LoginActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.network.UserInfoService;
import com.hy.syma.network.WebRetrofitManager;
import d4.i;
import h4.d;
import i4.f;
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

/* JADX INFO: loaded from: classes.dex */
public class AvatarChangeActivity extends BaseActivity implements f {
    private View B;
    private View C;
    private View D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Guideline f5431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Guideline f5432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Guideline f5433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Guideline f5434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Guideline f5435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Guideline f5436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Guideline f5437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f5438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f5439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Guideline f5440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Guideline f5441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView f5442l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f5443m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f5444n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f5445o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f5446p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RecyclerView f5447q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public o3.b f5448r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SettingHelper f5449s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private GridLayoutManager f5450t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WebRetrofitManager f5452v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int[] f5451u = {R$drawable.touxiang1, R$drawable.touxiang2, R$drawable.touxiang3, R$drawable.touxiang4, R$drawable.touxiang5};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private i f5453w = new i();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f5454x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f5455y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f5456z = 2;
    private Handler A = new b();

    class a implements i.a {

        /* JADX INFO: renamed from: com.hy.syma.activity2.avatar.AvatarChangeActivity$a$a, reason: collision with other inner class name */
        class C0040a implements Callback {
            C0040a() {
            }

            @Override // retrofit2.Callback
            public void onFailure(Call call, Throwable th) {
                AvatarChangeActivity.this.A.sendMessage(AvatarChangeActivity.this.A.obtainMessage(1, "register:" + th.toString() + "\n" + call.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call call, Response response) {
                Log.w("jsonObject:", "response.isSuccessful():" + response.isSuccessful());
                if (!response.isSuccessful()) {
                    AvatarChangeActivity.this.A.sendMessage(AvatarChangeActivity.this.A.obtainMessage(1, response.toString()));
                    return;
                }
                try {
                    AvatarChangeActivity.this.A.sendMessage(AvatarChangeActivity.this.A.obtainMessage(0, new String(((ResponseBody) response.body()).bytes())));
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
        }

        a() {
        }

        @Override // d4.i.a
        public void a() {
            RequestBody requestBodyCreate;
            try {
                requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), new p4.f().f(new h4.b("12345678"), new d(AvatarChangeActivity.this.f5449s.r0(), AvatarChangeActivity.this.f5449s.s0(), AvatarChangeActivity.this.f5449s.P())));
            } catch (JSONException e8) {
                e8.printStackTrace();
                requestBodyCreate = null;
            }
            ((UserInfoService) AvatarChangeActivity.this.f5452v.getRetrofit().create(UserInfoService.class)).deregister(requestBodyCreate).enqueue(new C0040a());
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                try {
                    if ("Success".equals(new JSONObject((String) message.obj).getString(NotificationCompat.CATEGORY_MESSAGE))) {
                        AvatarChangeActivity.this.f5449s.c2("");
                        AvatarChangeActivity.this.f5449s.d2("");
                        AvatarChangeActivity.this.f5449s.z1(false);
                        AvatarChangeActivity.this.A.sendEmptyMessageDelayed(2, 100L);
                    } else {
                        d0.e(AvatarChangeActivity.this, R.string.user_pwd_error);
                    }
                    return;
                } catch (JSONException e8) {
                    e8.printStackTrace();
                    d0.e(AvatarChangeActivity.this, R.string.network_error);
                    return;
                }
            }
            if (i7 == 1) {
                d0.e(AvatarChangeActivity.this, R.string.network_error);
                return;
            }
            if (i7 != 2) {
                return;
            }
            AvatarChangeActivity.this.f5449s.z1(false);
            AvatarChangeActivity.this.f5449s.d2("");
            Intent intent = new Intent(AvatarChangeActivity.this, (Class<?>) LoginActivity.class);
            intent.putExtra("extra_login_LAUNCH", true);
            AvatarChangeActivity.this.startActivity(intent);
            AvatarChangeActivity.this.finish();
        }
    }

    private void a0(View view) {
        this.f5431a = (Guideline) view.findViewById(R.id.line_h_12);
        this.f5432b = (Guideline) view.findViewById(R.id.line_h_15);
        this.f5433c = (Guideline) view.findViewById(R.id.line_h_93);
        this.f5434d = (Guideline) view.findViewById(R.id.line_v_02);
        this.f5435e = (Guideline) view.findViewById(R.id.line_v_38);
        this.f5436f = (Guideline) view.findViewById(R.id.line_v_41);
        this.f5437g = (Guideline) view.findViewById(R.id.line_v_97);
        this.f5438h = (ImageView) view.findViewById(R.id.back_img);
        this.f5439i = (TextView) view.findViewById(R.id.title_tv);
        this.f5440j = (Guideline) view.findViewById(R.id.line_c_v_10);
        this.f5441k = (Guideline) view.findViewById(R.id.line_c_v_90);
        this.f5442l = (ImageView) view.findViewById(R.id.avatar_img);
        this.f5443m = (TextView) view.findViewById(R.id.user_name_tv);
        this.f5444n = (ImageView) view.findViewById(R.id.user_name_img);
        this.f5445o = (TextView) view.findViewById(R.id.deregister_tv);
        this.f5446p = (TextView) view.findViewById(R.id.out_tv);
        this.f5447q = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.B = view.findViewById(R.id.back_img);
        this.C = view.findViewById(R.id.deregister_tv);
        this.D = view.findViewById(R.id.out_tv);
        this.B.setOnClickListener(new View.OnClickListener() { // from class: j3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8623a.d0(view2);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: j3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8624a.e0(view2);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: j3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8625a.f0(view2);
            }
        });
    }

    private int b0(int i7) {
        return this.f5451u[i7];
    }

    private void c0() {
        this.f5447q.setLayoutManager(this.f5450t);
        this.f5447q.setHasFixedSize(true);
        ((SimpleItemAnimator) this.f5447q.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5447q.getItemAnimator().setChangeDuration(0L);
        o3.b bVar = new o3.b(this.f5451u);
        this.f5448r = bVar;
        bVar.c(this);
        this.f5447q.setAdapter(this.f5448r);
    }

    private void g0(boolean z7) {
        if (!z7) {
            if (this.f5453w.isVisible()) {
                this.f5453w.dismiss();
            }
        } else {
            this.f5453w.l(new a());
            if (this.f5453w.isVisible()) {
                return;
            }
            this.f5453w.show(getSupportFragmentManager(), i.class.getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void f0(View view) {
        int id = view.getId();
        if (id == R.id.back_img) {
            onBackPressed();
        } else if (id == R.id.deregister_tv) {
            g0(true);
        } else {
            if (id != R.id.out_tv) {
                return;
            }
            this.A.sendEmptyMessage(2);
        }
    }

    @Override // i4.f
    public void a(View view, int i7) {
        this.f5442l.setImageResource(b0(i7));
        this.f5449s.J0(i7 + 1);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_change_avatar);
        a0(getWindow().getDecorView());
        this.f5439i.setText(R.string.change_avatar);
        this.f5452v = WebRetrofitManager.getInstance();
        this.f5449s = SettingHelper.O(this);
        this.f5450t = new GridLayoutManager(this, 4);
        c0();
        if (this.f5449s.y0()) {
            this.f5443m.setText(this.f5449s.r0());
            int iC = this.f5449s.c();
            if (iC <= 0) {
                this.f5448r.d(-1);
                return;
            }
            int i7 = iC - 1;
            this.f5442l.setImageResource(b0(i7));
            this.f5448r.d(i7);
        }
    }
}
