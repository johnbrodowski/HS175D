package a4;

import android.opengl.GLES20;
import android.util.Log;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class d extends a {
    private static float[] P = {0.6f, 0.5f, 0.0f, 0.4f, 0.5f, 0.0f, 0.4f, -0.8f, 0.0f, 0.6f, -0.8f, 0.0f};
    public static final float[] Q = {0.6f, 0.5f, 0.0f, 0.4f, 0.5f, 0.0f, 0.4f, -0.8f, 0.0f, 0.6f, -0.8f, 0.0f};
    public static final float[] R = {-1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, -1.0f, 0.0f};
    static short[] S = {0, 1, 2, 2, 3, 0};
    private final int L;
    private ByteBuffer M;
    private FloatBuffer N;
    private ShortBuffer O;

    public d(String str, float[] fArr) {
        super("attribute vec4 position;attribute vec4 inputTextureCoordinate;\nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;void main() {gl_Position = textureTransform*position;textureCoordinate = inputTextureCoordinate.xy;}", str);
        this.L = 12;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        this.M = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = this.M.asFloatBuffer();
        this.N = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(S.length * 2);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect2.asShortBuffer();
        this.O = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.put(S);
    }

    public void A(boolean z7) {
        GLES20.glUseProgram(this.f125d);
        this.N.position(0);
        this.O.position(0);
        GLES20.glViewport(0, 0, this.f128g, this.f129h);
        float[] fArr = (float[]) this.f143v.clone();
        if (z7) {
            fArr = (float[]) this.f144w.clone();
        }
        GLES20.glUniformMatrix4fv(this.f146y, 1, false, fArr, 0);
        GLES20.glEnableVertexAttribArray(this.f126e);
        GLES20.glVertexAttribPointer(this.f126e, 3, 5126, false, 12, (Buffer) this.N);
        GLES20.glLineWidth(6.0f);
        GLES20.glDrawElements(3, S.length, 5123, this.O);
        GLES20.glDisableVertexAttribArray(this.f126e);
    }

    public void B(float[] fArr) {
        Log.e("GPUImageSquareFilter", "GPUImageSquareFilter " + this.N.capacity() + " " + fArr.length);
        this.N.clear();
        this.N.put(fArr);
    }

    @Override // a4.a
    public void l() {
        super.l();
    }

    @Override // a4.a
    public void m() {
        super.m();
    }
}
