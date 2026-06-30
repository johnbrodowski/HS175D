package a4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import androidx.core.view.InputDeviceCompat;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import t4.b0;
import t4.t;
import t4.x;

/* JADX INFO: loaded from: classes.dex */
public class f extends a4.a {
    public int L;
    public int M;
    public int N;
    private ByteBuffer O;
    public int P;
    public int Q;
    public int R;
    private ByteBuffer S;
    private int T;
    public Bitmap U;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = f.this.f137p;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            GLES20.glActiveTexture(33988);
            f fVar = f.this;
            fVar.R = t.c(fVar.f137p, fVar.R, false);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = f.this.f137p;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            GLES20.glActiveTexture(33988);
            f fVar = f.this;
            fVar.R = t.c(fVar.f137p, fVar.R, false);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f177a;

        c(Bitmap bitmap) {
            this.f177a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = this.f177a;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            GLES20.glActiveTexture(33987);
            f fVar = f.this;
            fVar.N = t.c(this.f177a, fVar.N, false);
        }
    }

    public f() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\nattribute vec4 inputTextureCoordinate3;\nuniform mat4 textureTransform;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvarying vec2 textureCoordinate3;\n \nvoid main()\n{\n    gl_Position = textureTransform*position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n    textureCoordinate3 = inputTextureCoordinate3.xy;\n}", "precision mediump float;uniform sampler2D tex_y;uniform sampler2D tex_u;uniform sampler2D tex_v;varying vec2 textureCoordinate;uniform sampler2D inputImageTexture3;\nvarying vec2 textureCoordinate3;\n//公式转码\nvoid getRgbByYuv(in float y, in float u, in float v, inout float r, inout float g, inout float b){  \n    //\n    y = 1.164*(y - 0.0625);\n    u = u - 0.5;\n    v = v - 0.5;\n    //\n    r = y + 1.596023559570*v;\n    g = y - 0.3917694091796875*u - 0.8129730224609375*v;\n    b = y + 2.017227172851563*u;\n}void main() {    float r,g,b;\n    float y = texture2D(tex_y, textureCoordinate).r;\n    float u = texture2D(tex_u, textureCoordinate).r;\n    float v = texture2D(tex_v, textureCoordinate).r;\n    getRgbByYuv(y, u, v, r, g, b);\n     lowp vec4 outputColor2  = vec4(r,g,b, 1.0);      lowp vec4 c3 = texture2D(inputImageTexture3, textureCoordinate3);\n     lowp vec4 outputColor3;\n     outputColor3.r = c3.r + outputColor2.r * outputColor2.a * (1.0 - c3.a);\n     outputColor3.g = c3.g + outputColor2.g * outputColor2.a * (1.0 - c3.a);\n     outputColor3.b = c3.b + outputColor2.b * outputColor2.a * (1.0 - c3.a);\n     outputColor3.a = c3.a + outputColor2.a * (1.0 - c3.a);\n     gl_FragColor = outputColor3 ;\n}");
    }

    public Bitmap A() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1280, 720, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(InputDeviceCompat.SOURCE_KEYBOARD);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public void B(x xVar, boolean z7, boolean z8) {
        float[] fArrB = b0.b(xVar, z7, z8);
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferOrder.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArrB);
        floatBufferAsFloatBuffer.flip();
        this.O = byteBufferOrder;
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferOrder2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(fArrB);
        floatBufferAsFloatBuffer2.flip();
        this.S = byteBufferOrder2;
    }

    @Override // a4.a
    public void i() {
        super.i();
        GLES20.glDeleteTextures(1, new int[]{this.N}, 0);
        this.N = -1;
        GLES20.glDeleteTextures(1, new int[]{this.R}, 0);
        this.R = -1;
        this.O.clear();
        this.S.clear();
    }

    @Override // a4.a
    protected void k() {
        GLES20.glEnableVertexAttribArray(this.L);
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.N);
        GLES20.glUniform1i(this.M, 3);
        this.O.position(0);
        GLES20.glVertexAttribPointer(this.L, 2, 5126, false, 0, (Buffer) this.O);
        GLES20.glEnableVertexAttribArray(this.P);
        GLES20.glActiveTexture(33988);
        GLES20.glBindTexture(3553, this.R);
        GLES20.glUniform1i(this.Q, 4);
        this.S.position(0);
        GLES20.glVertexAttribPointer(this.P, 2, 5126, false, 0, (Buffer) this.S);
    }

    @Override // a4.a
    public void l() {
        super.l();
        this.L = GLES20.glGetAttribLocation(g(), "inputTextureCoordinate2");
        this.M = GLES20.glGetUniformLocation(g(), "inputImageTexture2");
        GLES20.glEnableVertexAttribArray(this.L);
        this.P = GLES20.glGetAttribLocation(g(), "inputTextureCoordinate3");
        this.Q = GLES20.glGetUniformLocation(g(), "inputImageTexture3");
        GLES20.glEnableVertexAttribArray(this.P);
        if (this.f139r == null) {
            this.f139r = A();
        }
        if (this.f137p == null) {
            this.f137p = A();
        }
        v(this.f139r);
        w(this.f137p);
        this.U = A();
    }

    @Override // a4.a
    public void p() {
        super.p();
        t(new b());
    }

    @Override // a4.a
    public void v(Bitmap bitmap) {
        super.v(this.f139r);
        if (bitmap == null || !bitmap.isRecycled()) {
            this.f139r = bitmap;
            if (bitmap == null) {
                return;
            }
            t(new c(bitmap));
        }
    }

    @Override // a4.a
    public void w(Bitmap bitmap) {
        super.w(bitmap);
        if (bitmap == null || !bitmap.isRecycled()) {
            this.f137p = bitmap;
            if (bitmap == null) {
                return;
            }
            t(new a());
        }
    }

    public f(String str, String str2) {
        super(str, str2);
        this.N = -1;
        this.R = -1;
        this.T = 1;
        B(x.NORMAL, false, false);
    }
}
