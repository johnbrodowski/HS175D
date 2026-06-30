package k;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class h implements n.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f8661a = new int[1];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f8662b = new int[1];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f8663c = new int[1];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f8664d = new byte[512];

    @Override // n.e
    public int A(int i7, String str) {
        return GLES20.glGetUniformLocation(i7, str);
    }

    @Override // n.e
    public void B(boolean z7) {
        GLES20.glDepthMask(z7);
    }

    @Override // n.e
    public void C(int i7, IntBuffer intBuffer) {
        GLES20.glGetIntegerv(i7, intBuffer);
    }

    @Override // n.e
    public void D(int i7) {
        GLES20.glDeleteShader(i7);
    }

    @Override // n.e
    public void E(int i7, int i8) {
        GLES20.glAttachShader(i7, i8);
    }

    @Override // n.e
    public String F(int i7) {
        return GLES20.glGetShaderInfoLog(i7);
    }

    @Override // n.e
    public void G(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, Buffer buffer) {
        GLES20.glTexImage2D(i7, i8, i9, i10, i11, i12, i13, i14, buffer);
    }

    @Override // n.e
    public void H(int i7) {
        GLES20.glDisable(i7);
    }

    @Override // n.e
    public int I(int i7, String str) {
        return GLES20.glGetAttribLocation(i7, str);
    }

    @Override // n.e
    public String J(int i7, int i8, IntBuffer intBuffer, Buffer buffer) {
        this.f8661a[0] = 0;
        this.f8662b[0] = intBuffer.get(0);
        this.f8663c[0] = ((IntBuffer) buffer).get(0);
        byte[] bArr = this.f8664d;
        GLES20.glGetActiveUniform(i7, i8, bArr.length, this.f8661a, 0, this.f8662b, 0, this.f8663c, 0, bArr, 0);
        return new String(this.f8664d, 0, this.f8661a[0]);
    }

    @Override // n.e
    public void K(int i7) {
        int[] iArr = this.f8661a;
        iArr[0] = i7;
        GLES20.glDeleteTextures(1, iArr, 0);
    }

    @Override // n.e
    public int L() {
        return GLES20.glCreateProgram();
    }

    @Override // n.e
    public void M(int i7) {
        GLES20.glClear(i7);
    }

    @Override // n.e
    public void N(int i7, int i8) {
        GLES20.glBindBuffer(i7, i8);
    }

    @Override // n.e
    public void O(int i7, int i8) {
        GLES20.glPixelStorei(i7, i8);
    }

    @Override // n.e
    public int P(int i7) {
        return GLES20.glCreateShader(i7);
    }

    @Override // n.e
    public void a(int i7) {
        GLES20.glGenerateMipmap(i7);
    }

    @Override // n.e
    public void b(int i7) {
        GLES20.glLinkProgram(i7);
    }

    @Override // n.e
    public void c(int i7, int i8, int i9) {
        GLES20.glTexParameteri(i7, i8, i9);
    }

    @Override // n.e
    public void d(float f7, float f8, float f9, float f10) {
        GLES20.glClearColor(f7, f8, f9, f10);
    }

    @Override // n.e
    public void e(int i7) {
        GLES20.glEnable(i7);
    }

    @Override // n.e
    public void f(int i7, int i8) {
        GLES20.glBlendFunc(i7, i8);
    }

    @Override // n.e
    public void g(int i7, int i8, IntBuffer intBuffer) {
        GLES20.glGetProgramiv(i7, i8, intBuffer);
    }

    @Override // n.e
    public void h(int i7, int i8, int i9, int i10, int i11, int i12, int i13, Buffer buffer) {
        GLES20.glCompressedTexImage2D(i7, i8, i9, i10, i11, i12, i13, buffer);
    }

    @Override // n.e
    public void i(int i7, int i8) {
        GLES20.glBindTexture(i7, i8);
    }

    @Override // n.e
    public void j(int i7) {
        GLES20.glDeleteProgram(i7);
    }

    @Override // n.e
    public void k(int i7, int i8, IntBuffer intBuffer) {
        GLES20.glGetShaderiv(i7, i8, intBuffer);
    }

    @Override // n.e
    public void l(int i7, FloatBuffer floatBuffer) {
        GLES20.glGetFloatv(i7, floatBuffer);
    }

    @Override // n.e
    public void m(int i7, String str) {
        GLES20.glShaderSource(i7, str);
    }

    @Override // n.e
    public String n(int i7, int i8, IntBuffer intBuffer, Buffer buffer) {
        this.f8661a[0] = 0;
        this.f8662b[0] = intBuffer.get(0);
        this.f8663c[0] = ((IntBuffer) buffer).get(0);
        byte[] bArr = this.f8664d;
        GLES20.glGetActiveAttrib(i7, i8, bArr.length, this.f8661a, 0, this.f8662b, 0, this.f8663c, 0, bArr, 0);
        return new String(this.f8664d, 0, this.f8661a[0]);
    }

    @Override // n.e
    public void o(int i7) {
        GLES20.glActiveTexture(i7);
    }

    @Override // n.e
    public void p(int i7) {
        GLES20.glCompileShader(i7);
    }

    @Override // n.e
    public int q() {
        GLES20.glGenBuffers(1, this.f8661a, 0);
        return this.f8661a[0];
    }

    @Override // n.e
    public int r() {
        GLES20.glGenTextures(1, this.f8661a, 0);
        return this.f8661a[0];
    }

    @Override // n.e
    public String s(int i7) {
        return GLES20.glGetString(i7);
    }

    @Override // n.e
    public void t(int i7) {
        int[] iArr = this.f8661a;
        iArr[0] = i7;
        GLES20.glDeleteBuffers(1, iArr, 0);
    }

    @Override // n.e
    public void v(int i7, int i8, int i9, int i10) {
        GLES20.glViewport(i7, i8, i9, i10);
    }

    @Override // n.e
    public void w(int i7, int i8, float f7) {
        GLES20.glTexParameterf(i7, i8, f7);
    }

    @Override // n.e
    public void x(int i7) {
        GLES20.glUseProgram(i7);
    }

    @Override // n.e
    public String y(int i7) {
        return GLES20.glGetProgramInfoLog(i7);
    }
}
