package com.github.barteksc.pdfviewer;

import android.content.Context;
import android.os.AsyncTask;
import com.shockwave.pdfium.PdfiumCore;

/* JADX INFO: loaded from: classes.dex */
class c extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f781a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PDFView f782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PdfiumCore f784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.shockwave.pdfium.a f785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o1.b f787g;

    public c(o1.b bVar, String str, PDFView pDFView, PdfiumCore pdfiumCore) {
        this.f787g = bVar;
        this.f782b = pDFView;
        this.f786f = str;
        this.f784d = pdfiumCore;
        this.f783c = pDFView.getContext();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        try {
            this.f785e = this.f787g.a(this.f783c, this.f784d, this.f786f);
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        if (th != null) {
            this.f782b.B(th);
        } else {
            if (this.f781a) {
                return;
            }
            this.f782b.A(this.f785e);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.f781a = true;
    }
}
