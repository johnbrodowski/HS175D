package com.hy.syma.activity;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.SettingHelper;
import d4.b1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import zendesk.core.AnonymousIdentity;
import zendesk.core.Identity;
import zendesk.core.Zendesk;
import zendesk.support.CreateRequest;
import zendesk.support.ProviderStore;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.Support;
import zendesk.support.UploadResponse;

/* JADX INFO: loaded from: classes.dex */
public class ReportActivity extends BaseActivity {
    Uri C;
    File D;
    String E;
    com.hy.syma.helper.i G;
    SettingHelper H;
    d4.b1 I;
    private View L;
    private View M;
    private View N;
    private View O;
    private View P;
    private View Q;
    private View R;
    private View S;
    private View T;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressBar f4278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar f4279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ProgressBar f4280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ProgressBar f4281e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f4283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f4284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConstraintLayout f4285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private EditText f4286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CardView f4287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private EditText f4288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CardView f4289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private EditText f4290n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f4291o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CardView f4292p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f4293q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f4294r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f4295s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f4296t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CardView f4297u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f4298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CardView f4299w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f4300x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f4301y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Button f4302z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4277a = "ReportActivity";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4282f = true;
    SpannableString A = null;
    List B = new ArrayList();
    List F = new ArrayList();
    Handler J = new c();
    private String[] K = {"android.permission.CAMERA"};

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.hy.syma.activity.ReportActivity$a$a, reason: collision with other inner class name */
        class C0036a implements b1.b {
            C0036a() {
            }

            @Override // d4.b1.b
            public void a(d4.b1 b1Var) {
                WebView webView = (WebView) b1Var.b(R.id.web_view);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.setWebViewClient(new WebViewClient());
                webView.loadUrl("https://www.holystone.com/en/supports/PrivacyPolicy.html");
            }
        }

