package com.lgGlView;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class lgRectangle {
    private static final String LG_FRAGMENT_SHADER = "precision highp float;\nuniform int TextureMode;\n// 1.Bitmap\nuniform sampler2D TextureBitmap;\n// 2.YUV\nuniform sampler2D TextureY;\nuniform sampler2D TextureU;\nuniform sampler2D TextureV;\n// 3.RGB\nuniform sampler2D TextureRGB;\nvarying vec2 v_texCoord;\nvoid main() {\n    highp vec4 pixelColor = vec4(0.0,0.0,0.0,1.0);\n    if(TextureMode == 1){\n        pixelColor = texture2D(TextureBitmap, v_texCoord);\n    }else if(TextureMode == 2){\n        highp vec3 Yuv;\n        Yuv.x = texture2D(TextureY, v_texCoord).r;\n        Yuv.y = texture2D(TextureU, v_texCoord).r-0.5;\n        Yuv.z = texture2D(TextureV, v_texCoord).r-0.5;\n        highp vec3 Rgb = mat3(    1.0,      1.0,     1.0,\n                                  0.0, -0.39465, 2.03211,\n                              1.13983, -0.58080,     0.0) * Yuv;\n        pixelColor = vec4(Rgb, 1.0);\n    }\n    if(v_texCoord.x > 1.0 || v_texCoord.x < 0.0 || v_texCoord.y > 1.0 || v_texCoord.y < 0.0){\n        pixelColor = vec4(0.0,0.0,0.0,1.0);\n    }\n    gl_FragColor = pixelColor;\n}\n";
    private static final String LG_VERTEX_SHADER = "precision highp float;\nuniform float Rotate;\nuniform float Roll;\nuniform vec2 Scale;\nuniform vec2 ImgSize;\nuniform vec3 Move;\nuniform int ScaleFit;\nattribute vec3 aPosition;\nattribute vec2 aTexCoord;\nvarying vec2 v_texCoord;\nvoid main() {\n    highp mat4 MoveM4   = mat4(1.0,0.0,0.0,Move.x*2.0,  0.0,1.0,0.0,Move.y*2.0,  0.0,0.0,1.0,Move.z,  0.0,0.0,0.0,1.0);\n    highp mat4 ScaleMat = mat4(Scale.x, 0.0, 0.0, 0.0, 0.0, Scale.y, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0);\n    highp mat4 RollM4   = mat4(cos(Roll), -sin(Roll), 0.0, 0.0, sin(Roll), cos(Roll), 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0);\n    gl_Position = vec4(aPosition,1) * ScaleMat * MoveM4 * RollM4;\n    highp float lsin = sin(Rotate);\n    highp float lcos = cos(Rotate);\n    vec2 st = aTexCoord;\n    highp float u = (aTexCoord.x-0.5)*2.0;\n    highp float v = (aTexCoord.y-0.5)*2.0;\n    highp float sx = u*lcos+v*lsin;\n    highp float sy = -u*lsin+v*lcos;\n    st.x = (sx + 1.0) / (1.0*2.0);\n    st.y = (1.0 - sy) / (1.0*2.0);\n    v_texCoord = st;\n}\n";
    private static final String TAG = "lgRectangle";
    private int TextureRGB;
    private int TextureUId;
    private int TextureVId;
    private int TextureYId;
    private int vCount;
    public float SclMax = 1.5f;
    public float SclMin = 1.0f;
    public int Mirror = 0;
    public int ScaleFit = 0;
    private double Rotate = 0.0d;
    public double Roll = 0.0d;
    public float Mx = 0.0f;
    public float My = 0.0f;
    public float MoveX = 0.0f;
    public float MoveY = 0.0f;
    private float OfstDx = 0.0f;
    private float OfstDy = 0.0f;
    public float lgScale = 1.0f;
    public float lgScaleX = 1.0f;
    public float lgScaleY = 1.0f;
    private float ImgSizeW = 0.0f;
    private float ImgSizeH = 0.0f;
    private float ViewSizeW = 0.0f;
    private float ViewSizeH = 0.0f;
    public boolean DefShow = true;
    private FloatBuffer mVertexBuf = null;
    private FloatBuffer mColorBuf = null;
    private int mProgram = 0;
    private int GpuaPosition = -1;
    private int GpuaTexCoord = -1;
    private int GpuFsMode = -1;
    private int GpuFsTextureY = -1;
    private int GpuFsTextureU = -1;
    private int GpuFsTextureV = -1;
    private int GpuVsRotate = -1;
    private int GpuVsRoll = -1;
    private int GpuVsScale = -1;
    private int GpuVsImgSize = -1;
    private int GpuVsScaleFit = -1;
    private int GpuVsMoveAxes = -1;
    private float mscl = 0.0f;
    private int drawSelfMode = -1;
    private int mMirror = 0;

    public lgRectangle(Context context) {
        this.TextureYId = -1;
        this.TextureUId = -1;
        this.TextureVId = -1;
        this.TextureRGB = -1;
        this.vCount = 0;
        this.vCount = lgCreatMap();
        if (initShader(context) != 0) {
            return;
        }
        this.TextureRGB = createTexture();
        this.TextureYId = createTexture();
        this.TextureUId = createTexture();
        this.TextureVId = createTexture();
        GLES20.glEnable(3553);
    }

    public static void checkGlError(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        Log.e("ES20_ERROR", str + ": glError:" + iGlGetError + "->" + GLES20.glGetString(iGlGetError));
        throw new RuntimeException(str + ": glError " + iGlGetError + " " + GLES20.glGetString(iGlGetError));
    }

    public static int createProgram(String str, String str2) {
        int iLoadShader;
        int iLoadShader2 = loadShader(35633, str);
        if (iLoadShader2 == 0 || (iLoadShader = loadShader(35632, str2)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Log.e("ES20_ERROR", "Could not link program: ");
                Log.e("ES20_ERROR", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                GLES20.glDeleteProgram(iGlCreateProgram);
                return 0;
            }
        }
        return iGlCreateProgram;
    }

    public static SurfaceTexture createSurfaceTexture(int i7, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(i7);
        surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener);
        return surfaceTexture;
    }

    public static int createTexture() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    public static void destroySurfaceTexture(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            surfaceTexture.release();
        }
    }

    public static void destroyTexture(int i7) {
        if (i7 < 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{i7}, 0);
    }

    private static double getRadiansWithDegrees(double d8) {
        return (d8 / 180.0d) * 3.141592653589793d;
    }

    private int initShader(Context context) {
        String strLoadFromAssetsFile;
        String strLoadFromAssetsFile2;
        if (context != null) {
            strLoadFromAssetsFile = loadFromAssetsFile("vertex.c", context.getResources());
            strLoadFromAssetsFile2 = loadFromAssetsFile("fragment.c", context.getResources());
        } else {
            strLoadFromAssetsFile = LG_VERTEX_SHADER;
            strLoadFromAssetsFile2 = LG_FRAGMENT_SHADER;
        }
        int iCreateProgram = createProgram(strLoadFromAssetsFile, strLoadFromAssetsFile2);
        this.mProgram = iCreateProgram;
        if (iCreateProgram == 0) {
            return -1;
        }
        this.GpuaPosition = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
        this.GpuaTexCoord = GLES20.glGetAttribLocation(this.mProgram, "aTexCoord");
        this.GpuFsMode = GLES20.glGetUniformLocation(this.mProgram, "TextureMode");
        this.GpuFsTextureY = GLES20.glGetUniformLocation(this.mProgram, "TextureY");
        this.GpuFsTextureU = GLES20.glGetUniformLocation(this.mProgram, "TextureU");
        this.GpuFsTextureV = GLES20.glGetUniformLocation(this.mProgram, "TextureV");
        this.GpuVsRotate = GLES20.glGetUniformLocation(this.mProgram, "Rotate");
        this.GpuVsRoll = GLES20.glGetUniformLocation(this.mProgram, "Roll");
        this.GpuVsScale = GLES20.glGetUniformLocation(this.mProgram, "Scale");
        this.GpuVsImgSize = GLES20.glGetUniformLocation(this.mProgram, "ImgSize");
        this.GpuVsScaleFit = GLES20.glGetUniformLocation(this.mProgram, "ScaleFit");
        this.GpuVsMoveAxes = GLES20.glGetUniformLocation(this.mProgram, "Move");
        return 0;
    }

    private int lgCreatMap() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(48);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        this.mVertexBuf = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f});
        this.mVertexBuf.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        this.mColorBuf = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f});
        this.mColorBuf.position(0);
        return 4;
    }

    public static String loadFromAssetsFile(String str, Resources resources) {
        InputStream inputStreamOpen;
        ByteArrayOutputStream byteArrayOutputStream;
        String str2 = null;
        try {
            inputStreamOpen = resources.getAssets().open(str);
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e8) {
            e = e8;
        }
        while (true) {
            int i7 = inputStreamOpen.read();
            if (i7 != -1) {
                byteArrayOutputStream.write(i7);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                inputStreamOpen.close();
                String str3 = new String(byteArray, "UTF-8");
                try {
                    return str3.replaceAll("\\r\\n", "\n");
                } catch (Exception e9) {
                    str2 = str3;
                    e = e9;
                }
            }
            e.printStackTrace();
            return str2;
        }
    }

    private static int loadShader(int i7, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i7);
        if (iGlCreateShader == 0) {
            return iGlCreateShader;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("ES20_ERROR", "Could not compile shader " + i7 + ":");
        Log.e("ES20_ERROR", GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    private void setColorBuf(int i7) {
        int i8 = this.mMirror;
        if (i8 == i7) {
            return;
        }
        switch (i7) {
            case 0:
            case 1:
            case 2:
            case 3:
                this.mMirror = i7;
                break;
            case 4:
                this.mMirror = i8 ^ 1;
                break;
            case 5:
                this.mMirror = i8 ^ 2;
                break;
            case 6:
                this.mMirror = i8 ^ 3;
                break;
            default:
                return;
        }
        float[][] fArr = {new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f}, new float[]{1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f}, new float[]{1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}};
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr[this.mMirror & 3].length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        this.mColorBuf = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr[this.mMirror & 3]);
        this.mColorBuf.position(0);
        Log.i(TAG, "setColorBuf: " + (this.mMirror & 3));
    }

    private void setTexture(Buffer buffer, Buffer buffer2, Buffer buffer3, int i7, int i8) {
        buffer.flip();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.TextureYId);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6409, i7, i8, 0, 6409, 5121, buffer);
        GLES20.glUniform1i(this.GpuFsTextureY, 0);
        buffer2.flip();
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.TextureUId);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        int i9 = i7 / 2;
        int i10 = i8 / 2;
        GLES20.glTexImage2D(3553, 0, 6409, i9, i10, 0, 6409, 5121, buffer2);
        GLES20.glUniform1i(this.GpuFsTextureU, 1);
        buffer3.flip();
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.TextureVId);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6409, i9, i10, 0, 6409, 5121, buffer3);
        GLES20.glUniform1i(this.GpuFsTextureV, 2);
    }

    public void ViewSizeChanged(int i7, int i8) {
        this.ViewSizeW = i7 * 1.0f;
        this.ViewSizeH = i8 * 1.0f;
    }

    public void destroy() {
        synchronized (this) {
            try {
                int i7 = this.mProgram;
                if (i7 != 0) {
                    GLES20.glDeleteProgram(i7);
                    this.mProgram = 0;
                }
                int i8 = this.TextureYId;
                if (i8 >= 0) {
                    destroyTexture(i8);
                    this.TextureYId = -1;
                }
                int i9 = this.TextureUId;
                if (i9 >= 0) {
                    destroyTexture(i9);
                    this.TextureUId = -1;
                }
                int i10 = this.TextureVId;
                if (i10 >= 0) {
                    destroyTexture(i10);
                    this.TextureVId = -1;
                }
                int i11 = this.TextureRGB;
                if (i11 >= 0) {
                    destroyTexture(i11);
                    this.TextureRGB = -1;
                }
                FloatBuffer floatBuffer = this.mVertexBuf;
                if (floatBuffer != null) {
                    floatBuffer.clear();
                    this.mVertexBuf = null;
                }
                FloatBuffer floatBuffer2 = this.mColorBuf;
                if (floatBuffer2 != null) {
                    floatBuffer2.clear();
                    this.mColorBuf = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int drawSelf(Buffer buffer, Buffer buffer2, Buffer buffer3, int i7, int i8) {
        synchronized (this) {
            try {
                if (this.mProgram != 0 && buffer != null && buffer2 != null && buffer3 != null && i7 >= 1 && i8 >= 1) {
                    this.ImgSizeW = i7;
                    this.ImgSizeH = i8;
                    Log.d(TAG, "drawSelf11111111: " + this.ScaleFit);
                    setScaleAspectFit(this.ScaleFit);
                    GLES20.glUseProgram(this.mProgram);
                    GLES20.glUniform1f(this.GpuVsRotate, (float) getRadiansWithDegrees(this.Rotate));
                    GLES20.glUniform1f(this.GpuVsRoll, (float) getRadiansWithDegrees(this.Roll));
                    this.drawSelfMode = 2;
                    GLES20.glUniform1i(this.GpuFsMode, 2);
                    GLES20.glUniform2f(this.GpuVsScale, this.lgScaleX, this.lgScaleY);
                    GLES20.glUniform1i(this.GpuVsScaleFit, this.ScaleFit);
                    GLES20.glUniform2f(this.GpuVsImgSize, this.ImgSizeW, this.ImgSizeH);
                    GLES20.glUniform3f(this.GpuVsMoveAxes, this.MoveX, this.MoveY, 0.0f);
                    setColorBuf(this.Mirror);
                    GLES20.glVertexAttribPointer(this.GpuaPosition, 3, 5126, false, 12, (Buffer) this.mVertexBuf);
                    GLES20.glVertexAttribPointer(this.GpuaTexCoord, 2, 5126, false, 8, (Buffer) this.mColorBuf);
                    GLES20.glEnableVertexAttribArray(this.GpuaPosition);
                    GLES20.glEnableVertexAttribArray(this.GpuaTexCoord);
                    setTexture(buffer, buffer2, buffer3, i7, i8);
                    GLES20.glDrawArrays(5, 0, this.vCount);
                    GLES20.glDisableVertexAttribArray(this.GpuaPosition);
                    GLES20.glDisableVertexAttribArray(this.GpuaTexCoord);
                    GLES20.glUseProgram(0);
                    return 0;
                }
                return -1;
            } finally {
            }
        }
    }

    public int getDrawSelfMode() {
        return this.drawSelfMode;
    }

    public float getImgH() {
        return this.ImgSizeH;
    }

    public float getImgW() {
        return this.ImgSizeW;
    }

    public float getMoveX() {
        return this.MoveX;
    }

    public float getMoveY() {
        return this.MoveY;
    }

    public float getOftDX() {
        return this.OfstDx;
    }

    public float getOftDY() {
        return this.OfstDy;
    }

    public float getSclX() {
        return this.lgScaleX;
    }

    public float getSclY() {
        return this.lgScaleY;
    }

    public void setScaleAspectFit(int i7) {
        Log.d(TAG, "setScaleAspectFit: " + this.ScaleFit);
        this.mscl = this.lgScale;
        if (i7 == 0) {
            this.lgScaleX = 1.0f;
            this.lgScaleY = 1.0f;
            return;
        }
        if (i7 == 1) {
            float f7 = this.ImgSizeW;
            if (f7 > 0.0f) {
                float f8 = this.ImgSizeH;
                if (f8 > 0.0f) {
                    float f9 = this.ViewSizeW;
                    if (f9 > 0.0f) {
                        float f10 = this.ViewSizeH;
                        if (f10 > 0.0f) {
                            if (f8 / f7 < f10 / f9) {
                                this.lgScaleX = 1.0f;
                                float f11 = f9 / f10;
                                this.lgScaleY = f11;
                                if (f8 / f7 > 1.0f) {
                                    this.lgScaleY = f11 * (f8 / f7);
                                    this.lgScaleX = 1.0f * (f8 / f7);
                                    return;
                                }
                                return;
                            }
                            float f12 = f10 / f9;
                            this.lgScaleX = f12;
                            this.lgScaleY = 1.0f;
                            if (f8 / f7 < 1.0f) {
                                this.lgScaleY = 1.0f / (f8 / f7);
                                this.lgScaleX = f12 / (f8 / f7);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.ScaleFit == 2) {
            if (this.DefShow) {
                this.DefShow = false;
                float f13 = this.ViewSizeW;
                float f14 = this.ViewSizeH;
                float f15 = f13 / ((f14 / this.ImgSizeH) * this.ImgSizeW);
                this.lgScale = f15;
                if (f13 == 2048.0f && f14 == 1536.0f) {
                    this.SclMin = 1.0f;
                } else {
                    this.SclMin = f15;
                }
                Log.d(TAG, "setScaleAspectFit: ViewSizeW:" + this.ViewSizeW + "  ViewSizeH:" + this.ViewSizeH + "   ImgSizeH:" + this.ImgSizeH + "  ImgSizeW:" + this.ImgSizeW);
            }
            float f16 = this.lgScale;
            if (f16 <= 1.0f) {
                f16 = 1.0f;
            } else {
                float f17 = this.SclMax;
                if (f16 >= f17) {
                    f16 = f17;
                }
            }
            this.lgScale = f16;
            double d8 = this.Roll;
            if (d8 % 180.0d == 0.0d) {
                this.lgScaleY = f16 * 1.0f;
                this.lgScaleX = (((this.ImgSizeW / this.ImgSizeH) * this.ViewSizeH) / this.ViewSizeW) * f16;
            } else {
                this.lgScaleY = (((this.ImgSizeH / this.ImgSizeW) * this.ViewSizeH) / this.ViewSizeW) * f16;
                this.lgScaleX = f16 * 1.0f;
            }
            float f18 = this.lgScaleX;
            float f19 = f18 >= 1.0f ? (f18 - 1.0f) / 2.0f : 0.0f;
            float f20 = this.lgScaleY;
            float f21 = f20 >= 1.0f ? (f20 - 1.0f) / 2.0f : 0.0f;
            int i8 = (int) (d8 % 360.0d);
            if (i8 == 0) {
                this.OfstDx = f19;
                this.OfstDy = f21;
            } else if (i8 == 90) {
                this.OfstDx = f21;
                this.OfstDy = f19;
            } else if (i8 == 180) {
                this.OfstDx = f19;
                this.OfstDy = f21;
            } else if (i8 == 270) {
                this.OfstDx = f21;
                this.OfstDy = f19;
            }
            float f22 = this.Mx;
            float f23 = this.My;
            float f24 = this.OfstDx;
            if (f22 >= f24) {
                f22 = f24;
            } else if (f22 <= (-f24)) {
                f22 = -f24;
            }
            float f25 = this.OfstDy;
            if (f23 >= f25) {
                f23 = f25;
            } else if (f23 <= (-f25)) {
                f23 = -f25;
            }
            this.Mx = f22;
            this.My = f23;
            int i9 = (int) (d8 % 360.0d);
            if (i9 == 0) {
                this.MoveX = f22;
                this.MoveY = f23;
                return;
            }
            if (i9 == 90) {
                this.MoveX = f23;
                this.MoveY = -f22;
            } else if (i9 == 180) {
                this.MoveX = -f22;
                this.MoveY = -f23;
            } else {
                if (i9 != 270) {
                    return;
                }
                this.MoveX = -f23;
                this.MoveY = f22;
            }
        }
    }

    private void setTexture(Bitmap bitmap, int i7) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i7);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
    }

    public int drawSelf(Bitmap bitmap) {
        synchronized (this) {
            try {
                if (this.mProgram != 0 && bitmap != null) {
                    this.ImgSizeW = bitmap.getWidth();
                    this.ImgSizeH = bitmap.getHeight();
                    setScaleAspectFit(this.ScaleFit);
                    GLES20.glUseProgram(this.mProgram);
                    GLES20.glUniform1f(this.GpuVsRotate, (float) getRadiansWithDegrees(this.Rotate));
                    GLES20.glUniform1f(this.GpuVsRoll, (float) getRadiansWithDegrees(this.Roll));
                    this.drawSelfMode = 1;
                    GLES20.glUniform1i(this.GpuFsMode, 1);
                    GLES20.glUniform2f(this.GpuVsScale, this.lgScaleX, this.lgScaleY);
                    GLES20.glUniform1i(this.GpuVsScaleFit, this.ScaleFit);
                    GLES20.glUniform2f(this.GpuVsImgSize, this.ImgSizeW, this.ImgSizeH);
                    GLES20.glUniform3f(this.GpuVsMoveAxes, this.MoveX, this.MoveY, 0.0f);
                    setColorBuf(this.Mirror);
                    GLES20.glVertexAttribPointer(this.GpuaPosition, 3, 5126, false, 12, (Buffer) this.mVertexBuf);
                    GLES20.glVertexAttribPointer(this.GpuaTexCoord, 2, 5126, false, 8, (Buffer) this.mColorBuf);
                    GLES20.glEnableVertexAttribArray(this.GpuaPosition);
                    GLES20.glEnableVertexAttribArray(this.GpuaTexCoord);
                    setTexture(bitmap, this.TextureRGB);
                    GLES20.glDrawArrays(5, 0, this.vCount);
                    GLES20.glDisableVertexAttribArray(this.GpuaPosition);
                    GLES20.glDisableVertexAttribArray(this.GpuaTexCoord);
                    GLES20.glUseProgram(0);
                    return 0;
                }
                return -1;
            } finally {
            }
        }
    }

    public int drawSelf(int i7) {
        if (this.mProgram == 0 || i7 < 0) {
            return -1;
        }
        setScaleAspectFit(this.ScaleFit);
        GLES20.glUseProgram(this.mProgram);
        GLES20.glUniform1f(this.GpuVsRotate, (float) getRadiansWithDegrees(this.Rotate));
        GLES20.glUniform1f(this.GpuVsRoll, (float) getRadiansWithDegrees(this.Roll));
        this.drawSelfMode = 3;
        GLES20.glUniform1i(this.GpuFsMode, 3);
        GLES20.glUniform2f(this.GpuVsScale, this.lgScaleX, this.lgScaleY);
        GLES20.glUniform1i(this.GpuVsScaleFit, this.ScaleFit);
        GLES20.glUniform2f(this.GpuVsImgSize, this.ImgSizeW, this.ImgSizeH);
        GLES20.glUniform3f(this.GpuVsMoveAxes, this.MoveX, this.MoveY, 0.0f);
        setColorBuf(this.Mirror);
        GLES20.glVertexAttribPointer(this.GpuaPosition, 3, 5126, false, 12, (Buffer) this.mVertexBuf);
        GLES20.glVertexAttribPointer(this.GpuaTexCoord, 2, 5126, false, 8, (Buffer) this.mColorBuf);
        GLES20.glEnableVertexAttribArray(this.GpuaPosition);
        GLES20.glEnableVertexAttribArray(this.GpuaTexCoord);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i7);
        GLES20.glDrawArrays(5, 0, this.vCount);
        GLES20.glDisableVertexAttribArray(this.GpuaPosition);
        GLES20.glDisableVertexAttribArray(this.GpuaTexCoord);
        GLES20.glUseProgram(0);
        return 0;
    }
}
