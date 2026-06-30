package com.github.barteksc.pdfviewer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PDFView extends RelativeLayout {
    private l1.c A;
    private l1.b B;
    private l1.d C;
    private l1.e D;
    private l1.a E;
    private Paint F;
    private Paint G;
    private int H;
    private boolean I;
    private PdfiumCore J;
    private com.shockwave.pdfium.a K;
    private n1.a L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.github.barteksc.pdfviewer.b f719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.github.barteksc.pdfviewer.a f720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.github.barteksc.pdfviewer.d f721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f728n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f731q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f732r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f733s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f734t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f735u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f736v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.github.barteksc.pdfviewer.c f737w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HandlerThread f738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    f f739y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f740z;

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o1.b f741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int[] f742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f744d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private l1.a f745e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private l1.c f746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private l1.b f747g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private l1.d f748h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private l1.e f749i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f750j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f751k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f752l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f753m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private n1.a f754n;

        public b a(int i7) {
            this.f750j = i7;
            return this;
        }

        public b b(boolean z7) {
            this.f752l = z7;
            return this;
        }

        public b c(boolean z7) {
            this.f744d = z7;
            return this;
        }

        public b d(boolean z7) {
            this.f743c = z7;
            return this;
        }

        public void e() {
            PDFView.this.I();
            PDFView.this.setOnDrawListener(this.f745e);
            PDFView.this.setOnPageChangeListener(this.f748h);
            PDFView.this.setOnPageScrollListener(this.f749i);
            PDFView.this.r(this.f743c);
            PDFView.this.q(this.f744d);
            PDFView.this.setDefaultPage(this.f750j);
            PDFView.this.setSwipeVertical(!this.f751k);
            PDFView.this.p(this.f752l);
            PDFView.this.setScrollHandle(this.f754n);
            PDFView.this.f721g.f(PDFView.this.I);
            int[] iArr = this.f742b;
            if (iArr != null) {
                PDFView.this.z(this.f741a, this.f753m, this.f746f, this.f747g, iArr);
            } else {
                PDFView.this.y(this.f741a, this.f753m, this.f746f, this.f747g);
            }
        }

        public b f(l1.a aVar) {
            this.f745e = aVar;
            return this;
        }

        public b g(l1.b bVar) {
            this.f747g = bVar;
            return this;
        }

        public b h(l1.c cVar) {
            this.f746f = cVar;
            return this;
        }

        public b i(l1.d dVar) {
            this.f748h = dVar;
            return this;
        }

        public b j(l1.e eVar) {
            this.f749i = eVar;
            return this;
        }

        public b k(String str) {
            this.f753m = str;
            return this;
        }

        public b l(n1.a aVar) {
            this.f754n = aVar;
            return this;
        }

        public b m(boolean z7) {
            this.f751k = z7;
            return this;
        }

        private b(o1.b bVar) {
            this.f742b = null;
            this.f743c = true;
            this.f744d = true;
            this.f750j = 0;
            this.f751k = false;
            this.f752l = false;
            this.f753m = null;
            this.f754n = null;
            this.f741a = bVar;
        }
    }

    enum c {
        NONE,
        START,
        END
    }

    private enum d {
        DEFAULT,
        LOADED,
        SHOWN,
        ERROR
    }

    public PDFView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f715a = 1.0f;
        this.f716b = 1.75f;
        this.f717c = 3.0f;
        this.f718d = c.NONE;
        this.f732r = 0.0f;
        this.f733s = 0.0f;
        this.f734t = 1.0f;
        this.f735u = true;
        this.f736v = d.DEFAULT;
        this.H = 0;
        this.I = true;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.f738x = new HandlerThread("PDF renderer");
        if (isInEditMode()) {
            return;
        }
        this.f719e = new com.github.barteksc.pdfviewer.b();
        com.github.barteksc.pdfviewer.a aVar = new com.github.barteksc.pdfviewer.a(this);
        this.f720f = aVar;
        this.f721g = new com.github.barteksc.pdfviewer.d(this, aVar);
        this.F = new Paint();
        Paint paint = new Paint();
        this.G = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.J = new PdfiumCore(context);
        setWillNotDraw(false);
    }

    private float j(int i7) {
        float f7;
        float width;
        float f8;
        if (this.I) {
            f7 = -(i7 * this.f731q);
            width = getHeight() / 2;
            f8 = this.f731q;
        } else {
            f7 = -(i7 * this.f730p);
            width = getWidth() / 2;
            f8 = this.f730p;
        }
        return f7 + (width - (f8 / 2.0f));
    }

    private void k() {
        if (this.f736v == d.DEFAULT || getWidth() == 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f7 = this.f728n / this.f729o;
        float fFloor = (float) Math.floor(width / f7);
        if (fFloor > height) {
            width = (float) Math.floor(f7 * height);
        } else {
            height = fFloor;
        }
        this.f730p = width;
        this.f731q = height;
    }

    private int l(int i7) {
        if (i7 <= 0) {
            return 0;
        }
        int[] iArr = this.f722h;
        if (iArr == null) {
            int i8 = this.f725k;
            if (i7 >= i8) {
                return i8 - 1;
            }
        } else if (i7 >= iArr.length) {
            return iArr.length - 1;
        }
        return i7;
    }

    private void o(Canvas canvas, m1.a aVar) {
        float fO;
        float fO2;
        RectF rectFD = aVar.d();
        Bitmap bitmapE = aVar.e();
        if (bitmapE.isRecycled()) {
            return;
        }
        if (this.I) {
            fO2 = O(aVar.f() * this.f731q);
            fO = 0.0f;
        } else {
            fO = O(aVar.f() * this.f730p);
            fO2 = 0.0f;
        }
        canvas.translate(fO, fO2);
        Rect rect = new Rect(0, 0, bitmapE.getWidth(), bitmapE.getHeight());
        float fO3 = O(rectFD.left * this.f730p);
        float fO4 = O(rectFD.top * this.f731q);
        RectF rectF = new RectF((int) fO3, (int) fO4, (int) (fO3 + O(rectFD.width() * this.f730p)), (int) (fO4 + O(rectFD.height() * this.f731q)));
        float f7 = this.f732r + fO;
        float f8 = this.f733s + fO2;
        if (rectF.left + f7 >= getWidth() || f7 + rectF.right <= 0.0f || rectF.top + f8 >= getHeight() || f8 + rectF.bottom <= 0.0f) {
            canvas.translate(-fO, -fO2);
        } else {
            canvas.drawBitmap(bitmapE, rect, rectF, this.F);
            canvas.translate(-fO, -fO2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPage(int i7) {
        this.H = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnDrawListener(l1.a aVar) {
        this.E = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPageChangeListener(l1.d dVar) {
        this.C = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPageScrollListener(l1.e eVar) {
        this.D = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollHandle(n1.a aVar) {
        this.L = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(o1.b bVar, String str, l1.c cVar, l1.b bVar2) {
        z(bVar, str, cVar, bVar2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(o1.b bVar, String str, l1.c cVar, l1.b bVar2, int[] iArr) {
        if (!this.f735u) {
            throw new IllegalStateException("Don't call load on a PDF View without recycling it first.");
        }
        if (iArr != null) {
            this.f722h = iArr;
            this.f723i = p1.a.b(iArr);
            this.f724j = p1.a.a(this.f722h);
        }
        this.A = cVar;
        this.B = bVar2;
        this.f735u = false;
        com.github.barteksc.pdfviewer.c cVar2 = new com.github.barteksc.pdfviewer.c(bVar, str, this, this.J);
        this.f737w = cVar2;
        cVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void A(com.shockwave.pdfium.a aVar) {
        this.f736v = d.LOADED;
        this.f725k = this.J.d(aVar);
        int[] iArr = this.f722h;
        int i7 = iArr != null ? iArr[0] : 0;
        this.K = aVar;
        this.J.i(aVar, i7);
        this.f728n = this.J.f(aVar, i7);
        this.f729o = this.J.e(aVar, i7);
        k();
        this.f740z = new e(this);
        if (!this.f738x.isAlive()) {
            this.f738x.start();
        }
        this.f739y = new f(this.f738x.getLooper(), this, this.J, aVar);
        n1.a aVar2 = this.L;
        if (aVar2 != null) {
            aVar2.setupLayout(this);
            this.M = true;
        }
        x(this.H, false);
        l1.c cVar = this.A;
        if (cVar != null) {
            cVar.a(this.f725k);
        }
    }

    public void B(Throwable th) {
        this.f736v = d.ERROR;
        I();
        invalidate();
        l1.b bVar = this.B;
        if (bVar != null) {
            bVar.onError(th);
        } else {
            Log.e("PDFView", "load pdf error", th);
        }
    }

    void C() {
        float f7;
        float f8;
        if (this.I) {
            f7 = this.f733s;
            f8 = this.f731q;
        } else {
            f7 = this.f732r;
            f8 = this.f730p;
        }
        int iFloor = (int) Math.floor((Math.abs(f7) + (getHeight() / 5)) / O(f8));
        if (iFloor < 0 || iFloor > getPageCount() - 1 || iFloor == getCurrentPage()) {
            D();
        } else {
            M(iFloor);
        }
    }

    public void D() {
        if (this.f730p == 0.0f || this.f731q == 0.0f) {
            return;
        }
        this.f739y.removeMessages(1);
        this.f719e.h();
        this.f740z.e();
        J();
    }

    public void E(float f7, float f8) {
        F(this.f732r + f7, this.f733s + f8);
    }

    public void F(float f7, float f8) {
        G(f7, f8, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void G(float r5, float r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.PDFView.G(float, float, boolean):void");
    }

    public void H(m1.a aVar) {
        if (aVar.h()) {
            this.f719e.b(aVar);
        } else {
            this.f719e.a(aVar);
        }
        J();
    }

    public void I() {
        com.shockwave.pdfium.a aVar;
        this.f720f.i();
        f fVar = this.f739y;
        if (fVar != null) {
            fVar.removeMessages(1);
        }
        com.github.barteksc.pdfviewer.c cVar = this.f737w;
        if (cVar != null) {
            cVar.cancel(true);
        }
        this.f719e.i();
        n1.a aVar2 = this.L;
        if (aVar2 != null && this.M) {
            aVar2.b();
        }
        PdfiumCore pdfiumCore = this.J;
        if (pdfiumCore != null && (aVar = this.K) != null) {
            pdfiumCore.a(aVar);
        }
        this.f722h = null;
        this.f723i = null;
        this.f724j = null;
        this.K = null;
        this.L = null;
        this.M = false;
        this.f733s = 0.0f;
        this.f732r = 0.0f;
        this.f734t = 1.0f;
        this.f735u = true;
        this.f736v = d.DEFAULT;
    }

    void J() {
        invalidate();
    }

    public void K() {
        S(this.f715a);
    }

    public void L(float f7, boolean z7) {
        if (this.I) {
            G(this.f732r, (((-getPageCount()) * O(this.f731q)) + getHeight()) * f7, z7);
        } else {
            G((((-getPageCount()) * O(this.f730p)) + getWidth()) * f7, this.f733s, z7);
        }
        C();
    }

    void M(int i7) {
        if (this.f735u) {
            return;
        }
        this.f736v = d.SHOWN;
        int iL = l(i7);
        this.f726l = iL;
        this.f727m = iL;
        int[] iArr = this.f724j;
        if (iArr != null && iL >= 0 && iL < iArr.length) {
            this.f727m = iArr[iL];
        }
        D();
        if (this.L != null && !n()) {
            this.L.setPageNum(this.f726l + 1);
        }
        l1.d dVar = this.C;
        if (dVar != null) {
            dVar.a(this.f726l, getPageCount());
        }
    }

    public void N() {
        this.f720f.j();
    }

    public float O(float f7) {
        return f7 * this.f734t;
    }

    public void P(float f7, PointF pointF) {
        Q(this.f734t * f7, pointF);
    }

    public void Q(float f7, PointF pointF) {
        float f8 = f7 / this.f734t;
        R(f7);
        float f9 = this.f732r * f8;
        float f10 = this.f733s * f8;
        float f11 = pointF.x;
        float f12 = pointF.y;
        F(f9 + (f11 - (f11 * f8)), f10 + (f12 - (f8 * f12)));
    }

    public void R(float f7) {
        this.f734t = f7;
    }

    public void S(float f7) {
        this.f720f.h(getWidth() / 2, getHeight() / 2, this.f734t, f7);
    }

    public void T(float f7, float f8, float f9) {
        this.f720f.h(f7, f8, this.f734t, f9);
    }

    public int getCurrentPage() {
        return this.f726l;
    }

    public float getCurrentXOffset() {
        return this.f732r;
    }

    public float getCurrentYOffset() {
        return this.f733s;
    }

    public a.b getDocumentMeta() {
        com.shockwave.pdfium.a aVar = this.K;
        if (aVar == null) {
            return null;
        }
        return this.J.b(aVar);
    }

    int getDocumentPageCount() {
        return this.f725k;
    }

    int[] getFilteredUserPages() {
        return this.f723i;
    }

    public float getMaxZoom() {
        return this.f717c;
    }

    public float getMidZoom() {
        return this.f716b;
    }

    public float getMinZoom() {
        return this.f715a;
    }

    l1.d getOnPageChangeListener() {
        return this.C;
    }

    l1.e getOnPageScrollListener() {
        return this.D;
    }

    public float getOptimalPageHeight() {
        return this.f731q;
    }

    public float getOptimalPageWidth() {
        return this.f730p;
    }

    public int getPageCount() {
        int[] iArr = this.f722h;
        return iArr != null ? iArr.length : this.f725k;
    }

    public float getPositionOffset() {
        float f7;
        float pageCount;
        int width;
        if (this.I) {
            f7 = -this.f733s;
            pageCount = getPageCount() * O(this.f731q);
            width = getHeight();
        } else {
            f7 = -this.f732r;
            pageCount = getPageCount() * O(this.f730p);
            width = getWidth();
        }
        return p1.d.c(f7 / (pageCount - width), 0.0f, 1.0f);
    }

    c getScrollDir() {
        return this.f718d;
    }

    n1.a getScrollHandle() {
        return this.L;
    }

    public List<a.C0050a> getTableOfContents() {
        com.shockwave.pdfium.a aVar = this.K;
        return aVar == null ? new ArrayList() : this.J.g(aVar);
    }

    public float getZoom() {
        return this.f734t;
    }

    public boolean m() {
        return this.P;
    }

    public boolean n() {
        return this.I ? ((float) getPageCount()) * this.f731q < ((float) getHeight()) : ((float) getPageCount()) * this.f730p < ((float) getWidth());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        I();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            return;
        }
        Drawable background = getBackground();
        if (background == null) {
            canvas.drawColor(-1);
        } else {
            background.draw(canvas);
        }
        if (!this.f735u && this.f736v == d.SHOWN) {
            float f7 = this.f732r;
            float f8 = this.f733s;
            canvas.translate(f7, f8);
            Iterator it = this.f719e.f().iterator();
            while (it.hasNext()) {
                o(canvas, (m1.a) it.next());
            }
            Iterator it2 = this.f719e.e().iterator();
            while (it2.hasNext()) {
                o(canvas, (m1.a) it2.next());
            }
            if (this.E != null) {
                canvas.translate(O(this.f727m * this.f730p), 0.0f);
                this.E.a(canvas, O(this.f730p), O(this.f731q), this.f726l);
                canvas.translate(-O(this.f727m * this.f730p), 0.0f);
            }
            canvas.translate(-f7, -f8);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        if (isInEditMode()) {
            return;
        }
        this.f720f.i();
        k();
        D();
        if (this.I) {
            F(this.f732r, j(this.f727m));
        } else {
            F(j(this.f727m), this.f733s);
        }
    }

    public void p(boolean z7) {
        this.O = z7;
    }

    public void q(boolean z7) {
        this.f721g.a(z7);
    }

    public void r(boolean z7) {
        this.f721g.e(z7);
    }

    public b s(String str) {
        return new b(new o1.a(str));
    }

    public void setMaxZoom(float f7) {
        this.f717c = f7;
    }

    public void setMidZoom(float f7) {
        this.f716b = f7;
    }

    public void setMinZoom(float f7) {
        this.f715a = f7;
    }

    public void setPositionOffset(float f7) {
        L(f7, true);
    }

    public void setSwipeVertical(boolean z7) {
        this.I = z7;
    }

    public boolean t() {
        return this.O;
    }

    public boolean u() {
        return this.N;
    }

    public boolean v() {
        return this.I;
    }

    public boolean w() {
        return this.f734t != this.f715a;
    }

    public void x(int i7, boolean z7) {
        if (this.I) {
            float fO = (-i7) * O(this.f731q);
            if (z7) {
                this.f720f.g(this.f733s, fO);
            } else {
                F(this.f732r, fO);
            }
        } else {
            float fO2 = (-i7) * O(this.f730p);
            if (z7) {
                this.f720f.f(this.f732r, fO2);
            } else {
                F(fO2, this.f733s);
            }
        }
        M(i7);
    }
}
