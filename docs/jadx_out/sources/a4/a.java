package a4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.hy.syma.model.h;
import com.hy.syma.model.k;
import java.io.Serializable;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import t4.e0;
import t4.t;

/* JADX INFO: loaded from: classes.dex */
public class a implements Serializable {
    private int A;
    private int B;
    private int C;
    private int[] D;
    private int[] E;
    private int[] F;
    private int G;
    public RectF H;
    private Context I;
    private e0 J;
    private h K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList f122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int[] f131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int[] f132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int[] f133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Bitmap f137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bitmap f138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f141t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public k f142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected float[] f143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected float[] f144w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected float[] f145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f146y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f147z;

    public a() {
        this("attribute vec4 position;attribute vec4 inputTextureCoordinate;\nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;void main() {gl_Position = textureTransform*position;textureCoordinate = inputTextureCoordinate.xy;}", "precision mediump float;uniform sampler2D tex_y;uniform sampler2D tex_u;uniform sampler2D tex_v;varying vec2 textureCoordinate;//公式转码\nvoid getRgbByYuv(in float y, in float u, in float v, inout float r, inout float g, inout float b){  \n    //\n    y = 1.164*(y - 0.0625);\n    u = u - 0.5;\n    v = v - 0.5;\n    //\n    r = y + 1.596023559570*v;\n    g = y - 0.3917694091796875*u - 0.8129730224609375*v;\n    b = y + 2.017227172851563*u;\n}void main() {    float r,g,b;\n    float y = texture2D(tex_y, textureCoordinate).r;\n    float u = texture2D(tex_u, textureCoordinate).r;\n    float v = texture2D(tex_v, textureCoordinate).r;\n    getRgbByYuv(y, u, v, r, g, b);\n\n    gl_FragColor = vec4(r,g,b, 1.0); }");
    }

    private void b() {
        int[] iArr = this.f132k;
        if (iArr != null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.f132k = null;
        }
        int[] iArr2 = this.f131j;
        if (iArr2 != null) {
            GLES20.glDeleteFramebuffers(1, iArr2, 0);
            this.f131j = null;
        }
    }

    private void c() {
        int[] iArr = this.f133l;
        if (iArr != null) {
            GLES20.glDeleteBuffers(2, IntBuffer.wrap(iArr));
            this.f133l = null;
        }
    }

    public static float[] e(float[] fArr, boolean z7, boolean z8) {
        if (z7 || z8) {
            Matrix.scaleM(fArr, 0, z7 ? -1.0f : 1.0f, z8 ? -1.0f : 1.0f, 1.0f);
        }
        return fArr;
    }

    public static float[] s(float[] fArr, float f7) {
        Matrix.rotateM(fArr, 0, f7, 0.0f, 0.0f, 1.0f);
        return fArr;
    }

    public final void a() {
        this.f130i = false;
        GLES20.glDeleteProgram(this.f125d);
        i();
        b();
        c();
    }

