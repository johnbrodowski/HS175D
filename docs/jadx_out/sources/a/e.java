package a;

import android.opengl.GLES20;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f14a = {-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    public static int a() {
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        GLES20.glBindBuffer(34962, iArr[0]);
        float[] fArr = f14a;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr).position(0);
        GLES20.glBufferData(34962, fArr.length * 4, floatBufferAsFloatBuffer, 35044);
        return iArr[0];
    }

    public static int b(String str) {
        int iD = d(35633, "uniform mat4 uMVPMatrix;\nattribute vec2 aPosition;\nattribute vec2 aTexCoord;\nvarying vec2 vTexCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * vec4(aPosition, 0.0, 1.0);\n    vTexCoord = aTexCoord;\n}");
        int iD2 = d(35632, str);
        if (iD == 0 || iD2 == 0) {
            Log.e("ShaderUtils", "Shader compilation failed");
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iD);
        GLES20.glAttachShader(iGlCreateProgram, iD2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        Log.e("ShaderUtils", "Program link error: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public static void c(int i7, int i8, int i9, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        byteBuffer.position(0);
        e(i7, byteBuffer, i10, i11, 6409, i16);
        byteBuffer2.position(0);
        e(i8, byteBuffer2, i12, i13, 6409, i16);
        byteBuffer3.position(0);
        e(i9, byteBuffer3, i14, i15, 6409, i16);
    }

    private static int d(int i7, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i7);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("ShaderUtils", "Shader compile error: " + GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    private static void e(int i7, ByteBuffer byteBuffer, int i8, int i9, int i10, int i11) {
        GLES20.glBindTexture(3553, i7);
        GLES20.glTexImage2D(3553, 0, i10, i8, i9, 0, i10, 5121, byteBuffer);
        float f7 = i11;
        GLES20.glTexParameterf(3553, 10241, f7);
        GLES20.glTexParameterf(3553, 10240, f7);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }
}
