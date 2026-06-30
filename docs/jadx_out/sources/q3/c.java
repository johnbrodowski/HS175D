package q3;

import a4.d;
import a4.e;
import android.content.Context;
import android.graphics.Point;
import android.opengl.GLES20;
import android.util.Log;
import com.hy.syma.arBase.SurfaceViewAPI18;
import com.hy.syma.helper.h;
import com.hy.syma.model.f;
import com.hy.syma.model.j;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import p3.k;
import t4.b0;
import t4.e0;
import t4.t;

/* JADX INFO: loaded from: classes.dex */
public class c extends Thread {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final float[] f10309a0 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final float[] f10310b0 = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final float[] f10311c0 = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private Context B;
    private int C;
    private int D;
    private int E;
    private int F;
    private e0 G;
    private f H;
    private a4.a J;
    private a4.c K;
    private List L;
    private List M;
    private List N;
    private List O;
    private boolean P;
    private a4.b Q;
    private WeakReference R;
    private boolean S;
    private long W;
    private h Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f10312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10315d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x3.b f10319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.hy.syma.arBase.a f10320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f10323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10324m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f10325n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f10326o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FloatBuffer f10327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private FloatBuffer f10328q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FloatBuffer f10329r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float[] f10330s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FloatBuffer f10331t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private FloatBuffer f10332u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f10333v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f10334w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10318g = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f10335x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f10336y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f10337z = 0;
    private float A = 0.0f;
    private f I = new f();
    private int T = 0;
    private boolean U = false;
    private LinkedBlockingQueue V = new LinkedBlockingQueue();
    private int X = 25;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10316e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayBlockingQueue f10317f = new ArrayBlockingQueue(100);