    public void d() {
        if (this.f137p != null) {
            Canvas canvas = new Canvas(this.f137p);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            Paint paint = new Paint(5);
            paint.setAlpha(100);
            Paint paint2 = new Paint(InputDeviceCompat.SOURCE_KEYBOARD);
            paint2.setTextSize(36.0f);
            paint2.setColor(SupportMenu.CATEGORY_MASK);
            paint2.setFakeBoldText(false);
            paint2.setTypeface(Typeface.DEFAULT);
            h hVar = this.K;
            if (hVar != null && hVar.f() != -1) {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.I.getResources().openRawResource(this.K.f()));
                canvas.drawBitmap(bitmapDecodeStream, new Rect(0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight()), this.K.d(), paint);
                bitmapDecodeStream.recycle();
            }
            for (h hVar2 : this.f141t) {
                if (hVar2.e() == 2 && hVar2.a() != null) {
                    canvas.drawBitmap(hVar2.a(), new Rect(0, 0, hVar2.a().getWidth(), hVar2.a().getHeight()), hVar2.d(), paint2);
                }
                if (hVar2.f() != -1) {
                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(this.I.getResources().openRawResource(hVar2.f()));
                    Rect rect = new Rect(0, 0, bitmapDecodeStream2.getWidth(), bitmapDecodeStream2.getHeight());
                    if (hVar2.e() == 4) {
                        paint.setAlpha(255);
                        canvas.drawBitmap(bitmapDecodeStream2, rect, hVar2.d(), paint);
                    } else {
                        paint.setAlpha(100);
                        canvas.drawBitmap(bitmapDecodeStream2, rect, hVar2.d(), paint);
                    }
                    bitmapDecodeStream2.recycle();
                }
                if (hVar2.b() != null) {
                    canvas.drawText(hVar2.b(), hVar2.c().x, hVar2.c().y, paint2);
                }
            }
            canvas.save();
            canvas.restore();
        }
    }

    public List f() {
        return this.f141t;
    }

    public int g() {
        return this.f125d;
    }

    public void h(Context context) {
        this.I = context;
        this.K = new h(0);
        this.f141t = new ArrayList();
        this.J = new e0();
        l();
        this.f130i = true;
        m();
        this.f135n = 0;
        this.f136o = 1;
        this.D[0] = -1;
        this.E[0] = -1;
        this.F[0] = -1;
        this.J.e();
        this.J.c(-1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 10.0f);
        this.J.g(0.0f, 0.0f, 10.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        this.J.f(1.0f, 1.0f, 0.0f);
        y(this.J.b());
        this.J.a();
    }

    public void i() {
        o();
    }

    public void j(com.hy.syma.model.f fVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, boolean z7, boolean z8, boolean z9) {
        GLES20.glUseProgram(this.f125d);
        u();
        if (this.f130i) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f126e, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f126e);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f127f, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f127f);
            float[] fArr = (float[]) this.f143v.clone();
            if (z7) {
                s(fArr, 180.0f);
            }
            e(fArr, z8, z9);
            GLES20.glUniformMatrix4fv(this.f146y, 1, false, fArr, 0);
            if (fVar.j()) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, fVar.g()[0]);
                GLES20.glUniform1i(this.A, 0);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, fVar.c()[0]);
                GLES20.glUniform1i(this.B, 1);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, fVar.e()[0]);
                GLES20.glUniform1i(this.C, 2);
            }
            k();
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f126e);
            GLES20.glDisableVertexAttribArray(this.f127f);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public void l() {
        int iA = t.a(this.f123b, this.f124c);
        this.f125d = iA;
        this.f126e = GLES20.glGetAttribLocation(iA, "position");
        this.f127f = GLES20.glGetAttribLocation(this.f125d, "inputTextureCoordinate");
        this.f146y = GLES20.glGetUniformLocation(this.f125d, "textureTransform");
        this.f130i = true;
        this.A = GLES20.glGetUniformLocation(this.f125d, "tex_y");
        this.B = GLES20.glGetUniformLocation(this.f125d, "tex_u");
        this.C = GLES20.glGetUniformLocation(this.f125d, "tex_v");
    }

    public void n(int i7, int i8) {
        this.f128g = i7;
        this.f129h = i8;
        this.H = new RectF(0.0f, 0.0f, this.f128g, this.f129h);
    }

    public void o() {
        Bitmap bitmap = this.f139r;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f139r.recycle();
            this.f139r = null;
        }
        Bitmap bitmap2 = this.f137p;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f137p.recycle();
            this.f137p = null;
        }
        Bitmap bitmap3 = this.f138q;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        this.f138q.recycle();
        this.f138q = null;
    }

    public void q() {
        for (h hVar : this.f141t) {
            if (hVar.a() != null && !hVar.a().isRecycled()) {
                hVar.a().recycle();
            }
        }
        this.f141t.clear();
    }

    public void r(float f7, float f8, float f9, float f10) {
        Matrix.rotateM(this.f144w, 0, f7, f8, f9, f10);
    }

    protected void t(Runnable runnable) {
        synchronized (this.f122a) {
            this.f122a.addLast(runnable);
        }
    }

    protected void u() {
        while (!this.f122a.isEmpty()) {
            ((Runnable) this.f122a.removeFirst()).run();
        }
    }

    public void v(Bitmap bitmap) {
        this.f139r = bitmap;
    }

    public void w(Bitmap bitmap) {
        this.f137p = bitmap;
    }

    public void x(List list) {
        this.f141t = list;
    }

    public void y(float[] fArr) {
        this.f143v = fArr;
    }

    public void z(b bVar) {
        this.f147z = bVar;
    }

    public a(String str, String str2) {
        this.f131j = null;
        this.f132k = null;
        this.f134m = 4;
        this.f140s = 0;
        this.f142u = new k(0.0f, 0.0f, 0.0f);
        this.f143v = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f144w = new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f145x = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.D = new int[1];
        this.E = new int[1];
        this.F = new int[1];
        this.G = 0;
        this.K = null;
        this.f122a = new LinkedList();
        this.f123b = str;
        this.f124c = str2;
        r(-180.0f, 0.0f, 0.0f, 1.0f);
    }

    protected void k() {
    }

    public void m() {
    }

    public void p() {
    }
}
