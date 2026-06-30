package a4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import com.hy.syma.model.h;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import t4.b0;
import t4.t;
import t4.x;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList f148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float[] f156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Paint f159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f164q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ByteBuffer f165r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap f167t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f168u;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f166s == null || c.this.f166s.isRecycled()) {
                return;
            }
            GLES20.glActiveTexture(33984);
            c cVar = c.this;
            cVar.f163p = t.c(cVar.f166s, c.this.f163p, false);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f167t == null || c.this.f167t.isRecycled()) {
                return;
            }
            GLES20.glActiveTexture(33987);
            c cVar = c.this;
            cVar.f164q = t.c(cVar.f167t, c.this.f164q, false);
        }
    }

    /* JADX INFO: renamed from: a4.c$c, reason: collision with other inner class name */
    class RunnableC0001c implements Runnable {
        RunnableC0001c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f167t == null || c.this.f167t.isRecycled()) {
                return;
            }
            GLES20.glActiveTexture(33987);
            c cVar = c.this;
            cVar.f164q = t.c(cVar.f167t, c.this.f164q, false);
        }
    }

    public c() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvoid main()\n{\n    gl_Position = textureTransform*position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n}", "varying highp vec2 textureCoordinate;\n varying highp vec2 textureCoordinate2;\n uniform sampler2D inputImageTexture;\n uniform sampler2D inputImageTexture2;\n void main()\n {\n     lowp vec4 c2 = texture2D(inputImageTexture, textureCoordinate);\n\t   lowp vec4 c1 = texture2D(inputImageTexture2, textureCoordinate2);\n     lowp vec4 outputColor;\n     outputColor.r = c1.r + c2.r * c2.a * (1.0 - c1.a);\n     outputColor.g = c1.g + c2.g * c2.a * (1.0 - c1.a);\n     outputColor.b = c1.b + c2.b * c2.a * (1.0 - c1.a);\n     outputColor.a = c1.a + c2.a * (1.0 - c1.a);\n     gl_FragColor = outputColor;\n }");
    }

    public static float[] d(float[] fArr, boolean z7, boolean z8) {
        if (z7 || z8) {
            Matrix.scaleM(fArr, 0, z7 ? -1.0f : 1.0f, z8 ? -1.0f : 1.0f, 1.0f);
        }
        return fArr;
    }

    private void m() {
        Bitmap bitmap = this.f166s;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f166s.recycle();
            this.f166s = null;
        }
        Bitmap bitmap2 = this.f167t;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f167t.recycle();
            this.f167t = null;
        }
        for (h hVar : this.f160m) {
            if (hVar.a() != null && !hVar.a().isRecycled()) {
                hVar.a().recycle();
            }
        }
        this.f160m.clear();
    }

    public static float[] p(float[] fArr, float f7) {
        Matrix.rotateM(fArr, 0, f7, 0.0f, 0.0f, 1.0f);
        return fArr;
    }

    public void c() {
        this.f155h = false;
        GLES20.glDeleteProgram(this.f151d);
        h();
        m();
    }

    public Bitmap e() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1280, 720, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.f159l);
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public int f() {
        return this.f151d;
    }

    public void g(Context context) {
        this.f158k = context;
        this.f160m = new ArrayList();
        this.f159l = new Paint(5);
        k();
        this.f155h = true;
        l();
    }

    public void h() {
        GLES20.glDeleteTextures(1, new int[]{this.f163p}, 0);
        this.f163p = -1;
        GLES20.glDeleteTextures(1, new int[]{this.f164q}, 0);
        this.f164q = -1;
    }

    public void i(FloatBuffer floatBuffer, FloatBuffer floatBuffer2, boolean z7, boolean z8, boolean z9) {
        GLES20.glUseProgram(this.f151d);
        n();
        r();
        if (this.f155h) {
            float[] fArr = (float[]) this.f156i.clone();
            if (z7) {
                p(fArr, 180.0f);
            }
            d(fArr, z8, z9);
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f152e, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f152e);
            GLES20.glUniformMatrix4fv(this.f157j, 1, false, fArr, 0);
            GLES20.glEnableVertexAttribArray(this.f154g);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f163p);
            GLES20.glUniform1i(this.f162o, 0);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f154g, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f161n);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.f164q);
            GLES20.glUniform1i(this.f162o, 3);
            this.f165r.position(0);
            GLES20.glVertexAttribPointer(this.f161n, 2, 5126, false, 0, (Buffer) this.f165r);
            j();
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f152e);
            GLES20.glDisableVertexAttribArray(this.f154g);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public void k() {
        int iA = t.a(this.f149b, this.f150c);
        this.f151d = iA;
        this.f152e = GLES20.glGetAttribLocation(iA, "position");
        this.f153f = GLES20.glGetUniformLocation(this.f151d, "inputImageTexture");
        this.f154g = GLES20.glGetAttribLocation(this.f151d, "inputTextureCoordinate");
        this.f157j = GLES20.glGetUniformLocation(this.f151d, "textureTransform");
        this.f155h = true;
        this.f161n = GLES20.glGetAttribLocation(f(), "inputTextureCoordinate2");
        this.f162o = GLES20.glGetUniformLocation(f(), "inputImageTexture2");
        GLES20.glEnableVertexAttribArray(this.f161n);
        o();
    }

    public void n() {
        if (this.f168u >= this.f160m.size()) {
            this.f168u++;
            return;
        }
        this.f168u = 0;
        if (((h) this.f160m.get(0)).f() != -1) {
            Canvas canvas = new Canvas(this.f167t);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f158k.getResources().openRawResource(((h) this.f160m.get(this.f168u)).f()));
            canvas.drawBitmap(bitmapDecodeStream, new Rect(0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight()), ((h) this.f160m.get(this.f168u)).d(), this.f159l);
            bitmapDecodeStream.recycle();
            canvas.save();
            canvas.restore();
            q(new RunnableC0001c());
        }
    }

    public void o() {
        s(e());
        t(e());
        this.f160m.clear();
    }

    protected void q(Runnable runnable) {
        synchronized (this.f148a) {
            this.f148a.addLast(runnable);
        }
    }

    protected void r() {
        while (!this.f148a.isEmpty()) {
            ((Runnable) this.f148a.removeFirst()).run();
        }
    }

    public void s(Bitmap bitmap) {
        if (bitmap == null || !bitmap.isRecycled()) {
            if (this.f166s == null) {
                this.f166s = bitmap;
            } else {
                Canvas canvas = new Canvas(this.f166s);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                long jCurrentTimeMillis = System.currentTimeMillis();
                canvas.drawBitmap(bitmap, rect, rect, this.f159l);
                Log.i("setBitmap1", "setBitmap1:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                bitmap.recycle();
                canvas.save();
                canvas.restore();
            }
            q(new a());
        }
    }

    public void t(Bitmap bitmap) {
        if (bitmap == null || !bitmap.isRecycled()) {
            this.f167t = bitmap;
            if (bitmap == null) {
                return;
            }
            q(new b());
        }
    }

    public void u(x xVar, boolean z7, boolean z8) {
        float[] fArrB = b0.b(xVar, z7, z8);
        Log.i("GPUImageRGBInput", "setRotation " + xVar + " " + z7 + " " + z8 + " buffer:" + Arrays.toString(fArrB));
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferOrder.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArrB);
        floatBufferAsFloatBuffer.flip();
        this.f165r = byteBufferOrder;
    }

    public c(String str, String str2) {
        this.f156i = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f163p = -1;
        this.f164q = -1;
        this.f168u = 0;
        u(x.NORMAL, false, true);
        this.f148a = new LinkedList();
        this.f149b = str;
        this.f150c = str2;
    }

    protected void j() {
    }

    public void l() {
    }
}
