package u3;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import o3.h;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f12281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12284g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q3.c f12286i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private InterfaceC0155a f12290m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12294q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f12299v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private double f12300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private double f12301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f12302y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12278a = "ARViewTouchListener";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12279b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f12285h = -1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f12287j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f12288k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f12289l = new b(0.0f, 0.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f12291n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f12292o = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12295r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12296s = 0;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0155a {
        void a(float f7, float f8, float f9);

        void b();

        void c(int i7, int i8);

        void d();
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f12303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f12304b;

        public b(float f7, float f8) {
            this.f12303a = f7;
            this.f12304b = f8;
        }

        public float a() {
            return this.f12303a;
        }

        public float b() {
            return this.f12304b;
        }

        public void c(float f7) {
            this.f12303a = f7;
        }

        public void d(float f7) {
            this.f12304b = f7;
        }
    }

    public a(q3.c cVar, h hVar, int i7, int i8) {
        this.f12293p = 0;
        this.f12294q = 0;
        this.f12286i = cVar;
        this.f12297t = i7;
        this.f12298u = i8;
        this.f12299v = Math.sqrt((i7 * i7) + (i8 * i8)) / 30.0d;
        this.f12300w = i7 / 40;
        this.f12301x = i8 / 40;
        this.f12293p = i7 / 2;
        this.f12294q = i8 / 2;
    }

    private float d(MotionEvent motionEvent) {
        float x7 = motionEvent.getX(0) - motionEvent.getX(1);
        float y7 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x7 * x7) + (y7 * y7));
    }

    public float a() {
        return this.f12291n;
    }

    public void b(InterfaceC0155a interfaceC0155a) {
        this.f12290m = interfaceC0155a;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015 A[PHI: r1
  0x0015: PHI (r1v6 float) = (r1v1 float), (r1v2 float) binds: [B:5:0x0013, B:8:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(float r9) {
        /*
            r8 = this;
            u3.a$b r0 = r8.f12289l
            r1 = 0
            r0.c(r1)
            u3.a$b r0 = r8.f12289l
            r0.d(r1)
            u3.a$a r0 = r8.f12290m
            if (r0 == 0) goto L8c
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r2 >= 0) goto L17
        L15:
            r9 = r1
            goto L1e
        L17:
            r1 = 1112014848(0x42480000, float:50.0)
            int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r2 <= 0) goto L1e
            goto L15
        L1e:
            int r1 = r8.f12297t
            int r2 = r1 / 2
            float r2 = (float) r2
            float r2 = r2 * r9
            int r2 = (int) r2
            r8.f12293p = r2
            int r3 = r8.f12298u
            int r4 = r3 / 2
            float r4 = (float) r4
            float r4 = r4 * r9
            int r4 = (int) r4
            r8.f12294q = r4
            int r5 = r8.f12295r
            float r5 = (float) r5
            float r6 = r8.f12292o
            float r5 = r5 / r6
            float r5 = r5 * r9
            int r5 = (int) r5
            r8.f12295r = r5
            int r7 = r8.f12296s
            float r7 = (float) r7
            float r7 = r7 / r6
            float r7 = r7 * r9
            int r6 = (int) r7
            r8.f12296s = r6
            int r7 = r1 / 2
            int r7 = r2 - r7
            int r7 = -r7
            if (r5 >= r7) goto L50
            int r5 = r1 / 2
            int r2 = r2 - r5
            int r2 = -r2
            r8.f12295r = r2
            goto L5b
        L50:
            int r7 = r1 / 2
            int r7 = r2 - r7
            if (r5 <= r7) goto L5b
            int r5 = r1 / 2
            int r2 = r2 - r5
            r8.f12295r = r2
        L5b:
            int r2 = r3 / 2
            int r2 = r4 - r2
            int r2 = -r2
            if (r6 >= r2) goto L69
            int r2 = r3 / 2
            int r4 = r4 - r2
            int r2 = -r4
            r8.f12296s = r2
            goto L74
        L69:
            int r2 = r3 / 2
            int r2 = r4 - r2
            if (r6 <= r2) goto L74
            int r2 = r3 / 2
            int r4 = r4 - r2
            r8.f12296s = r4
        L74:
            int r2 = r8.f12295r
            float r2 = (float) r2
            float r2 = r2 / r9
            float r1 = (float) r1
            float r2 = r2 / r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 * r1
            int r4 = r8.f12296s
            int r4 = -r4
            float r4 = (float) r4
            float r4 = r4 / r9
            float r3 = (float) r3
            float r4 = r4 / r3
            float r4 = r4 * r1
            r0.a(r9, r2, r4)
            r8.f12291n = r9
            r8.f12292o = r9
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.a.c(float):void");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f12281d = motionEvent.getX();
            this.f12283f = motionEvent.getY();
            this.f12284g = System.currentTimeMillis();
            this.f12280c = motionEvent.getPointerCount() > 1;
        } else if (action == 1) {
            float y7 = this.f12283f - motionEvent.getY();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f12284g;
            if (y7 > 50.0f && (y7 * 1.0f) / jCurrentTimeMillis > 0.2d) {
                this.f12290m.d();
            } else if (y7 >= 50.0f || (y7 * 1.0f) / jCurrentTimeMillis >= -0.2d) {
                this.f12290m.c((int) motionEvent.getX(), (int) motionEvent.getY());
            } else {
                this.f12290m.b();
            }
            this.f12287j = 0.0f;
            this.f12289l.c(0.0f);
            this.f12289l.d(0.0f);
            if (this.f12302y == 7) {
                SDLActivity.nativeSetKcfClick((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if (action == 2) {
            this.f12282e = motionEvent.getX();
            int pointerCount = motionEvent.getPointerCount();
            if (this.f12286i != null) {
                if (pointerCount == 2) {
                    this.f12289l.c(0.0f);
                    this.f12289l.d(0.0f);
                    if (this.f12287j == 0.0f) {
                        this.f12287j = d(motionEvent);
                    } else {
                        this.f12288k = d(motionEvent);
                        if (Math.abs(r12 - this.f12287j) >= this.f12299v) {
                            if (this.f12290m != null) {
                                float f7 = (this.f12291n * this.f12288k) / this.f12287j;
                                this.f12291n = f7;
                                if (f7 < 1.0f) {
                                    this.f12291n = 1.0f;
                                } else if (f7 > 50.0f) {
                                    this.f12291n = 50.0f;
                                }
                                int i7 = this.f12297t;
                                float f8 = this.f12291n;
                                int i8 = (int) ((i7 / 2) * f8);
                                this.f12293p = i8;
                                int i9 = this.f12298u;
                                int i10 = (int) ((i9 / 2) * f8);
                                this.f12294q = i10;
                                float f9 = this.f12295r;
                                float f10 = this.f12292o;
                                int i11 = (int) ((f9 / f10) * f8);
                                this.f12295r = i11;
                                int i12 = (int) ((this.f12296s / f10) * f8);
                                this.f12296s = i12;
                                if (i11 < (-(i8 - (i7 / 2)))) {
                                    this.f12295r = -(i8 - (i7 / 2));
                                } else if (i11 > i8 - (i7 / 2)) {
                                    this.f12295r = i8 - (i7 / 2);
                                }
                                if (i12 < (-(i10 - (i9 / 2)))) {
                                    this.f12296s = -(i10 - (i9 / 2));
                                } else if (i12 > i10 - (i9 / 2)) {
                                    this.f12296s = i10 - (i9 / 2);
                                }
                                float f11 = ((this.f12295r / f8) / i7) * 2.0f;
                                float f12 = (((-this.f12296s) / f8) / i9) * 2.0f;
                                Log.w("onTouchEvent", "translation:" + this.f12293p + " centerX:" + this.f12295r + " tmpX:" + f11 + " tmpY:" + f12 + " scale:" + this.f12291n);
                                this.f12290m.a(this.f12291n, f11, f12);
                                this.f12292o = this.f12291n;
                            }
                            this.f12287j = this.f12288k;
                        }
                    }
                } else if (pointerCount == 1) {
                    if (this.f12289l.a() == 0.0f && this.f12289l.b() == 0.0f) {
                        this.f12289l.c(motionEvent.getX());
                        this.f12289l.d(motionEvent.getY());
                    } else {
                        float x7 = motionEvent.getX() - this.f12289l.a();
                        float y8 = motionEvent.getY() - this.f12289l.b();
                        boolean z7 = ((double) Math.abs(x7)) > this.f12300w || ((double) Math.abs(y8)) > this.f12301x;
                        if (this.f12290m != null && z7) {
                            float f13 = x7 * 2.0f;
                            if (f13 < 0.0f) {
                                float f14 = this.f12293p;
                                float fAbs = Math.abs(this.f12295r + f13);
                                int i13 = this.f12297t;
                                if (f14 < fAbs + (i13 / 2)) {
                                    this.f12295r = (i13 / 2) - this.f12293p;
                                } else {
                                    this.f12295r = (int) (this.f12295r + f13);
                                }
                            } else {
                                int i14 = this.f12293p;
                                int i15 = this.f12297t;
                                int i16 = this.f12295r;
                                if (f13 > i14 - ((i15 / 2) + i16)) {
                                    this.f12295r = i14 - (i15 / 2);
                                } else {
                                    this.f12295r = (int) (i16 + f13);
                                }
                            }
                            float f15 = y8 * 2.0f;
                            if (f15 < 0.0f) {
                                float f16 = this.f12294q;
                                float fAbs2 = Math.abs(this.f12296s + f15);
                                int i17 = this.f12298u;
                                if (f16 < fAbs2 + (i17 / 2)) {
                                    this.f12296s = (i17 / 2) - this.f12294q;
                                } else {
                                    this.f12296s = (int) (this.f12296s + f15);
                                }
                            } else {
                                int i18 = this.f12294q;
                                int i19 = this.f12298u;
                                int i20 = this.f12296s;
                                if (f15 > i18 - ((i19 / 2) + i20)) {
                                    this.f12296s = i18 - (i19 / 2);
                                } else {
                                    this.f12296s = (int) (i20 + f15);
                                }
                            }
                            float f17 = this.f12295r;
                            float f18 = this.f12291n;
                            this.f12290m.a(f18, ((f17 / f18) / this.f12297t) * 2.0f, (((-this.f12296s) / f18) / this.f12298u) * 2.0f);
                            this.f12289l.c(motionEvent.getX());
                            this.f12289l.d(motionEvent.getY());
                        }
                    }
                }
            }
        }
        return true;
    }
}
