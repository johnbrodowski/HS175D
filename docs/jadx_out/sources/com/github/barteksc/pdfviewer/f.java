package com.github.barteksc.pdfviewer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.shockwave.pdfium.PdfiumCore;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PdfiumCore f816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.shockwave.pdfium.a f817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PDFView f818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Matrix f821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f822g;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m1.a f823a;

        a(m1.a aVar) {
            this.f823a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f818c.H(this.f823a);
        }
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RectF f827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f830f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f832h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f833i;

        b(float f7, float f8, RectF rectF, int i7, int i8, boolean z7, int i9, boolean z8, boolean z9) {
            this.f828d = i8;
            this.f825a = f7;
            this.f826b = f8;
            this.f827c = rectF;
            this.f829e = i7;
            this.f830f = z7;
            this.f831g = i9;
            this.f832h = z8;
            this.f833i = z9;
        }
    }

    f(Looper looper, PDFView pDFView, PdfiumCore pdfiumCore, com.shockwave.pdfium.a aVar) {
        super(looper);
        this.f819d = new RectF();
        this.f820e = new Rect();
        this.f821f = new Matrix();
        this.f822g = new HashSet();
        this.f818c = pDFView;
        this.f816a = pdfiumCore;
        this.f817b = aVar;
    }

    private void c(int i7, int i8, RectF rectF) {
        this.f821f.reset();
        float f7 = i7;
        float f8 = i8;
        this.f821f.postTranslate((-rectF.left) * f7, (-rectF.top) * f8);
        this.f821f.postScale(1.0f / rectF.width(), 1.0f / rectF.height());
        this.f819d.set(0.0f, 0.0f, f7, f8);
        this.f821f.mapRect(this.f819d);
        this.f819d.round(this.f820e);
    }

    private m1.a d(b bVar) throws Throwable {
        Bitmap bitmap;
        if (!this.f822g.contains(Integer.valueOf(bVar.f828d))) {
            this.f822g.add(Integer.valueOf(bVar.f828d));
            this.f816a.i(this.f817b, bVar.f828d);
        }
        int iRound = Math.round(bVar.f825a);
        int iRound2 = Math.round(bVar.f826b);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        c(iRound, iRound2, bVar.f827c);
        PdfiumCore pdfiumCore = this.f816a;
        com.shockwave.pdfium.a aVar = this.f817b;
        int i7 = bVar.f828d;
        Rect rect = this.f820e;
        pdfiumCore.k(aVar, bitmapCreateBitmap, i7, rect.left, rect.top, rect.width(), this.f820e.height(), bVar.f833i);
        if (bVar.f832h) {
            bitmap = bitmapCreateBitmap;
        } else {
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.RGB_565, false);
            bitmapCreateBitmap.recycle();
            bitmap = bitmapCopy;
        }
        return new m1.a(bVar.f829e, bVar.f828d, bitmap, bVar.f825a, bVar.f826b, bVar.f827c, bVar.f830f, bVar.f831g);
    }

    void b(int i7, int i8, float f7, float f8, RectF rectF, boolean z7, int i9, boolean z8, boolean z9) {
        sendMessage(obtainMessage(1, new b(f7, f8, rectF, i7, i8, z7, i9, z8, z9)));
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        m1.a aVarD = d((b) message.obj);
        if (aVarD != null) {
            this.f818c.post(new a(aVarD));
        }
    }
}