        class b implements b1.a {
            b() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 != R.id.submit_tv) {
                    return;
                }
                com.hy.syma.helper.i iVar = ReportActivity.this.G;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d4.b1.e(ReportActivity.this, R.layout.dialog_check_scorll_port, new int[]{R.id.submit_tv}).f(new b()).g(new C0036a()).i();
        }
    }

    class b implements b1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4306a;

        b(int i7) {
            this.f4306a = i7;
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            ReportActivity.this.z0();
            switch (i7) {
                case R.id.select1 /* 2131297514 */:
                    ReportActivity.this.l0(this.f4306a);
                    break;
                case R.id.select2 /* 2131297515 */:
                    ReportActivity.this.m0();
                    break;
                case R.id.select3 /* 2131297516 */:
                    ReportActivity.this.k0();
                    break;
            }
            com.hy.syma.helper.i iVar = ReportActivity.this.G;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 4) {
                return;
            }
            ReportActivity.this.y0();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t4.f f4309a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ File f4311a;

            a(File file) {
                this.f4311a = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                ReportActivity.this.C0(this.f4311a, "text/plain", 3);
            }
        }

        d(t4.f fVar) {
            this.f4309a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File(this.f4309a.l().concat(ReportActivity.this.D.getName()));
            Log.i("ReportActivity", "onActivityResult: " + ReportActivity.this.D + " " + ReportActivity.this.D.length() + " " + file + " " + file.length() + " " + t4.i.b(ReportActivity.this.D.getAbsolutePath(), file.getAbsolutePath()));
            ReportActivity.this.runOnUiThread(new a(file));
        }
    }

    class e extends d5.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f4314b;

        e(int i7, File file) {
            this.f4313a = i7;
            this.f4314b = file;
        }

        @Override // d5.f
        public void onError(d5.a aVar) {
            Log.i("ReportActivity", "onActivityResult errorResponse :" + aVar.f() + " " + aVar.e());
            ReportActivity.this.D0(this.f4313a, false);
            if (this.f4313a == 3) {
                this.f4314b.deleteOnExit();
            }
        }

        @Override // d5.f
        public void onSuccess(UploadResponse uploadResponse) {
            ReportActivity.this.D0(this.f4313a, true);
            Log.i("ReportActivity", "uploadResponse " + uploadResponse.getToken());
            ReportActivity.this.F.add(uploadResponse.getToken());
            if (this.f4313a == 3) {
                this.f4314b.deleteOnExit();
            }
        }
    }

    class g extends d5.f {
        g() {
        }

        @Override // d5.f
        public void onError(d5.a aVar) {
            t4.d0.e(ReportActivity.this, R.string.fail_to_upload);
            d4.b1 b1Var = ReportActivity.this.I;
            if (b1Var != null) {
                b1Var.dismiss();
                ReportActivity.this.I = null;
            }
        }

        @Override // d5.f
        public void onSuccess(Request request) {
            Log.i("Support", " request.getId: " + request.getId() + " " + request.getType() + " " + request.getCreatedAt() + " " + request.getUpdatedAt() + " " + request.getCommentCount() + " " + request.getPublicUpdatedAt());
            ReportActivity.this.H.R1(request);
            t4.d0.e(ReportActivity.this, R.string.success_to_upload);
            d4.b1 b1Var = ReportActivity.this.I;
            if (b1Var != null) {
                b1Var.dismiss();
                ReportActivity.this.I = null;
            }
            ReportActivity.this.startActivity(new Intent(ReportActivity.this, (Class<?>) ReportSuccessActivity.class));
            ReportActivity.this.finish();
        }
    }

    class h extends ClickableSpan implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View.OnClickListener f4318a;

        public h(View.OnClickListener onClickListener) {
            this.f4318a = onClickListener;
        }

        @Override // android.text.style.ClickableSpan, android.view.View.OnClickListener
        public void onClick(View view) {
            this.f4318a.onClick(view);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(textPaint.linkColor);
            textPaint.setUnderlineText(false);
        }
    }

    private void A0(int i7) {
        d4.b1.e(this, R.layout.dialog_select, new int[]{R.id.select1, R.id.select2, R.id.select3, R.id.cancel_tv, R.id.constraint_layout}).f(new b(i7)).i();
    }

    private void B0() {
        d4.b1 b1VarF = d4.b1.e(this, R.layout.dialog_progress_delay, new int[]{R.id.constraint_layout}).f(new f());
        this.I = b1VarF;
        b1VarF.i();
        Identity identityBuild = new AnonymousIdentity.Builder().withNameIdentifier(this.f4286j.getText().toString()).withEmailIdentifier(this.f4286j.getText().toString()).build();
        Zendesk zendesk2 = Zendesk.INSTANCE;
        zendesk2.setIdentity(identityBuild);
        Support support = Support.INSTANCE;
        support.init(zendesk2);
        RequestProvider requestProvider = support.provider().requestProvider();
        CreateRequest createRequest = new CreateRequest();
        if (this.F.size() > 0) {
            createRequest.setAttachments(this.F);
        }
        PackageInfo packageInfoB = t4.a0.b(this);
        createRequest.setSubject("HS GPS V5 question");
        createRequest.setDescription(((((("Email:" + ((Object) this.f4286j.getText()) + "\n") + "Order number:" + ((Object) this.f4288l.getText()) + "\n") + "Describe your question:" + ((Object) this.f4290n.getText()) + "\n") + "AppVersion:" + packageInfoB.versionName + "\n") + "DroneType:" + ((Object) getPackageManager().getApplicationLabel(packageInfoB.applicationInfo)) + "\n") + "AppName:" + getString(packageInfoB.applicationInfo.labelRes) + "\n");
        requestProvider.createRequest(createRequest, new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(File file, String str, int i7) {
        ProviderStore providerStoreProvider = Support.INSTANCE.provider();
        if (providerStoreProvider == null) {
            t4.d0.e(this, R.string.network_error);
            return;
        }
        if (i7 == 0) {
            this.f4278b.setVisibility(0);
        } else if (i7 == 1) {
            this.f4279c.setVisibility(0);
        } else if (i7 == 2) {
            this.f4280d.setVisibility(0);
        } else if (i7 == 3) {
            this.f4281e.setVisibility(0);
        }
        this.f4302z.setEnabled(false);
        providerStoreProvider.uploadProvider().uploadAttachment(file.getName(), file, str, new e(i7, file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(int i7, boolean z7) {
        ImageView imageView;
        TextView textView;
        ProgressBar progressBar = null;
        if (i7 == 0) {
            progressBar = this.f4278b;
            imageView = this.f4295s;
            textView = null;
        } else if (i7 != 3) {
            imageView = null;
            textView = null;
        } else {
            progressBar = this.f4281e;
            imageView = this.f4296t;
            textView = this.f4298v;
        }
        progressBar.setVisibility(8);
        if (z7) {
            imageView.setVisibility(0);
            t4.d0.e(this, R.string.success_to_upload);
        } else {
            t4.d0.e(this, R.string.fail_to_upload);
            if (textView != null) {
                textView.setText(R.string.support_8);
            }
            imageView.setVisibility(8);
        }
        if (o0()) {
            this.f4302z.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(int i7) {
        if (t4.v.a(this, this.K)) {
            y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI), 2);
    }

    private void n0(View view) {
        this.f4278b = (ProgressBar) view.findViewById(R.id.progressBar1);
        this.f4279c = (ProgressBar) view.findViewById(R.id.progressBar2);
        this.f4280d = (ProgressBar) view.findViewById(R.id.progressBar3);
        this.f4281e = (ProgressBar) view.findViewById(R.id.progressBar4);
        this.f4283g = (ImageView) view.findViewById(R.id.back_img);
        this.f4284h = (TextView) view.findViewById(R.id.title);
        this.f4285i = (ConstraintLayout) view.findViewById(R.id.top_layout);
        this.f4286j = (EditText) view.findViewById(R.id.email_et);
        this.f4287k = (CardView) view.findViewById(R.id.email_card);
        this.f4288l = (EditText) view.findViewById(R.id.order_number_et);
        this.f4289m = (CardView) view.findViewById(R.id.order_number_card);
        this.f4290n = (EditText) view.findViewById(R.id.describe_et);
        this.f4291o = (TextView) view.findViewById(R.id.max_tv);
        this.f4292p = (CardView) view.findViewById(R.id.describe_card);
        this.f4293q = (TextView) view.findViewById(R.id.photo_tv);
        this.f4294r = (ImageView) view.findViewById(R.id.img1);
        this.f4295s = (ImageView) view.findViewById(R.id.delete_img1);
        this.f4296t = (ImageView) view.findViewById(R.id.delete_img4);
        this.f4297u = (CardView) view.findViewById(R.id.photo_card);
        this.f4298v = (TextView) view.findViewById(R.id.log_select_tv);
        this.f4299w = (CardView) view.findViewById(R.id.log_select_card);
        this.f4300x = (ImageView) view.findViewById(R.id.check_privacy_select);
        this.f4301y = (TextView) view.findViewById(R.id.privacy_tip1);
        this.f4302z = (Button) view.findViewById(R.id.send);
        this.L = view.findViewById(R.id.back_img);
        this.M = view.findViewById(R.id.img1);
        this.N = view.findViewById(R.id.delete_img1);
        this.O = view.findViewById(R.id.img2);
        this.P = view.findViewById(R.id.log_select_card);
        this.Q = view.findViewById(R.id.check_privacy_select);
        this.R = view.findViewById(R.id.send);
        this.S = view.findViewById(R.id.add_img);
        this.T = view.findViewById(R.id.photo_tv);
        this.L.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5153a.p0(view2);
            }
        });
        this.M.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5169a.q0(view2);
            }
        });
        this.N.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5185a.r0(view2);
            }
        });
        this.O.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5201a.s0(view2);
            }
        });
        this.P.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5217a.t0(view2);
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5232a.u0(view2);
            }
        });
        this.R.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5247a.v0(view2);
            }
        });
        this.S.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5292a.w0(view2);
            }
        });
        this.T.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5307a.x0(view2);
            }
        });
    }

    private boolean o0() {
        return (this.f4278b.getVisibility() == 0 || this.f4281e.getVisibility() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void x0(View view) {
        switch (view.getId()) {
            case R.id.add_img /* 2131296345 */:
            case R.id.photo_tv /* 2131297288 */:
                A0(0);
                break;
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.check_privacy_select /* 2131296478 */:
                if (!this.f4300x.isSelected()) {
                    this.f4300x.setSelected(true);
                } else {
                    this.f4300x.setSelected(false);
                }
                break;
            case R.id.delete_img1 /* 2131296567 */:
                z0();
                break;
            case R.id.img1 /* 2131296850 */:
                if (this.B.size() == 0) {
                    A0(0);
                }
                break;
            case R.id.img2 /* 2131296851 */:
                if (this.B.size() == 1) {
                    A0(1);
                }
                break;
            case R.id.log_select_card /* 2131297026 */:
                Intent intent = new Intent(this, (Class<?>) SystemLogActivity.class);
                intent.putExtra("isSelectFile", true);
                startActivityForResult(intent, 3);
                break;
            case R.id.send /* 2131297528 */:
                if (!this.f4300x.isSelected()) {
                    t4.d0.e(this, R.string.please_click_to_agree);
                } else {
                    String string = this.f4286j.getText().toString();
                    if (string.length() == 0) {
                        t4.d0.e(this, R.string.please_enter_email);
                    } else if (!t4.j.a(string)) {
                        t4.d0.e(this, R.string.input_email_bad_format);
                    } else if (this.f4288l.getText().length() <= 0) {
                        t4.d0.e(this, R.string.input_order_number_bad_format);
                    } else if (this.f4290n.getText().length() > 0) {
                        this.H.f1(this.f4286j.getText().toString());
                        B0();
                    } else {
                        t4.d0.e(this, R.string.please_enter_the_description);
                    }
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0() {
        Log.e("ReportActivity", "onPermissionSucceed 1: " + t4.f.p(this).x());
        this.E = t4.f.p(this).x() + System.currentTimeMillis() + ".png";
        StringBuilder sb = new StringBuilder();
        sb.append("onPermissionSucceed 2: ");
        sb.append(this.E);
        Log.e("ReportActivity", sb.toString());
        File file = new File(this.E);
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            this.C = FileProvider.getUriForFile(this, "com.hy.hs_fly2.provider", file);
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", this.C);
            startActivityForResult(intent, 1);
        } catch (IOException e8) {
            e8.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        this.f4294r.setImageResource(R$drawable.question2);
        this.f4295s.setVisibility(8);
        this.f4293q.setText(R.string.support_7);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        File fileD;
        String name;
        super.onActivityResult(i7, i8, intent);
        if (this.f4282f) {
            Log.i("ReportActivity", "The selected :" + i8 + "; " + i7);
        }
        if (i8 == -1) {
            if (i7 == 1) {
                File file = new File(this.E);
                name = file.getName();
                if (name.length() > 30) {
                    name = name.substring(0, 27).concat("...");
                }
                this.f4293q.setText(name);
                C0(file, "image/png", this.B.size());
            } else if (i7 == 3) {
                File file2 = new File(intent.getStringExtra("path"));
                this.D = file2;
                if (file2.exists() && this.D.length() > 20971520) {
                    t4.d0.g(this, getString(R.string.video_should_not));
                    return;
                }
                String name2 = this.D.getName();
                if (name2.length() > 30) {
                    name2 = name2.substring(0, 27).concat("...");
                }
                name = name2;
                this.f4298v.setText(name);
                new Thread(new d(t4.f.p(this))).start();
            } else if (i7 == 4) {
                File file3 = new File(this.E);
                if (this.f4282f) {
                    Log.i("ReportActivity", "The selected file is:" + file3.getAbsolutePath());
                }
                if (file3.exists() && file3.length() > 20971520) {
                    t4.d0.g(this, getString(R.string.video_should_not));
                    return;
                }
                name = file3.getName();
                if (name.length() > 30) {
                    name = name.substring(0, 27).concat("...");
                }
                this.f4293q.setText(name);
                C0(file3, "video/mp4", this.B.size());
            } else {
                Uri data = intent.getData();
                if (this.f4282f) {
                    Log.i("ReportActivity", "The selected uri is:" + data);
                }
                if (data.toString().contains("video")) {
                    fileD = t4.i.d(this, data);
                    if (fileD.exists() && fileD.length() > 20971520) {
                        t4.d0.g(this, getString(R.string.video_should_not));
                        return;
                    }
                    C0(fileD, "video/mp4", this.B.size());
                } else {
                    fileD = t4.i.d(this, data);
                    C0(fileD, "image/png", this.B.size());
                }
                String name3 = fileD.getName();
                if (name3.length() > 30) {
                    name3 = name3.substring(0, 27).concat("...");
                }
                name = name3;
                this.f4293q.setText(name);
            }
            if (this.f4282f) {
                Log.i("ReportActivity", "The selected name is:" + name);
            }
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        int i7;
        int i8;
        super.onCreate(bundle);
        setContentView(R.layout.activity_report);
        n0(getWindow().getDecorView());
        SettingHelper settingHelperO = SettingHelper.O(this);
        this.H = settingHelperO;
        String strQ = settingHelperO.Q();
        a aVar = new a();
        this.A = new SpannableString(getString(R.string.support_9));
        Log.e("ReportActivity", "language onCreate: " + strQ);
        if (strQ.equals("de")) {
            i7 = 54;
            i8 = 74;
        } else if (strQ.equals("zh")) {
            i7 = 12;
            i8 = 18;
        } else if (strQ.equals("ja")) {
            i7 = 15;
            i8 = 25;
        } else {
            i7 = 46;
            i8 = 60;
        }
        this.A.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.blue_text_pre)), i7, i8, 33);
        this.A.setSpan(new h(aVar), i7, i8, 33);
        this.f4286j.setText(this.H.A());
        this.f4301y.setText(this.A);
        this.f4301y.setMovementMethod(LinkMovementMethod.getInstance());
        this.G = com.hy.syma.helper.i.e(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
        Log.e("ReportActivity", "onRequestPermissionsResult: " + i7 + " " + strArr + " " + iArr);
        if (i7 == 1) {
            for (int i8 = 0; i8 < strArr.length; i8++) {
                String str = strArr[i8];
                if (iArr[i8] != 0) {
                    requestPermissions(new String[]{str}, 1);
                } else if (!t4.v.c(this, strArr) && !this.J.hasMessages(4)) {
                    this.J.sendEmptyMessage(4);
                }
            }
        }
    }

    class f implements b1.a {
        f() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
        }
    }
}
