package com.lgQxView;

import a.g;
import a.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.lgQxView.LgVideoView;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class LgVideoView extends SurfaceView implements SurfaceHolder.Callback {
    private ByteBuffer A;
    private int B;
    private int C;
    private Bitmap D;
    private int E;
    private int F;
    private e G;
    private float H;
    private float I;
    private float J;
    private volatile int K;
    private volatile int L;
    private volatile boolean M;
    private g N;
    private a.b O;
    private LgHwEncoderCallback P;
    private int Q;
    private int R;
    private String S;
    private boolean T;
    private long U;
    private boolean V;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OnScreenshotListener f6752a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f6753a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OnRecordTimeListener f6754b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f6755b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f6756c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f6757c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f6758d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f6759d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a.c f6760e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f6761e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f6762f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f6763f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f6764g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f6765g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a.d f6766h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f6767h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceTexture f6768i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private HandlerThread f6769i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6770j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Handler f6771j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f6772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6780s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6781t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6782u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6783v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f6784w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ByteBuffer f6785x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ByteBuffer f6786y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ByteBuffer f6787z;

    public interface OnRecordTimeListener {
        void onRecordTimeUpdate(long j7);
    }

    public interface OnScreenshotListener {
        void onScreenshot(String str, boolean z7);
    }

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            LgVideoView.this.s(message);
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f6790b;

        static {
            int[] iArr = new int[c.values().length];
            f6790b = iArr;
            try {
                iArr[c.OES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6790b[c.YUV_PLANAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6790b[c.YUV_PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6790b[c.BITMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.values().length];
            f6789a = iArr2;
            try {
                iArr2[e.YUV420P.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6789a[e.YUV422P.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6789a[e.YUYV.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public enum c {
        NONE,
        OES,
        YUV_PLANAR,
        YUV_PACKED,
        BITMAP
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ByteBuffer f6797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f6800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f6801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public OnScreenshotListener f6802f;

        private d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public enum e {
        YUV420P,
        YUV422P,
        YUYV
    }

    public LgVideoView(Context context) {
        this(context, null);
    }

    private void g(int i7, int i8, int i9) {
        ByteBuffer byteBuffer = this.f6785x;
        if (byteBuffer == null || byteBuffer.capacity() < i7) {
            this.f6785x = ByteBuffer.allocateDirect(i7);
        }
        ByteBuffer byteBuffer2 = this.f6786y;
        if (byteBuffer2 == null || byteBuffer2.capacity() < i8) {
            this.f6786y = ByteBuffer.allocateDirect(i8);
        }
        ByteBuffer byteBuffer3 = this.f6787z;
        if (byteBuffer3 == null || byteBuffer3.capacity() < i9) {
            this.f6787z = ByteBuffer.allocateDirect(i9);
        }
    }

    private void h(c cVar) {
        a.b bVar;
        a.c cVar2;
        g gVar;
        c cVar3 = cVar;
        if (cVar3 == c.NONE || !this.f6764g) {
            return;
        }
        if (cVar3 == c.YUV_PLANAR && this.G == e.YUYV) {
            cVar3 = c.YUV_PACKED;
        }
        this.f6784w = cVar3;
        a aVar = null;
        if (this.L == 2 && this.M) {
            Surface surfaceB = (this.K != 1 || (gVar = this.N) == null) ? (this.K != 2 || (bVar = this.O) == null) ? null : bVar.b() : gVar.b();
            if (surfaceB != null && (cVar2 = this.f6760e) != null) {
                h hVar = new h(cVar2, surfaceB);
                hVar.a();
                GLES20.glViewport(0, 0, this.Q, this.R);
                GLES20.glClear(16384);
                i(r(this.f6784w), false);
                hVar.b(System.nanoTime());
                hVar.d();
                hVar.c();
            }
        }
        this.f6762f.a();
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        GLES20.glViewport(0, 0, width, height);
        GLES20.glClear(16384);
        i(r(cVar3), true);
        if (!this.W || this.f6753a0 == null || this.f6755b0 <= 0) {
            this.f6762f.d();
        } else {
            int[] iArr = new int[4];
            GLES20.glGetIntegerv(2978, iArr, 0);
            GLES20.glViewport(0, 0, this.f6755b0, this.f6757c0);
            GLES20.glClear(16384);
            i(r(cVar3), false);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f6755b0 * this.f6757c0 * 4);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            GLES20.glReadPixels(0, 0, this.f6755b0, this.f6757c0, 6408, 5121, byteBufferAllocateDirect);
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
            GLES20.glClear(16384);
            i(r(cVar3), true);
            this.f6762f.d();
            final d dVar = new d(aVar);
            dVar.f6797a = byteBufferAllocateDirect;
            dVar.f6798b = this.f6755b0;
            dVar.f6799c = this.f6757c0;
            dVar.f6800d = this.f6753a0;
            dVar.f6801e = this.f6759d0;
            dVar.f6802f = this.f6752a;
            this.f6771j0.post(new Runnable() { // from class: y4.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13207a.l(dVar);
                }
            });
            this.W = false;
        }
        if (!this.V || this.f6754b == null) {
            return;
        }
        this.f6754b.onRecordTimeUpdate(SystemClock.elapsedRealtime() - this.U);
    }

    private void i(int i7, boolean z7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Bitmap bitmap;
        int i15;
        int i16;
        int i17;
        if (i7 == 0) {
            return;
        }
        GLES20.glUseProgram(i7);
        GLES20.glBindBuffer(34962, this.f6779r);
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        if (z7) {
            float f7 = this.H;
            Matrix.scaleM(fArr, 0, f7, f7, 1.0f);
            Matrix.translateM(fArr, 0, this.I, this.J, 0.0f);
        }
        if (i7 == this.f6775n || i7 == this.f6776o) {
            ByteBuffer byteBuffer = this.f6785x;
            if (byteBuffer != null && (i8 = this.B) > 0 && (i9 = this.f6780s) >= 0) {
                int i18 = this.f6765g0 ? 9729 : 9728;
                int i19 = this.C;
                e eVar = this.G;
                if (eVar == e.YUV422P) {
                    i12 = i19;
                    i13 = i12;
                    i10 = i8 / 2;
                    i11 = i10;
                } else {
                    if (eVar == e.YUV420P) {
                        i10 = i8 / 2;
                        i11 = i10;
                        i12 = i19 / 2;
                    } else {
                        i10 = i8;
                        i11 = i10;
                        i12 = i19;
                    }
                    i13 = i12;
                }
                a.e.c(i9, this.f6781t, this.f6782u, byteBuffer, this.f6786y, this.f6787z, i8, i19, i10, i12, i11, i13, i18);
                GLES20.glUniform1i(GLES20.glGetUniformLocation(i7, "yTexture"), 0);
                GLES20.glUniform1i(GLES20.glGetUniformLocation(i7, "uTexture"), 1);
                GLES20.glUniform1i(GLES20.glGetUniformLocation(i7, "vTexture"), 2);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.f6780s);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, this.f6781t);
                GLES20.glActiveTexture(33986);
                i14 = this.f6782u;
                GLES20.glBindTexture(3553, i14);
            }
        } else if (i7 == this.f6777p) {
            ByteBuffer byteBuffer2 = this.A;
            if (byteBuffer2 != null && (i16 = this.B) > 0 && (i17 = this.f6783v) >= 0) {
                i15 = this.f6765g0 ? 9729 : 9728;
                int i20 = this.C;
                GLES20.glBindTexture(3553, i17);
                GLES20.glTexImage2D(3553, 0, 6410, i16, i20, 0, 6410, 5121, byteBuffer2);
                float f8 = i15;
                GLES20.glTexParameterf(3553, 10241, f8);
                GLES20.glTexParameterf(3553, 10240, f8);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLES20.glUniform1i(GLES20.glGetUniformLocation(i7, "sTexture"), 0);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.f6783v);
            }
        } else if (i7 == this.f6773l) {
            this.f6768i.updateTexImage();
            this.f6768i.getTransformMatrix(this.f6772k);
            GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(i7, "uSTMatrix"), 1, false, this.f6772k, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.f6770j);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(i7, "sTexture"), 0);
        } else if (i7 == this.f6778q && (bitmap = this.D) != null) {
            boolean z8 = this.f6765g0;
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            i15 = z8 ? 9729 : 9728;
            GLES20.glTexParameteri(3553, 10241, i15);
            GLES20.glTexParameteri(3553, 10240, i15);
            i14 = iArr[0];
            GLES20.glUniform1i(GLES20.glGetUniformLocation(i7, "sTexture"), 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i14);
        }
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(i7, "uMVPMatrix"), 1, false, fArr, 0);
        j();
    }

    private void j() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f6773l, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f6773l, "aTexCoord");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 16, 0);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 16, 8);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
    }

    private void k() {
        a.c cVar = new a.c();
        this.f6760e = cVar;
        h hVar = new h(cVar, getHolder().getSurface());
        this.f6762f = hVar;
        hVar.a();
        this.f6773l = a.e.b("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTexCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTexCoord);\n}");
        this.f6775n = a.e.b("precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D yTexture;\nuniform sampler2D uTexture;\nuniform sampler2D vTexture;\nvoid main() {\n    float y = texture2D(yTexture, vTexCoord).r;\n    float u = texture2D(uTexture, vTexCoord).r - 0.5;\n    float v = texture2D(vTexture, vTexCoord).r - 0.5;\n    float r = y + 1.402 * v;\n    float g = y - 0.344 * u - 0.714 * v;\n    float b = y + 1.772 * u;\n    gl_FragColor = vec4(r, g, b, 1.0);\n}");
        this.f6776o = a.e.b("precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D yTexture;\nuniform sampler2D uTexture;\nuniform sampler2D vTexture;\nvoid main() {\n    float y = texture2D(yTexture, vTexCoord).r;\n    float u = texture2D(uTexture, vTexCoord).r - 0.5;\n    float v = texture2D(vTexture, vTexCoord).r - 0.5;\n    float r = y + 1.5748 * v;\n    float g = y - 0.1873 * u - 0.4681 * v;\n    float b = y + 1.8556 * u;\n    gl_FragColor = vec4(r, g, b, 1.0);\n}");
        this.f6778q = a.e.b("precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTexCoord);\n}");
        this.f6777p = a.e.b("precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    // 每个像素对应两个字节，纹理格式为 GL_LUMINANCE_ALPHA 或 RG，这里用单通道宽 w*2\n    float x = vTexCoord.x * float(textureSize(sTexture, 0).x);\n    float y = vTexCoord.y;\n    vec2 uvY0 = vec2((floor(x) * 2.0 + 0.5) / float(textureSize(sTexture, 0).x), y);\n    vec2 uvY1 = vec2((floor(x) * 2.0 + 1.5) / float(textureSize(sTexture, 0).x), y);\n    float y0 = texture2D(sTexture, uvY0).r;\n    float u  = texture2D(sTexture, uvY0).a;\n    float y1 = texture2D(sTexture, uvY1).r;\n    float v  = texture2D(sTexture, uvY1).a;\n    float r = y0 + 1.402 * v;\n    float g = y0 - 0.344 * u - 0.714 * v;\n    float b = y0 + 1.772 * u;\n    gl_FragColor = vec4(r, g, b, 1.0);\n}");
        this.f6774m = this.f6775n;
        this.f6779r = a.e.a();
        int[] iArr = new int[4];
        GLES20.glGenTextures(4, iArr, 0);
        this.f6780s = iArr[0];
        this.f6781t = iArr[1];
        this.f6782u = iArr[2];
        this.f6783v = iArr[3];
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        GLES20.glBindTexture(36197, iArr2[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        this.f6770j = iArr2[0];
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6770j);
        this.f6768i = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: y4.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f13205a.m(surfaceTexture2);
            }
        });
        this.f6766h = new a.d(new Surface(this.f6768i));
        this.f6764g = true;
        Matrix.setIdentityM(this.f6772k, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(SurfaceTexture surfaceTexture) {
        this.f6758d.sendEmptyMessage(9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(d dVar) {
        dVar.f6802f.onScreenshot(dVar.f6800d, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(d dVar) {
        dVar.f6802f.onScreenshot(dVar.f6800d, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        try {
            int i7 = this.K;
            if (i7 == 1) {
                this.N = new g(this.Q, this.R, this.S, this.T);
            } else if (i7 == 2) {
                this.O = new a.b(this.Q, this.R, this.P);
            }
            this.M = true;
            this.L = 2;
            this.U = SystemClock.elapsedRealtime();
            this.V = true;
            Log.d("LgVideoView", "Encoding started, state=2");
        } catch (Exception e8) {
            Log.e("LgVideoView", "startEncoding failed", e8);
            this.K = 0;
            this.L = 0;
            this.M = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        a.b bVar;
        int i7 = this.K;
        if (i7 == 1) {
            g gVar = this.N;
            if (gVar != null) {
                gVar.c();
                this.N = null;
            }
        } else if (i7 == 2 && (bVar = this.O) != null) {
            bVar.c();
            this.O = null;
        }
        this.K = 0;
        this.V = false;
        if (this.f6754b != null && this.U != 0) {
            this.f6754b.onRecordTimeUpdate(SystemClock.elapsedRealtime() - this.U);
        }
        Log.d("LgVideoView", "Encoding stopped");
    }

    private int r(c cVar) {
        int i7 = b.f6790b[cVar.ordinal()];
        if (i7 == 1) {
            return this.f6773l;
        }
        if (i7 == 2) {
            return this.f6774m;
        }
        if (i7 == 3) {
            return this.f6777p;
        }
        if (i7 != 4) {
            return 0;
        }
        return this.f6778q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(Message message) {
        c cVar;
        int i7 = message.what;
        if (i7 == 0) {
            k();
        }
        switch (i7) {
            case 2:
                v();
                break;
            case 3:
                if (!this.f6764g) {
                }
                cVar = this.f6784w;
                h(cVar);
                break;
            case 4:
                if (this.f6764g) {
                    cVar = c.YUV_PLANAR;
                    h(cVar);
                }
                break;
            case 5:
                if (this.f6764g) {
                    cVar = c.BITMAP;
                    h(cVar);
                }
                break;
            case 6:
                w();
                break;
            case 7:
                x();
                break;
            case 8:
                if (!this.f6764g) {
                }
                cVar = this.f6784w;
                h(cVar);
                break;
            case 9:
                if (this.f6764g) {
                    cVar = c.OES;
                    h(cVar);
                }
                break;
        }
    }

    private void setAntiMoireEnabled(boolean z7) {
        this.f6765g0 = z7;
    }

    private void t() {
        int i7 = this.f6761e0;
        if (i7 >= 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i7}, 0);
            this.f6761e0 = -1;
        }
        int i8 = this.f6763f0;
        if (i8 >= 0) {
            GLES20.glDeleteTextures(1, new int[]{i8}, 0);
            this.f6763f0 = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void l(final d dVar) {
        Bitmap.CompressFormat compressFormat;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dVar.f6798b, dVar.f6799c, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(dVar.f6797a);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postScale(1.0f, -1.0f, 0.0f, dVar.f6799c / 2.0f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, dVar.f6798b, dVar.f6799c, matrix, true);
        bitmapCreateBitmap.recycle();
        boolean zEndsWith = dVar.f6800d.toLowerCase().endsWith(".png");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(dVar.f6800d);
            int i7 = 100;
            try {
                if (zEndsWith) {
                    compressFormat = Bitmap.CompressFormat.PNG;
                } else {
                    compressFormat = Bitmap.CompressFormat.JPEG;
                    if (!dVar.f6801e) {
                        i7 = 90;
                    }
                }
                bitmapCreateBitmap2.compress(compressFormat, i7, fileOutputStream);
                bitmapCreateBitmap2.recycle();
                if (dVar.f6802f != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: y4.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            LgVideoView.n(dVar);
                        }
                    });
                }
                fileOutputStream.close();
            } finally {
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            if (dVar.f6802f != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: y4.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        LgVideoView.o(dVar);
                    }
                });
            }
        }
    }

    private void v() {
        this.f6764g = false;
        int i7 = this.f6780s;
        if (i7 >= 0) {
            GLES20.glDeleteTextures(4, new int[]{i7, this.f6781t, this.f6782u, this.f6783v}, 0);
            this.f6783v = -1;
            this.f6782u = -1;
            this.f6781t = -1;
            this.f6780s = -1;
        }
        t();
        a.d dVar = this.f6766h;
        if (dVar != null) {
            dVar.a();
            this.f6766h = null;
        }
        SurfaceTexture surfaceTexture = this.f6768i;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f6768i = null;
        }
        if (this.N != null) {
            x();
        }
        h hVar = this.f6762f;
        if (hVar != null) {
            hVar.c();
            this.f6762f = null;
        }
        if (this.K != 0) {
            x();
        }
        a.c cVar = this.f6760e;
        if (cVar != null) {
            cVar.d();
            this.f6760e = null;
        }
        HandlerThread handlerThread = this.f6769i0;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f6769i0 = null;
        }
    }

    private void w() {
        if (this.Q > 0 && this.R > 0) {
            this.f6771j0.post(new Runnable() { // from class: y4.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13206a.p();
                }
            });
            return;
        }
        Log.e("LgVideoView", "Invalid record size");
        this.K = 0;
        this.L = 0;
    }

    private void x() {
        this.M = false;
        this.f6771j0.post(new Runnable() { // from class: y4.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f13209a.q();
            }
        });
    }

    public void feedH264(byte[] bArr, int i7, int i8, long j7) {
        a.d dVar = this.f6766h;
        if (dVar != null) {
            dVar.b(bArr, i7, i8, j7, false);
            this.E = i7;
            this.F = i8;
        }
    }

    public void feedH265(byte[] bArr, int i7, int i8, long j7) {
        a.d dVar = this.f6766h;
        if (dVar != null) {
            dVar.b(bArr, i7, i8, j7, true);
            this.E = i7;
            this.F = i8;
        }
    }

    public void feedJPEG(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        this.D = bitmap;
        this.E = bitmap.getWidth();
        this.F = bitmap.getHeight();
        this.f6758d.sendEmptyMessage(5);
    }

    public void feedYUV420(byte[] bArr, int i7, int i8) {
        a(bArr, i7, i8, e.YUV420P);
    }

    public void feedYUV422(byte[] bArr, int i7, int i8) {
        a(bArr, i7, i8, e.YUV422P);
    }

    public int getRecordState() {
        return this.L;
    }

    public void release() {
        HandlerThread handlerThread = this.f6769i0;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f6769i0 = null;
        }
        HandlerThread handlerThread2 = this.f6756c;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
            this.f6756c = null;
        }
    }

    public void setOnRecordTimeListener(OnRecordTimeListener onRecordTimeListener) {
        this.f6754b = onRecordTimeListener;
    }

    public void setScalePercent(float f7) {
        this.H = (f7 * 2.0f) + 1.0f;
        this.f6758d.sendEmptyMessage(3);
    }

    public void setScreenshotListener(OnScreenshotListener onScreenshotListener) {
        this.f6752a = onScreenshotListener;
    }

    public void setUseBT709(boolean z7) {
        this.f6767h0 = z7;
        this.f6774m = z7 ? this.f6776o : this.f6775n;
    }

    public void startLRecord(int i7, int i8, LgHwEncoderCallback lgHwEncoderCallback) {
        if (this.K != 0) {
            Log.w("LgVideoView", "Already recording, ignore startLRecord");
            return;
        }
        this.Q = i7;
        this.R = i8;
        this.P = lgHwEncoderCallback;
        this.K = 2;
        this.L = 1;
        this.f6758d.sendEmptyMessage(6);
    }

    public void startRecord(int i7, int i8, String str, boolean z7) {
        if (this.K != 0) {
            Log.w("LgVideoView", "Already recording, ignore startRecord");
            return;
        }
        this.Q = i7;
        this.R = i8;
        this.S = str;
        this.T = z7;
        this.K = 1;
        this.L = 1;
        this.f6758d.sendEmptyMessage(6);
    }

    public void stopRecord() {
        if (this.K == 0) {
            return;
        }
        this.L = 0;
        this.f6758d.sendEmptyMessage(7);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        Handler handler = this.f6758d;
        handler.sendMessage(handler.obtainMessage(1, i8, i9));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Handler handler = this.f6758d;
        handler.sendMessage(handler.obtainMessage(0));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f6764g = false;
        this.f6758d.sendEmptyMessage(2);
    }

    public void takeScreenshot(int i7, int i8, String str) {
        takeScreenshot(i7, i8, str, false);
    }

    public LgVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6764g = false;
        this.f6770j = -1;
        this.f6772k = new float[16];
        this.f6780s = -1;
        this.f6781t = -1;
        this.f6782u = -1;
        this.f6783v = -1;
        this.f6784w = c.NONE;
        this.G = e.YUV420P;
        this.H = 1.0f;
        this.K = 0;
        this.L = 0;
        this.M = false;
        this.T = false;
        this.U = 0L;
        this.V = false;
        this.f6759d0 = false;
        this.f6761e0 = -1;
        this.f6763f0 = -1;
        this.f6765g0 = true;
        this.f6767h0 = false;
        getHolder().addCallback(this);
        HandlerThread handlerThread = new HandlerThread("LgVideoGLThread");
        this.f6756c = handlerThread;
        handlerThread.start();
        this.f6758d = new a(this.f6756c.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("LgVideoBgThread");
        this.f6769i0 = handlerThread2;
        handlerThread2.start();
        this.f6771j0 = new Handler(this.f6769i0.getLooper());
    }

    public final void a(byte[] bArr, int i7, int i8, e eVar) {
        int i9;
        ByteBuffer byteBuffer;
        int i10;
        if (bArr == null || i7 <= 0 || i8 <= 0) {
            return;
        }
        this.G = eVar;
        this.B = i7;
        this.C = i8;
        this.E = i7;
        this.F = i8;
        int i11 = b.f6789a[eVar.ordinal()];
        if (i11 == 1) {
            int i12 = i7 * i8;
            i9 = i12 / 4;
            g(i12, i9, i9);
            this.f6785x.clear();
            this.f6786y.clear();
            this.f6787z.clear();
            this.f6785x.put(bArr, 0, i12);
            this.f6786y.put(bArr, i12, i9);
            byteBuffer = this.f6787z;
            i10 = (i12 * 5) / 4;
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    ByteBuffer byteBuffer2 = this.A;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < i7 * i8 * 2) {
                        this.A = ByteBuffer.allocateDirect(i7 * i8 * 2);
                    }
                    this.A.clear();
                    this.A.put(bArr, 0, i7 * i8 * 2);
                }
                this.f6758d.sendEmptyMessage(4);
            }
            int i13 = i7 * i8;
            i9 = i13 / 2;
            g(i13, i9, i9);
            this.f6785x.clear();
            this.f6786y.clear();
            this.f6787z.clear();
            this.f6785x.put(bArr, 0, i13);
            this.f6786y.put(bArr, i13, i9);
            byteBuffer = this.f6787z;
            i10 = (i13 * 3) / 2;
        }
        byteBuffer.put(bArr, i10, i9);
        this.f6758d.sendEmptyMessage(4);
    }

    public void takeScreenshot(int i7, int i8, String str, boolean z7) {
        if (this.W) {
            return;
        }
        if (i7 <= 0 || i8 <= 0) {
            this.f6755b0 = this.E;
            this.f6757c0 = this.F;
        } else {
            this.f6755b0 = i7;
            this.f6757c0 = i8;
        }
        if (this.f6755b0 <= 0 || this.f6757c0 <= 0) {
            return;
        }
        this.f6753a0 = str;
        this.f6759d0 = z7;
        this.W = true;
        this.f6758d.sendEmptyMessage(8);
    }
}