    public c(Context context, k kVar, WeakReference weakReference) {
        this.f10312a = kVar;
        this.R = weakReference;
        this.B = context;
        float[] fArr = f10309a0;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f10327p = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        float[] fArr2 = b0.f10896a;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f10328q = floatBufferAsFloatBuffer2;
        float[] fArr3 = f10310b0;
        floatBufferAsFloatBuffer2.put(fArr3).position(0);
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f10329r = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.put(f10311c0).position(0);
        FloatBuffer floatBufferAsFloatBuffer4 = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f10331t = floatBufferAsFloatBuffer4;
        floatBufferAsFloatBuffer4.put(fArr).position(0);
        FloatBuffer floatBufferAsFloatBuffer5 = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f10332u = floatBufferAsFloatBuffer5;
        floatBufferAsFloatBuffer5.put(fArr3).position(0);
        e0 e0Var = new e0();
        this.G = e0Var;
        e0Var.e();
        this.G.c(-1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 10.0f);
        this.G.g(0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        this.G.d(90.0f, 1.7777778f, 1.0f, 100.0f);
        this.G.f(1.7777778f, 1.0f, 1.0f);
        this.f10330s = this.G.b();
        this.G.a();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.H = new f();
        this.O = new ArrayList();
        this.S = false;
    }

    private void G(int[] iArr) {
        int length = iArr.length / 4;
        if (this.f10334w.size() > length) {
            for (int i7 = length; i7 < this.f10334w.size(); i7++) {
                ((d) this.f10334w.get(i7)).a();
                this.f10334w.remove(i7);
            }
        } else if (this.f10334w.size() < length) {
            for (int i8 = 0; i8 < length; i8++) {
                this.f10334w.add(g());
            }
        }
        int[] iArr2 = new int[4];
        for (int i9 = 0; i9 < length; i9++) {
            System.arraycopy(iArr, i9 * 4, iArr2, 0, 4);
            ((d) this.f10334w.get(i9)).B(e(iArr2));
        }
    }

    private void K(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.H.k(bArr);
        this.H = t.d(this.E, this.F, this.H);
    }

    private void L(byte[] bArr, f fVar, int i7, int i8) {
        if (bArr == null) {
            return;
        }
        fVar.k(bArr);
        t.d(i7, i8, fVar);
    }

    private void M(int i7, int i8) {
        this.f10321j = (i7 * 1.0f) / 1280.0f;
        this.f10322k = (i8 * 1.0f) / 720.0f;
    }

    private void N(int i7, int i8) {
        this.f10325n = (i7 * 1.0f) / 1280.0f;
        this.f10326o = (i8 * 1.0f) / 720.0f;
    }

    private void P(int i7, int i8) {
        this.f10323l = (i7 * 1.0f) / 1280.0f;
        this.f10324m = (i8 * 1.0f) / 720.0f;
    }

    private void R(a4.a aVar, int i7, int i8, int i9, boolean z7, boolean z8) {
        Point point = new Point((i8 * 13) / 16, 0);
        this.A = (this.A - 1.0f) % 360.0f;
        if (i7 == 7) {
            Point point2 = new Point();
            Point point3 = new Point();
            int i10 = i8 / 2;
            int i11 = i9 / 2;
            int i12 = (i8 * 3) / 8;
            double d8 = i12;
            point2.x = (int) (((((double) (point.x - i10)) * Math.cos(((double) (this.A / 180.0f)) * 3.141592653589793d)) - (((double) (point.y - i11)) * Math.sin(((double) (this.A / 180.0f)) * 3.141592653589793d))) + d8);
            int i13 = (i9 * 3) / 8;
            double d9 = i13;
            point2.y = (int) ((((double) (point.y - i11)) * Math.cos(((double) (this.A / 180.0f)) * 3.141592653589793d)) + (((double) (point.x - i10)) * Math.sin(((double) (this.A / 180.0f)) * 3.141592653589793d)) + d9);
            point3.x = (int) (((((double) (point.x - i10)) * Math.cos(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d)) - (((double) (point.y - i11)) * Math.sin(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d))) + d8);
            point3.y = (int) ((((double) (point.y - i11)) * Math.cos(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d)) + (((double) (point.x - i10)) * Math.sin(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d)) + d9);
            int i14 = point2.x;
            int i15 = (i8 * 11) / 16;
            if (i14 > i15) {
                point2.x = i15;
            } else {
                int i16 = i8 / 16;
                if (i14 < i16) {
                    point2.x = i16;
                }
            }
            int i17 = point2.y;
            int i18 = (i9 * 11) / 16;
            if (i17 > i18) {
                point2.y = i18;
            } else {
                int i19 = i9 / 16;
                if (i17 < i19) {
                    point2.y = i19;
                }
            }
            int i20 = point3.x;
            if (i20 > i15) {
                point3.x = i15;
            } else {
                int i21 = i8 / 16;
                if (i20 < i21) {
                    point3.x = i21;
                }
            }
            int i22 = point3.y;
            if (i22 > i18) {
                point3.y = i18;
            } else {
                int i23 = i9 / 16;
                if (i22 < i23) {
                    point3.y = i23;
                }
            }
            int i24 = i8 / 4;
            int i25 = i9 / 4;
            GLES20.glViewport(point2.x, point2.y, i24, i25);
            aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
            GLES20.glViewport(i12, i13, i24, i25);
            aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
            GLES20.glViewport(point3.x, point3.y, i24, i25);
            aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
            return;
        }
        if (i7 != 8) {
            return;
        }
        Point point4 = new Point();
        Point point5 = new Point();
        Point point6 = new Point();
        Point point7 = new Point();
        int i26 = i8 / 2;
        int i27 = i9 / 2;
        int i28 = (i8 * 3) / 8;
        double d10 = i28;
        point4.x = (int) (((((double) (point.x - i26)) * Math.cos(((double) (this.A / 180.0f)) * 3.141592653589793d)) - (((double) (point.y - i27)) * Math.sin(((double) (this.A / 180.0f)) * 3.141592653589793d))) + d10);
        double dCos = (((double) (point.y - i27)) * Math.cos(((double) (this.A / 180.0f)) * 3.141592653589793d)) + (((double) (point.x - i26)) * Math.sin(((double) (this.A / 180.0f)) * 3.141592653589793d));
        int i29 = (i9 * 3) / 8;
        double d11 = i29;
        point4.y = (int) (dCos + d11);
        point5.x = (int) (((((double) (point.x - i26)) * Math.cos(((double) ((this.A + 90.0f) / 180.0f)) * 3.141592653589793d)) - (Math.sin(((double) ((this.A + 90.0f) / 180.0f)) * 3.141592653589793d) * ((double) (point.y - i27)))) + d10);
        point5.y = (int) ((((double) (point.y - i27)) * Math.cos(((double) ((this.A + 90.0f) / 180.0f)) * 3.141592653589793d)) + (((double) (point.x - i26)) * Math.sin(((double) ((this.A + 90.0f) / 180.0f)) * 3.141592653589793d)) + d11);
        point6.x = (int) (((((double) (point.x - i26)) * Math.cos(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d)) - (((double) (point.y - i27)) * Math.sin(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d))) + d10);
        point6.y = (int) ((((double) (point.y - i27)) * Math.cos(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d)) + (((double) (point.x - i26)) * Math.sin(((double) ((this.A + 180.0f) / 180.0f)) * 3.141592653589793d)) + d11);
        point7.x = (int) (((((double) (point.x - i26)) * Math.cos(((double) ((this.A + 270.0f) / 180.0f)) * 3.141592653589793d)) - (Math.sin(((double) ((this.A + 270.0f) / 180.0f)) * 3.141592653589793d) * ((double) (point.y - i27)))) + d10);
        point7.y = (int) ((((double) (point.y - i27)) * Math.cos(((double) ((this.A + 270.0f) / 180.0f)) * 3.141592653589793d)) + (((double) (point.x - i26)) * Math.sin(((double) ((this.A + 270.0f) / 180.0f)) * 3.141592653589793d)) + d11);
        int i30 = point4.x;
        int i31 = (i8 * 11) / 16;
        if (i30 > i31) {
            point4.x = i31;
        } else {
            int i32 = i8 / 16;
            if (i30 < i32) {
                point4.x = i32;
            }
        }
        int i33 = point4.y;
        int i34 = (i9 * 11) / 16;
        if (i33 > i34) {
            point4.y = i34;
        } else {
            int i35 = i9 / 16;
            if (i33 < i35) {
                point4.y = i35;
            }
        }
        int i36 = point5.x;
        if (i36 > i31) {
            point5.x = i31;
        } else {
            int i37 = i8 / 16;
            if (i36 < i37) {
                point5.x = i37;
            }
        }
        int i38 = point5.y;
        if (i38 > i34) {
            point5.y = i34;
        } else {
            int i39 = i9 / 16;
            if (i38 < i39) {
                point5.y = i39;
            }
        }
        int i40 = point6.x;
        if (i40 > i31) {
            point6.x = i31;
        } else {
            int i41 = i8 / 16;
            if (i40 < i41) {
                point6.x = i41;
            }
        }
        int i42 = point6.y;
        if (i42 > i34) {
            point6.y = i34;
        } else {
            int i43 = i9 / 16;
            if (i42 < i43) {
                point6.y = i43;
            }
        }
        int i44 = point7.x;
        if (i44 > i31) {
            point7.x = i31;
        } else {
            int i45 = i8 / 16;
            if (i44 < i45) {
                point7.x = i45;
            }
        }
        int i46 = point7.y;
        if (i46 > i34) {
            point7.y = i34;
        } else {
            int i47 = i9 / 16;
            if (i46 < i47) {
                point7.y = i47;
            }
        }
        int i48 = i8 / 4;
        int i49 = i9 / 4;
        GLES20.glViewport(point4.x, point4.y, i48, i49);
        aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
        GLES20.glViewport(point5.x, point5.y, i48, i49);
        aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
        GLES20.glViewport(i28, i29, i48, i49);
        aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
        GLES20.glViewport(point6.x, point6.y, i48, i49);
        aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
        GLES20.glViewport(point7.x, point7.y, i48, i49);
        aVar.j(this.H, this.f10327p, this.f10328q, this.P, z7, z8);
    }

    private void S() {
        if (this.f10314c) {
            this.f10320i.f();
            this.f10314c = false;
            this.f10312a.c(this);
        }
    }

    private void T() {
        if (this.f10315d) {
            this.f10315d = false;
            this.f10320i.d();
        }
    }

    private void U(f fVar, boolean z7, boolean z8, int i7, int i8, float f7, float f8, boolean z9, boolean z10) {
        if (this.M.size() <= 0) {
            b(fVar, z8, i7, i8, z9, z10);
        } else if (this.M.size() > 0) {
            h.c.a(this.L.get(0));
            throw null;
        }
        GLES20.glViewport(0, 0, i7, i8);
        this.K.i(this.f10327p, this.f10328q, z8, z9, z10);
        if (z7) {
            if (!this.f10336y) {
                this.f10333v.A(z8);
                return;
            }
            Iterator it = this.f10334w.iterator();
            while (it.hasNext()) {
                ((d) it.next()).A(z8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fb A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0014, B:5:0x0018, B:19:0x0048, B:20:0x004b, B:21:0x004e, B:24:0x0055, B:28:0x0066, B:30:0x0074, B:32:0x0082, B:34:0x0090, B:36:0x00ab, B:37:0x00b7, B:38:0x00c0, B:40:0x00c4, B:41:0x00da, B:43:0x00e0, B:45:0x00ec, B:46:0x00f4, B:47:0x00f8, B:48:0x012b, B:49:0x0141, B:52:0x0147, B:53:0x014f, B:55:0x0154, B:56:0x0159, B:57:0x015f, B:59:0x0167, B:61:0x018c, B:62:0x01a0, B:67:0x01b8, B:69:0x01bf, B:66:0x01aa, B:64:0x01a4, B:65:0x01a9, B:71:0x01c6, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:77:0x01e2, B:78:0x01eb, B:79:0x01f3, B:80:0x01fb, B:83:0x0200, B:85:0x0214, B:87:0x0218, B:89:0x0238, B:91:0x0240, B:92:0x024a, B:94:0x0250, B:96:0x0267, B:99:0x02e7, B:112:0x0316, B:116:0x0329, B:120:0x032f, B:121:0x0332, B:123:0x033a, B:125:0x0341, B:127:0x0348, B:128:0x034d, B:130:0x0351, B:132:0x0359, B:133:0x036f, B:134:0x0379, B:136:0x037f, B:138:0x03c8, B:139:0x0409, B:141:0x041c, B:142:0x0451, B:144:0x0459, B:146:0x04be, B:147:0x04c7, B:149:0x04cd, B:153:0x04db, B:156:0x04e5, B:102:0x02f4, B:105:0x02ff, B:108:0x030a), top: B:174:0x0014, inners: #1, #2 }] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.view.Surface, com.hy.syma.model.j, p3.b, r3.b, x3.b] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a() {
        /*
            Method dump skipped, instruction units count: 1332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.c.a():void");
    }

    private void b(f fVar, boolean z7, int i7, int i8, boolean z8, boolean z9) {
        int i9 = this.T;
        if (i9 == 1) {
            GLES20.glViewport(0, 0, i7, i8);
            this.J.y(this.f10330s);
            c(fVar, this.J, this.f10337z, z7, i7, i8, this.f10328q, z8, z9);
            if (z9) {
                GLES20.glViewport((int) ((i7 * 167.5f) / 1280.0f), (i8 * 50) / 1088, (i7 * 640) / 2048, (i8 * 480) / 1088);
            } else {
                GLES20.glViewport((int) ((i7 * 167.5f) / 1280.0f), (i8 * 558) / 1088, (i7 * 640) / 2048, (i8 * 480) / 1088);
            }
            this.J.j(this.I, this.f10327p, this.f10328q, z7, z8, z9);
            return;
        }
        if (i9 == 2) {
            int i10 = i7 / 2;
            GLES20.glViewport(i10, 0, i10, i8);
            this.J.y(this.f10330s);
            c(fVar, this.J, this.f10337z, z7, i10, i8, this.f10328q, z8, z9);
            GLES20.glViewport(0, 0, i10, i8);
            this.J.j(this.I, this.f10327p, this.f10328q, z7, z8, z9);
            return;
        }
        if (i9 != 3) {
            GLES20.glViewport(0, 0, i7, i8);
            this.J.y(this.f10330s);
            c(fVar, this.J, this.f10337z, z7, i7, i8, this.f10328q, z8, z9);
            return;
        }
        int i11 = i7 / 3;
        int i12 = i11 * 2;
        GLES20.glViewport(i11, 0, i12, i8);
        this.J.y(this.f10330s);
        c(fVar, this.J, this.f10337z, z7, i12, i8, this.f10328q, z8, z9);
        GLES20.glViewport(0, 0, i11, i8);
        this.J.j(this.I, this.f10327p, this.f10328q, z7, z8, z9);
    }

    private void c(f fVar, a4.a aVar, int i7, boolean z7, int i8, int i9, FloatBuffer floatBuffer, boolean z8, boolean z9) {
        switch (i7) {
            case 1:
                int i10 = i8 / 2;
                GLES20.glViewport(0, 0, i10, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i10, 0, i10, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                break;
            case 2:
                int i11 = i8 / 3;
                GLES20.glViewport(0, 0, i11, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i11, 0, i11, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport((i8 * 2) / 3, 0, i11, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                break;
            case 3:
                int i12 = i8 / 2;
                int i13 = i9 / 2;
                GLES20.glViewport(0, 0, i12, i13);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i12, 0, i12, i13);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i12, i13, i12, i13);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(0, i13, i12, i13);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                break;
            case 4:
                int i14 = i8 / 24;
                int i15 = i9 / 6;
                int i16 = i8 / 4;
                int i17 = i9 / 4;
                GLES20.glViewport(i14, i15, i16, i17);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                int i18 = (i9 * 7) / 12;
                GLES20.glViewport(i14, i18, i16, i17);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, !z9);
                int i19 = i8 / 3;
                GLES20.glViewport(i19, i15, i19, (i9 * 2) / 3);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                int i20 = (i8 * 17) / 24;
                GLES20.glViewport(i20, i15, i16, i17);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, !z8, z9);
                GLES20.glViewport(i20, i18, i16, i17);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, !z8, !z9);
                break;
            case 5:
                int i21 = i8 / 3;
                int i22 = i9 / 2;
                GLES20.glViewport(0, 0, i21, i22);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i21, 0, i21, i22);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                int i23 = (i8 * 2) / 3;
                GLES20.glViewport(i23, 0, i21, i22);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(0, i22, i21, i22);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i21, i22, i21, i22);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i23, i22, i21, i22);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                break;
            case 6:
                int i24 = i8 / 3;
                int i25 = i9 / 3;
                GLES20.glViewport(0, 0, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i24, 0, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                int i26 = (i8 * 2) / 3;
                GLES20.glViewport(i26, 0, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(0, i25, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i24, i25, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i26, i25, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                int i27 = (i9 * 2) / 3;
                GLES20.glViewport(0, i27, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i24, i27, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i26, i27, i24, i25);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                break;
            case 7:
            case 8:
                R(aVar, i7, i8, i9, z8, z9);
                break;
            case 9:
                int i28 = i9 / 2;
                GLES20.glViewport(0, 0, i8, i28);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, !z9);
                GLES20.glViewport(0, i28, i8, i28);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, !z8, z9);
                break;
            case 10:
                int i29 = i8 / 2;
                GLES20.glViewport(0, 0, i29, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                GLES20.glViewport(i29, 0, i29, i9);
                aVar.j(fVar, this.f10327p, floatBuffer, z7, !z8, z9);
                break;
            default:
                aVar.j(fVar, this.f10327p, floatBuffer, z7, z8, z9);
                break;
        }
    }

    private float[] e(int[] iArr) {
        float f7 = this.E;
        float f8 = this.F;
        int i7 = iArr[1];
        int i8 = (int) f8;
        int i9 = i8 - iArr[3];
        iArr[1] = i9;
        int i10 = i8 - i7;
        iArr[3] = i10;
        float f9 = ((iArr[0] / f7) * 2.0f) - 1.0f;
        float f10 = ((i9 / f8) * 2.0f) - 1.0f;
        float f11 = ((iArr[2] / f7) * 2.0f) - 1.0f;
        float f12 = ((i10 / f8) * 2.0f) - 1.0f;
        return new float[]{f9, f10, 0.0f, f11, f10, 0.0f, f11, f12, 0.0f, f9, f12, 0.0f};
    }

    private void f() {
        this.J.h(this.B);
        this.J.z(this.Q);
        this.J.y(this.f10330s);
    }

    private d g() {
        d dVar = new d("  varying highp vec2 textureCoordinate;\n  \n  uniform sampler2D inputImageTexture;\n  \n  void main()\n  {\n      gl_FragColor = vec4(0.0, 0.0,1.0, 1.0);\n  }\n", d.Q);
        dVar.h(null);
        dVar.n(this.C, this.D);
        return dVar;
    }

    private void h() {
        this.J = new a4.a();
        f();
        a4.c cVar = new a4.c();
        this.K = cVar;
        cVar.g(this.B);
        this.f10334w = new ArrayList();
        d dVar = new d("  varying highp vec2 textureCoordinate;\n  \n  uniform sampler2D inputImageTexture;\n  \n  void main()\n  {\n      gl_FragColor = vec4(1.0, 0.0,0.0, 1.0);\n  }\n", d.R);
        this.f10333v = dVar;
        dVar.h(null);
        this.H.a(this.E, this.F);
        this.I.a(1280, 720);
        this.f10333v.n(this.C, this.D);
    }

    private void x(int i7, int i8, int[] iArr) {
        a4.b bVar = this.Q;
        if (bVar != null) {
            bVar.a(i7, i8, iArr);
        }
    }

    private void z() {
        if (this.S) {
            this.J.a();
            this.J.q();
            this.K.c();
            this.H.l();
        }
        this.O.clear();
        this.I.l();
    }

    public void A(int[] iArr) {
        this.E = iArr[0];
        this.F = iArr[1];
        if (this.S) {
            this.H.l();
            this.H.a(this.E, this.F);
        }
    }

    public void B(a4.a aVar) {
        List listF = this.J.f();
        this.J.a();
        this.J = aVar;
        f();
        this.J.x(listF);
        this.J.d();
        this.J.p();
    }

    public void C(j jVar) {
        throw null;
    }

    public void D(com.hy.syma.model.k kVar) {
        this.G.e();
        this.G.f(kVar.a() * 1.7777778f, kVar.a(), 1.0f);
        this.G.h(kVar.b(), kVar.c(), 0.0f);
        this.f10330s = this.G.b();
        Log.w("bitmap", "mFinalMatrix " + Arrays.toString(this.f10330s));
    }

    public void E(e eVar) {
        boolean zB = eVar.b();
        this.f10335x = zB;
        if (zB) {
            boolean zC = eVar.c();
            this.f10336y = zC;
            if (zC) {
                G(eVar.a());
            } else {
                this.f10333v.B(e(eVar.a()));
            }
        }
    }

    public void H(int i7) {
        this.f10337z = i7;
    }

    public void I(int i7) {
        this.X = i7;
    }

    public void J(a4.b bVar) {
        this.Q = bVar;
    }

    public void O(int i7) {
        if (i7 < 0 || i7 > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        synchronized (this.f10312a) {
            this.f10316e = i7;
            this.f10312a.notifyAll();
        }
    }

    public void Q(h hVar) {
        this.Y = hVar;
    }

    public int d() {
        int i7;
        synchronized (this.f10312a) {
            i7 = this.f10316e;
        }
        return i7;
    }

    public void i(int[] iArr) {
        this.E = iArr[0];
        this.F = iArr[1];
        this.C = iArr[2];
        this.D = iArr[3];
    }

    public boolean j() {
        return this.P;
    }

    public void k(int i7, int i8) {
        x3.a aVar = new x3.a(18);
        aVar.f12800b = new int[]{i7, i8};
        this.f10317f.offer(aVar);
    }

    public boolean l(int i7, int i8) {
        new x3.a(41).f12800b = new int[]{i7, i8};
        return !this.f10317f.offer(r0);
    }

    public void m(a4.a aVar) {
        x3.a aVar2 = new x3.a(5);
        aVar2.f12800b = aVar;
        this.f10317f.offer(aVar2);
    }

    public void n(float f7, float f8, float f9) {
        x3.a aVar = new x3.a(9);
        aVar.f12800b = new com.hy.syma.model.k(f7, f8, f9);
        this.f10317f.offer(aVar);
    }

    public boolean o() {
        return !this.f10317f.offer(new x3.a(55));
    }

    public boolean p(byte[] bArr) {
        x3.a aVar = new x3.a(3);
        if (this.V.size() > 25) {
            for (byte[] bArr2 : this.V) {
                h hVar = this.Y;
                if (hVar != null && hVar.c() == bArr2.length) {
                    this.Y.d(bArr2);
                }
            }
            this.V.clear();
        }
        try {
            this.V.put(bArr);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        return !this.f10317f.offer(aVar);
    }

    public void q(e eVar) {
        x3.a aVar = new x3.a(16);
        aVar.f12800b = eVar;
        this.f10317f.offer(aVar);
    }

    public void r(int i7, int i8) {
        x3.a aVar = new x3.a(6);
        aVar.f12800b = new int[]{i7, i8};
        this.f10317f.offer(aVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("EGLARThread " + getId());
        try {
            try {
                a();
            } catch (InterruptedException e8) {
                Log.e("EGLARThread", "渲染线程异常退出：" + e8.toString());
            }
            Log.e("EGLARThread", "EGLARThread close");
        } finally {
            SurfaceViewAPI18.f5647l.d(this);
        }
    }

    public boolean s() {
        return !this.f10317f.offer(new x3.a(40));
    }

    public boolean t() {
        return !this.f10317f.offer(new x3.a(48));
    }

    public boolean u(x3.b bVar) {
        new x3.a(7).f12800b = bVar;
        return !this.f10317f.offer(r0);
    }

    public boolean v() {
        return !this.f10317f.offer(new x3.a(8));
    }

    public void F() {
    }

    public void w() {
    }

    public void y() {
    }
}
