package com.hy.syma.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Vibrator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.net.MailTo;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.SettingHelper;
import java.util.Locale;
import zendesk.support.requestlist.RequestListActivity;

/* JADX INFO: loaded from: classes.dex */
public class SupportActivity extends BaseActivity {
    private View A;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f4648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f4649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConstraintLayout f4650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f4651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f4652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f4653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ConstraintLayout f4654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f4655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConstraintLayout f4656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f4657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f4658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ConstraintLayout f4659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f4660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f4661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f4662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f4663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f4664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ConstraintLayout f4665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f4666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f4667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ConstraintLayout f4668u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f4669v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ConstraintLayout f4670w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Handler f4671x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String[] f4672y = {"android.permission.CALL_PHONE"};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MessageReceiver f4673z;

    public class MessageReceiver extends BroadcastReceiver {
        public MessageReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SupportActivity.this.A0(intent.getIntExtra("UnreadMessageCount", 0));
        }
    }

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 4) {
                return;
            }
            SupportActivity.this.y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(final int i7) {
        runOnUiThread(new Runnable() { // from class: com.hy.syma.activity.ya
            @Override // java.lang.Runnable
            public final void run() {
                this.f5385a.x0(i7);
            }
        });
    }

    private void j0(View view) {
        this.f4648a = (ImageView) view.findViewById(R.id.back_img);
        this.f4649b = (TextView) view.findViewById(R.id.title);
        this.f4650c = (ConstraintLayout) view.findViewById(R.id.top_layout);
        this.f4651d = (ImageView) view.findViewById(R.id.img1);
        this.f4652e = (TextView) view.findViewById(R.id.red_ball);
        this.f4653f = (ImageView) view.findViewById(R.id.img0);
        this.f4654g = (ConstraintLayout) view.findViewById(R.id.online_layout);
        this.f4655h = (ImageView) view.findViewById(R.id.go_img);
        this.f4656i = (ConstraintLayout) view.findViewById(R.id.feedback_layout);
        this.f4657j = (ImageView) view.findViewById(R.id.img2);
        this.f4658k = (ImageView) view.findViewById(R.id.email_go_img);
        this.f4659l = (ConstraintLayout) view.findViewById(R.id.email_layout);
        this.f4660m = (TextView) view.findViewById(R.id.ua_tv);
        this.f4661n = (TextView) view.findViewById(R.id.ca_tv);
        this.f4662o = (TextView) view.findViewById(R.id.eu_tv);
        this.f4663p = (TextView) view.findViewById(R.id.au_tv);
        this.f4664q = (TextView) view.findViewById(R.id.jp_tv);
        this.f4665r = (ConstraintLayout) view.findViewById(R.id.email_content_layout);
        this.f4666s = (ImageView) view.findViewById(R.id.img3);
        this.f4667t = (ImageView) view.findViewById(R.id.phone_go_img);
        this.f4668u = (ConstraintLayout) view.findViewById(R.id.phone_layout);
        this.f4669v = (TextView) view.findViewById(R.id.phone_tv);
        this.f4670w = (ConstraintLayout) view.findViewById(R.id.phone_content_layout);
        this.A = view.findViewById(R.id.back_img);
        this.B = view.findViewById(R.id.email_layout);
        this.C = view.findViewById(R.id.ua_tv);
        this.D = view.findViewById(R.id.ca_tv);
        this.E = view.findViewById(R.id.eu_tv);
        this.F = view.findViewById(R.id.au_tv);
        this.G = view.findViewById(R.id.jp_tv);
        this.H = view.findViewById(R.id.phone_layout);
        this.I = view.findViewById(R.id.phone_tv);
        this.J = view.findViewById(R.id.online_layout);
        this.K = view.findViewById(R.id.feedback_layout);
        this.L = view.findViewById(R.id.replacement_layout);
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.za
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5401a.l0(view2);
            }
        });
        this.B.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.cb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5019a.p0(view2);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.db
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5034a.q0(view2);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.eb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5049a.r0(view2);
            }
        });
        this.E.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.fb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5065a.s0(view2);
            }
        });
        this.F.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.gb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5081a.t0(view2);
            }
        });
        this.G.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.hb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5097a.u0(view2);
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.va
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5340a.v0(view2);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.wa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5355a.w0(view2);
            }
        });
        this.J.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.xa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5370a.m0(view2);
            }
        });
        this.K.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ab
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4986a.n0(view2);
            }
        });
        this.L.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.bb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5002a.o0(view2);
            }
        });
    }

    private void k0() {
        this.f4673z = new MessageReceiver();
        IntentFilter intentFilter = new IntentFilter(getPackageName() + ".UnreadMessageCount");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.f4673z, intentFilter, 4);
        } else {
            registerReceiver(this.f4673z, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void w0(View view) {
        switch (view.getId()) {
            case R.id.au_tv /* 2131296387 */:
                z0(this.f4663p.getText().toString());
                break;
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.ca_tv /* 2131296428 */:
                z0(this.f4661n.getText().toString());
                break;
            case R.id.email_layout /* 2131296635 */:
                if (this.f4665r.getVisibility() != 0) {
                    this.f4658k.setImageResource(R$drawable.help5);
                    this.f4665r.setVisibility(0);
                } else {
                    this.f4665r.setVisibility(8);
                    this.f4658k.setImageResource(R$drawable.help6);
                }
                break;
            case R.id.eu_tv /* 2131296648 */:
                z0(this.f4662o.getText().toString());
                break;
            case R.id.feedback_layout /* 2131296657 */:
                startActivity(new Intent(this, (Class<?>) ReportActivity.class));
                break;
            case R.id.jp_tv /* 2131296924 */:
                z0(this.f4664q.getText().toString());
                break;
            case R.id.online_layout /* 2131297249 */:
                RequestListActivity.builder().show(this, new e7.a[0]);
                break;
            case R.id.phone_layout /* 2131297284 */:
                if (this.f4670w.getVisibility() != 0) {
                    this.f4667t.setImageResource(R$drawable.help5);
                    this.f4670w.setVisibility(0);
                } else {
                    this.f4670w.setVisibility(8);
                    this.f4667t.setImageResource(R$drawable.help6);
                }
                break;
            case R.id.phone_tv /* 2131297285 */:
                if (t4.v.a(this, this.f4672y)) {
                    y0();
                }
                break;
            case R.id.replacement_layout /* 2131297367 */:
                startActivity(new Intent(this, (Class<?>) ReplacementActivity.class));
                break;
            case R.id.ua_tv /* 2131297789 */:
                z0(this.f4660m.getText().toString());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(int i7) {
        if (i7 <= 0) {
            this.f4652e.setText(String.valueOf(i7));
            this.f4652e.setVisibility(8);
            return;
        }
        int i8 = Integer.parseInt(this.f4652e.getText().toString());
        if (i8 != i7) {
            Vibrator vibrator = (Vibrator) getSystemService("vibrator");
            this.f4652e.setVisibility(0);
            this.f4652e.setText(String.valueOf(i7));
            if (i7 > i8) {
                RingtoneManager.getRingtone(getApplicationContext(), RingtoneManager.getDefaultUri(2)).play();
                if (vibrator == null || !vibrator.hasVibrator()) {
                    return;
                }
                vibrator.vibrate(new long[]{10, 60}, -1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0() {
        Intent intent = new Intent("android.intent.action.CALL");
        intent.setData(Uri.parse("tel:" + ((Object) this.f4669v.getText())));
        startActivity(intent);
    }

    private void z0(String str) {
        Uri.parse(str);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(MailTo.MAILTO_SCHEME));
        intent.putExtra("android.intent.extra.SUBJECT", "");
        intent.putExtra("android.intent.extra.TEXT", "");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        startActivity(Intent.createChooser(intent, "Choose an Email Client"));
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_support);
        j0(getWindow().getDecorView());
        int intExtra = getIntent().getIntExtra("messageCount", 0);
        if (intExtra > 0) {
            this.f4652e.setText(String.valueOf(intExtra));
            this.f4652e.setVisibility(0);
        } else {
            this.f4652e.setVisibility(8);
        }
        k0();
        String strQ = SettingHelper.O(this).Q();
        if (strQ.equals(Locale.ENGLISH.getLanguage())) {
            this.f4660m.setVisibility(0);
            this.f4663p.setVisibility(0);
            this.f4661n.setVisibility(0);
        } else if (strQ.equals(Locale.JAPANESE.getLanguage())) {
            this.f4664q.setVisibility(0);
        } else if (strQ.equals(Locale.GERMAN.getLanguage())) {
            this.f4662o.setVisibility(0);
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f4673z);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
        if (i7 == 1) {
            for (int i8 = 0; i8 < strArr.length; i8++) {
                String str = strArr[i8];
                if (iArr[i8] != 0) {
                    requestPermissions(new String[]{str}, 1);
                } else if (!t4.v.c(this, strArr) && !this.f4671x.hasMessages(4)) {
                    this.f4671x.sendEmptyMessage(4);
                }
            }
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
