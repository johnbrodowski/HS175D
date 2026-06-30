package com.hy.syma.activity;

import android.app.Activity;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.barteksc.pdfviewer.PDFView;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;

/* JADX INFO: loaded from: classes.dex */
public class ShowPDFActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PDFView f4455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f4456b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f4459e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4457c = "ShowPDFActivity";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    l1.a f4460f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    l1.c f4461g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    l1.d f4462h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    l1.e f4463i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    l1.b f4464j = new e();

    class a implements l1.a {
        a() {
        }

        @Override // l1.a
        public void a(Canvas canvas, float f7, float f8, int i7) {
            Log.d("ShowPDFActivity", "onLayerDrawn canvas:" + canvas + " pageWidth:" + f7 + " pageHeight:" + f8 + " displayedPage:" + i7);
        }
    }

    class b implements l1.c {
        b() {
        }

        @Override // l1.c
        public void a(int i7) {
            Log.d("ShowPDFActivity", "loadComplete nbPages:" + i7);
        }
    }

    class c implements l1.d {
        c() {
        }

        @Override // l1.d
        public void a(int i7, int i8) {
            Log.d("ShowPDFActivity", "onPageChanged page:" + i7 + " pageCount:" + i8);
        }
    }

    class d implements l1.e {
        d() {
        }

        @Override // l1.e
        public void a(int i7, float f7) {
            Log.d("ShowPDFActivity", "onPageScrolled page:" + i7 + " positionOffset:" + f7);
        }
    }

    class e implements l1.b {
        e() {
        }

        @Override // l1.b
        public void onError(Throwable th) {
            th.printStackTrace();
        }
    }

    private void a() {
        this.f4455a.s(this.f4458d).d(true).m(false).c(true).a(0).f(this.f4460f).h(this.f4461g).i(this.f4462h).j(this.f4463i).g(this.f4464j).b(false).k(null).l(null).e();
    }

    private void b() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.back_layout);
        this.f4456b = linearLayout;
        linearLayout.setOnClickListener(this);
        this.f4459e = (TextView) findViewById(R.id.pdf_title);
        this.f4455a = (PDFView) findViewById(R.id.pdfView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f4456b) {
            onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_showpdf);
        b();
        if (SettingHelper.O(this).y().equals("HS790")) {
            this.f4458d = "790APP指引.pdf";
        } else if (SettingHelper.t()) {
            this.f4458d = "operation.pdf";
        } else {
            this.f4458d = "operation_en.pdf";
        }
        this.f4459e.setText(getResources().getString(R.string.operating_instruction));
        a();
        this.f4455a.R(1.0f);
    }
}
