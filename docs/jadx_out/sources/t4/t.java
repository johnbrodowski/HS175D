package t4;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static int a(String str, String str2) {
        int[] iArr = new int[1];
        int iB = b(str, 35633);
        if (iB == 0) {
            Log.d("Load Program", "Vertex Shader Failed");
            return 0;
        }
        int iB2 = b(str2, 35632);
        if (iB2 == 0) {
            Log.d("Load Program", "Fragment Shader Failed");
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iB);
        GLES20.glAttachShader(iGlCreateProgram, iB2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            Log.d("Load Program", "Linking Failed");
            return 0;
        }
        GLES20.glDeleteShader(iB);
        GLES20.glDeleteShader(iB2);
        return iGlCreateProgram;
    }

    public static int b(String str, int i7) {
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i7);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.d("Load Shader Failed", "Compilation\n" + GLES20.glGetShaderInfoLog(iGlCreateShader));
        return 0;
    }

    public static int c(Bitmap bitmap, int i7, boolean z7) {
        int[] iArr = new int[1];
        if (i7 == -1) {
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            GLES20.glBindTexture(3553, i7);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            iArr[0] = i7;
        }
        if (z7) {
            bitmap.recycle();
        }
        return iArr[0];
    }

    public static com.hy.syma.model.f d(int i7, int i8, com.hy.syma.model.f fVar) {
        if (!fVar.i()) {
            GLES20.glGenTextures(1, fVar.g(), 0);
            GLES20.glBindTexture(3553, fVar.g()[0]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexImage2D(3553, 0, 6409, i7, i8, 0, 6409, 5121, null);
            GLES20.glBindTexture(3553, 0);
            GLES20.glGenTextures(1, fVar.c(), 0);
            GLES20.glBindTexture(3553, fVar.c()[0]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            int i9 = i7 / 2;
            int i10 = i8 / 2;
            GLES20.glTexImage2D(3553, 0, 6409, i9, i10, 0, 6409, 5121, null);
            GLES20.glBindTexture(3553, 0);
            GLES20.glGenTextures(1, fVar.e(), 0);
            GLES20.glBindTexture(3553, fVar.e()[0]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexImage2D(3553, 0, 6409, i9, i10, 0, 6409, 5121, null);
            GLES20.glBindTexture(3553, 0);
            fVar.m(true);
        }
        fVar.n(true);
        GLES20.glBindTexture(3553, fVar.g()[0]);
        GLES20.glTexImage2D(3553, 0, 6409, i7, i8, 0, 6409, 5121, fVar.f());
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(3553, fVar.c()[0]);
        int i11 = i7 / 2;
        int i12 = i8 / 2;
        GLES20.glTexImage2D(3553, 0, 6409, i11, i12, 0, 6409, 5121, fVar.b());
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(3553, fVar.e()[0]);
        GLES20.glTexImage2D(3553, 0, 6409, i11, i12, 0, 6409, 5121, fVar.d());
        GLES20.glBindTexture(3553, 0);
        return fVar;
    }
}
