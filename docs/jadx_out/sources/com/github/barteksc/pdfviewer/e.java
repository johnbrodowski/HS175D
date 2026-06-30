package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import android.util.Pair;
import com.github.barteksc.pdfviewer.PDFView;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PDFView f796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Pair f800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f811p = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f814c;

        private b() {
        }
    }

    public e(PDFView pDFView) {
        this.f796a = pDFView;
    }

    private int a(int i7) {
        int i8;
        if (this.f796a.getFilteredUserPages() == null) {
            i8 = i7;
        } else {
            if (i7 < 0 || i7 >= this.f796a.getFilteredUserPages().length) {
                return -1;
            }
            i8 = this.f796a.getFilteredUserPages()[i7];
        }
        if (i8 < 0 || i7 >= this.f796a.getDocumentPageCount()) {
            return -1;
        }
        return i8;
    }

    private b b(float f7) {
        b bVar = new b();
        float f8 = -p1.d.d(f7, 0.0f);
        if (this.f796a.v()) {
            int iB = p1.d.b(f8 / this.f798c);
            bVar.f812a = iB;
            bVar.f813b = p1.d.b(Math.abs(f8 - (this.f798c * iB)) / this.f803h);
            bVar.f814c = p1.d.b(this.f801f / this.f804i);
        } else {
            int iB2 = p1.d.b(f8 / this.f799d);
            bVar.f812a = iB2;
            bVar.f814c = p1.d.b(Math.abs(f8 - (this.f799d * iB2)) / this.f804i);
            bVar.f813b = p1.d.b(this.f802g / this.f803h);
        }
        return bVar;
    }

    private Pair c() {
        float optimalPageWidth = 1.0f / this.f796a.getOptimalPageWidth();
        float optimalPageHeight = ((1.0f / this.f796a.getOptimalPageHeight()) * 256.0f) / this.f796a.getZoom();
        return new Pair(Integer.valueOf(p1.d.a(1.0f / ((optimalPageWidth * 256.0f) / this.f796a.getZoom()))), Integer.valueOf(p1.d.a(1.0f / optimalPageHeight)));
    }

    private boolean d(int i7, int i8, int i9, int i10, float f7, float f8) {
        float f9 = i10 * f7;
        float f10 = i9 * f8;
        float f11 = this.f807l;
        float f12 = this.f808m;
        float f13 = f9 + f7 > 1.0f ? 1.0f - f9 : f7;
        float f14 = f10 + f8 > 1.0f ? 1.0f - f10 : f8;
        float f15 = f11 * f13;
        float f16 = f12 * f14;
        RectF rectF = new RectF(f9, f10, f13 + f9, f14 + f10);
        if (f15 <= 0.0f || f16 <= 0.0f) {
            return false;
        }
        if (!this.f796a.f719e.j(i7, i8, f15, f16, rectF, this.f797b)) {
            PDFView pDFView = this.f796a;
            pDFView.f739y.b(i7, i8, f15, f16, rectF, false, this.f797b, pDFView.u(), this.f796a.t());
        }
        this.f797b++;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[PHI: r0 r11
  0x001f: PHI (r0v4 float) = (r0v3 float), (r0v25 float) binds: [B:10:0x002e, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
  0x001f: PHI (r11v4 float) = (r11v3 float), (r11v12 float) binds: [B:10:0x002e, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int f(int r11, int r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.e.f(int, int, boolean):int");
    }

    private void g(int i7, int i8) {
        if (this.f796a.f719e.c(i7, i8, this.f809n, this.f810o, this.f811p)) {
            return;
        }
        PDFView pDFView = this.f796a;
        pDFView.f739y.b(i7, i8, this.f809n, this.f810o, this.f811p, true, 0, pDFView.u(), this.f796a.t());
    }

    public void e() {
        PDFView pDFView = this.f796a;
        this.f798c = pDFView.O(pDFView.getOptimalPageHeight());
        PDFView pDFView2 = this.f796a;
        this.f799d = pDFView2.O(pDFView2.getOptimalPageWidth());
        this.f809n = (int) (this.f796a.getOptimalPageWidth() * 0.3f);
        this.f810o = (int) (this.f796a.getOptimalPageHeight() * 0.3f);
        this.f800e = c();
        this.f801f = -p1.d.d(this.f796a.getCurrentXOffset(), 0.0f);
        this.f802g = -p1.d.d(this.f796a.getCurrentYOffset(), 0.0f);
        this.f803h = this.f798c / ((Integer) this.f800e.second).intValue();
        this.f804i = this.f799d / ((Integer) this.f800e.first).intValue();
        this.f805j = 1.0f / ((Integer) this.f800e.first).intValue();
        float fIntValue = 1.0f / ((Integer) this.f800e.second).intValue();
        this.f806k = fIntValue;
        this.f807l = 256.0f / this.f805j;
        this.f808m = 256.0f / fIntValue;
        this.f797b = 1;
        int iH = h();
        if (this.f796a.getScrollDir().equals(PDFView.c.END)) {
            for (int i7 = 0; i7 < 7 && iH < p1.b.f10034a; i7++) {
                iH += f(i7, iH, true);
            }
            return;
        }
        for (int i8 = 0; i8 > -7 && iH < p1.b.f10034a; i8--) {
            iH += f(i8, iH, false);
        }
    }

    public int h() {
        b bVarB;
        int i7;
        int iF;
        int i8;
        if (!this.f796a.v()) {
            bVarB = b(this.f796a.getCurrentXOffset());
            b bVarB2 = b((this.f796a.getCurrentXOffset() - this.f796a.getWidth()) + 1.0f);
            if (bVarB.f812a == bVarB2.f812a) {
                i7 = (bVarB2.f814c - bVarB.f814c) + 1;
            } else {
                int iIntValue = ((Integer) this.f800e.first).intValue() - bVarB.f814c;
                int i9 = bVarB.f812a;
                while (true) {
                    i9++;
                    if (i9 >= bVarB2.f812a) {
                        break;
                    }
                    iIntValue += ((Integer) this.f800e.first).intValue();
                }
                i7 = bVarB2.f814c + 1 + iIntValue;
            }
            iF = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                int i11 = p1.b.f10034a;
                if (iF >= i11) {
                    break;
                }
                iF += f(i10, i11 - iF, false);
            }
        } else {
            bVarB = b(this.f796a.getCurrentYOffset());
            b bVarB3 = b((this.f796a.getCurrentYOffset() - this.f796a.getHeight()) + 1.0f);
            if (bVarB.f812a == bVarB3.f812a) {
                i8 = (bVarB3.f813b - bVarB.f813b) + 1;
            } else {
                int iIntValue2 = ((Integer) this.f800e.second).intValue() - bVarB.f813b;
                int i12 = bVarB.f812a;
                while (true) {
                    i12++;
                    if (i12 >= bVarB3.f812a) {
                        break;
                    }
                    iIntValue2 += ((Integer) this.f800e.second).intValue();
                }
                i8 = bVarB3.f813b + 1 + iIntValue2;
            }
            iF = 0;
            for (int i13 = 0; i13 < i8; i13++) {
                int i14 = p1.b.f10034a;
                if (iF >= i14) {
                    break;
                }
                iF += f(i13, i14 - iF, false);
            }
        }
        int iA = a(bVarB.f812a - 1);
        if (iA >= 0) {
            g(bVarB.f812a - 1, iA);
        }
        int iA2 = a(bVarB.f812a + 1);
        if (iA2 >= 0) {
            g(bVarB.f812a + 1, iA2);
        }
        return iF;
    }
}
