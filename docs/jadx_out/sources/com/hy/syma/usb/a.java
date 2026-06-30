package com.hy.syma.usb;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import androidx.core.provider.FontsContractCompat;
import com.hy.syma.HyApplication;
import com.hy.syma.model.m;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import m4.a;
import m4.d;
import t4.i;
import t4.y;

/* JADX INFO: loaded from: classes.dex */
public class a extends AccessoryInterface {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static a f6202a0;
    private Handler B;
    private Handler C;
    private final m4.a D;
    private r4.c G;
    private d.b H;
    private j4.d I;
    private int R;
    private int T;
    private Handler U;
    private int V;
    private String W;
    private File X;
    private boolean Y;
    private int Z;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6203z = false;
    private final String A = getClass().getSimpleName();
    private g E = new g();
    private int K = 0;
    private final int L = 300000;
    private boolean M = false;
    private int N = 0;
    private final Object O = new Object();
    private final Object P = new Object();
    private final Object Q = new Object();
    private String S = new String();
    private ByteBuffer J = ByteBuffer.allocateDirect(300000);
    private b4.a F = b4.a.n();

    /* JADX INFO: renamed from: com.hy.syma.usb.a$a, reason: collision with other inner class name */
    class C0048a implements a.b {
        C0048a() {
        }

        @Override // m4.a.b
        public void a(n4.d dVar) {
            synchronized (this) {
                try {
                    if (a.this.H != null) {
                        a.this.H.a(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // m4.a.b
        public void b(n4.c cVar) {
            synchronized (this) {
                try {
                    if (a.this.H != null) {
                        a.this.H.e(cVar.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) throws Throwable {
            switch (message.what) {
                case -17:
                    a.this.Y = false;
                    synchronized (a.this.Q) {
                        a.this.Q.notify();
                        break;
                    }
                    return true;
                case -16:
                case -14:
                case -7:
                default:
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.obtainMessage(message.what, message.obj).sendToTarget();
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -15:
                    h hVar = (h) message.obj;
                    if (a.this.f6203z) {
                        Log.i(a.this.A, "MSG_WHAT_ACCESSORY_FILE_PROTOCOL " + hVar.toString());
                    }
                    a.this.s0(hVar);
                    return true;
                case -13:
                    h hVar2 = (h) message.obj;
                    if (a.this.f6203z) {
                        Log.i(a.this.A, "MSG_WHAT_ACCESSORY_UPDATE_UPLOAD " + hVar2.toString());
                    }
                    a.this.N = hVar2.a();
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.obtainMessage(-13, hVar2).sendToTarget();
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -12:
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.obtainMessage(-12, message.obj).sendToTarget();
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -11:
                    h hVar3 = (h) message.obj;
                    if (a.this.f6203z) {
                        Log.i(a.this.A, "MSG_WHAT_ACCESSORY_UPDATE_STREAM " + hVar3.toString());
                    }
                    a.this.t0(hVar3);
                    hVar3.g();
                    return true;
                case -10:
                    ((c) message.obj).b();
                    return true;
                case -9:
                    com.hy.syma.usb.b bVar = (com.hy.syma.usb.b) message.obj;
                    if (a.this.f6203z) {
                        Log.i(a.this.A, "USBAoaControl：" + bVar.toString());
                    }
                    a.this.r0(bVar);
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.obtainMessage(-9, bVar).sendToTarget();
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -8:
                    g gVar = (g) message.obj;
                    if (a.this.E.c() != gVar.c()) {
                        gVar.c();
                        synchronized (a.this.O) {
                            try {
                                if (a.this.C != null) {
                                    a.this.C.obtainMessage(-16, gVar).sendToTarget();
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    if (!a.this.E.toString().equals(gVar.toString())) {
                        a.this.E = gVar;
                        a.this.f6174f = "hw(" + a.this.E.b() + ") sw(" + a.this.E.d() + ") rssi:" + a.this.E.e() + " channal:" + a.this.E.a() + " Pairflag:" + a.this.E.c();
                    }
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.obtainMessage(-8, a.this.E).sendToTarget();
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -6:
                    a.this.M = true;
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.sendEmptyMessage(-6);
                            }
                        } finally {
                        }
                        break;
                    }
                    y.b(a.this.G, t3.c.SYS_PARAM_GET, -1, 1000);
                    return true;
                case -5:
                case FontsContractCompat.FontRequestCallback.FAIL_REASON_SECURITY_VIOLATION /* -4 */:
                    return true;
                case -3:
                    a.this.M = false;
                    a.this.E = new g();
                    a.this.G.d(new com.hy.syma.model.g(t3.c.MAX.ordinal()));
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.sendEmptyMessage(-3);
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -2:
                    synchronized (a.this.O) {
                        try {
                            if (a.this.C != null) {
                                a.this.C.sendEmptyMessage(-2);
                            }
                        } finally {
                        }
                        break;
                    }
                    return true;
                case -1:
                    return true;
            }
        }
    }

    public a() {
        r4.c cVarA = r4.c.a(HyApplication.g());
        this.G = cVarA;
        cVarA.k(this);
        h0();
        I(this.B);
        u(HyApplication.g());
        this.D = new m4.a(new C0048a());
    }

    private boolean a0(int i7, int i8, String str, String str2, String str3) {
        c cVar = new c(i7);
        byte[] bytes = ("i::" + str + "::" + str2 + "::" + str3).getBytes();
        bytes[0] = (byte) i8;
        cVar.c(bytes);
        f fVar = new f(2);
        fVar.d(21 + cVar.a());
        e eVar = new e(fVar);
        eVar.c(cVar);
        byte[] bArrA = eVar.a();
        if (bArrA == null) {
            return false;
        }
        return J(bArrA);
    }

    public static synchronized a e0() {
        try {
            if (f6202a0 == null) {
                f6202a0 = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6202a0;
    }

    private void h0() {
        HandlerThread handlerThread = new HandlerThread("HeadPresenter.AccessoryHandlerThread");
        handlerThread.start();
        this.B = new Handler(handlerThread.getLooper(), new b());
    }

    private boolean n0(int i7, int i8, int i9, int i10, byte[] bArr) {
        while (i8 > this.N) {
            if (!m0(i7, i8, i9, i10, bArr)) {
                return false;
            }
            try {
                Thread.sleep(20L);
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(com.hy.syma.usb.b bVar) {
        int iA = bVar.a();
        if (iA == 0) {
            this.F.M(bVar.b());
            return;
        }
        if (iA == 1) {
            this.F.N(bVar.b());
            return;
        }
        if (iA == 2) {
            try {
                r4.a.a(this.G, bVar.b(), bVar.c());
                return;
            } catch (UnsupportedEncodingException e8) {
                e8.printStackTrace();
                return;
            }
        }
        if (iA == 3) {
            this.C.obtainMessage(-14, new String(bVar.b())).sendToTarget();
        } else {
            if (iA != 4) {
                return;
            }
            this.D.j("xxx", 0L, new m4.b(bVar.b()).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(h hVar) throws Throwable {
        byte[] bArrE = hVar.e();
        int iC = hVar.c();
        if (iC != 1) {
            if (iC != 3) {
                return;
            }
            if (this.B.hasMessages(-17)) {
                this.B.removeMessages(-17);
                this.B.sendEmptyMessageDelayed(-17, 2000L);
            }
            if (hVar.a() == 0) {
                this.Z = 0;
                return;
            }
            int iA = hVar.a();
            if (hVar.d() == -1) {
                if (this.f6203z) {
                    Log.i(this.A, "下载失败：" + new String(hVar.e()));
                }
                this.Y = false;
                synchronized (this.Q) {
                    this.Q.notify();
                }
                return;
            }
            if (iA > this.Z) {
                Message messageObtainMessage = this.U.obtainMessage(this.V);
                if (iA == this.Z + 1) {
                    this.Z = iA;
                    i.g(bArrE, 0, bArrE.length, this.X.getAbsolutePath(), true);
                    int iA2 = (hVar.a() * 100) / hVar.d();
                    if (iA2 == 100) {
                        if (this.f6203z) {
                            Log.i(this.A, "下载成功，拷贝到目录");
                        }
                        t4.f.d(this.X.getAbsolutePath(), this.W);
                        messageObtainMessage.obj = new File(this.W);
                        this.Y = true;
                        synchronized (this.Q) {
                            this.Q.notify();
                        }
                    }
                    messageObtainMessage.arg1 = iA2;
                    messageObtainMessage.arg2 = this.T;
                } else {
                    if (this.f6203z) {
                        Log.i(this.A, "下载失败(中途丢帧)" + iA + "," + this.Z);
                    }
                    messageObtainMessage.arg1 = -1;
                    messageObtainMessage.arg2 = this.T;
                    Z();
                }
                this.U.sendMessage(messageObtainMessage);
                return;
            }
            return;
        }
        if (hVar.a() == 1) {
            this.Z = 1;
            this.S = new String(bArrE);
            if (hVar.a() == hVar.d()) {
                String str = this.S;
                this.S = str.substring(str.indexOf("\n") + 1);
                if (this.f6203z) {
                    Log.i(this.A, "ftpListLock ftpList0:" + this.S);
                }
                String[] strArrSplit = this.S.split("\n");
                if (strArrSplit.length > 2 && strArrSplit[strArrSplit.length - 1].split("\\s+").length < 9) {
                    String str2 = this.S;
                    this.S = str2.substring(0, str2.lastIndexOf("\n"));
                }
                if (this.f6203z) {
                    Log.i(this.A, "ftpListLock ftpList1:" + this.S);
                }
                synchronized (this.P) {
                    this.P.notify();
                }
                return;
            }
            return;
        }
        int iA3 = hVar.a();
        int i7 = this.Z;
        if (iA3 > i7) {
            if (iA3 != i7 + 1) {
                if (this.f6203z) {
                    Log.i(this.A, "下载失败(中途丢帧)" + iA3 + "," + this.Z);
                }
                Z();
                return;
            }
            this.Z = iA3;
            this.S += new String(bArrE);
            if (hVar.a() == hVar.d()) {
                String str3 = this.S;
                this.S = str3.substring(str3.indexOf("\n") + 1);
                if (this.f6203z) {
                    Log.i(this.A, "ftpListLock ftpList1:" + this.S);
                }
                synchronized (this.P) {
                    this.P.notify();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(h hVar) throws Throwable {
        int iC = hVar.c();
        if (iC != 0) {
            if (iC != 1) {
                return;
            }
            if (hVar.a() == 1) {
                this.J.clear();
                this.K = 0;
            }
            this.J.put(hVar.e());
            this.K += hVar.b();
            if (hVar.a() == hVar.d()) {
                this.J.flip();
                if (this.f6203z) {
                    Log.i(this.A, "unpackStreamPact byteBuffer " + this.J.remaining());
                }
                byte[] bArr = new byte[this.K];
                this.J.get(bArr);
                if (this.f6203z) {
                    Log.i(this.A, "unpackStreamPact " + this.I);
                }
                j4.d dVar = this.I;
                if (dVar != null) {
                    dVar.j(bArr);
                }
                this.J.clear();
                this.K = 0;
                return;
            }
            return;
        }
        byte[] bArrE = hVar.e();
        byte b8 = bArrE[0];
        byte b9 = bArrE[3];
        if (b8 == this.R) {
            if (b9 == 0 && bArrE.length > 6) {
                int length = bArrE.length - 6;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArrE, 6, bArr2, 0, length);
                this.S = new String(bArr2);
            }
            synchronized (this.P) {
                this.P.notify();
            }
            return;
        }
        if (b8 == this.T) {
            Message messageObtainMessage = this.U.obtainMessage(this.V);
            if (b9 != 0 || bArrE.length <= 6) {
                if (this.f6203z) {
                    Log.i(this.A, "下载失败");
                }
                messageObtainMessage.arg1 = -1;
                messageObtainMessage.arg2 = b8;
                this.Y = false;
                synchronized (this.Q) {
                    this.Q.notify();
                }
            } else {
                i.g(bArrE, 6, bArrE.length - 6, this.X.getAbsolutePath(), true);
                int iA = (hVar.a() * 100) / hVar.d();
                if (iA == 100) {
                    if (this.f6203z) {
                        Log.i(this.A, "下载成功，拷贝到目录");
                    }
                    t4.f.d(this.X.getAbsolutePath(), this.W);
                    messageObtainMessage.obj = new File(this.W);
                    this.Y = true;
                    synchronized (this.Q) {
                        this.Q.notify();
                    }
                }
                messageObtainMessage.arg1 = iA;
                messageObtainMessage.arg2 = b8;
            }
            this.U.sendMessage(messageObtainMessage);
        }
    }

    @Override // com.hy.syma.usb.AccessoryInterface
    public String A() {
        return "android.usbaoa";
    }

    public void Z() {
        this.Y = false;
        this.f6189u = false;
        synchronized (this.Q) {
            this.Q.notify();
        }
    }

    public boolean b0(int i7, String str) {
        f fVar = new f(2);
        c cVar = new c(i7);
        cVar.c(str.getBytes());
        fVar.d(21 + cVar.a());
        e eVar = new e(fVar);
        eVar.c(cVar);
        byte[] bArrA = eVar.a();
        if (this.f6203z) {
            Log.i(this.A, "connectFileOrStream by USB " + eVar.toString());
        }
        if (bArrA == null) {
            return false;
        }
        J(bArrA);
        return true;
    }

    public boolean c0(int i7, String str, String str2, String str3, String str4, String str5, Handler handler, int i8) {
        this.T = i7;
        this.U = handler;
        this.V = i8;
        this.Y = false;
        t4.f.b(new File(t4.f.k()));
        this.X = new File(t4.f.k() + "/" + str5);
        this.W = str4;
        this.f6189u = true;
        y(2, str3);
        try {
            this.B.sendEmptyMessageDelayed(-17, 2000L);
            synchronized (this.Q) {
                this.Q.wait();
            }
            this.f6189u = false;
            return this.Y;
        } catch (InterruptedException e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public synchronized List d0(int i7, String str, String str2, String str3) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        this.S = null;
        this.R = i7;
        try {
            synchronized (this.P) {
                try {
                    this.f6189u = true;
                    y(0, str3);
                    this.P.wait(2000L);
                    if (this.f6203z) {
                        Log.i(this.A, "ftpListLock lock wait end" + this.P);
                    }
                    this.f6189u = false;
                    String str4 = this.S;
                    if (str4 != null && !str4.isEmpty()) {
                        x6.h hVarB = new y6.c().b("UNIX");
                        for (String str5 : this.S.split("\n")) {
                            arrayList.add(hVarB.d(str5));
                        }
                    }
                } finally {
                }
            }
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        return arrayList;
    }

    public boolean f0() {
        return this.E.c() == 1;
    }

    public String g0() {
        return this.f6174f;
    }

    public boolean i0() {
        return this.M;
    }

    public boolean j0(String str) {
        return k0(str.getBytes());
    }

    public boolean k0(byte[] bArr) {
        if (this.f6203z) {
            Log.i(this.A, "sendTcp " + t4.c.b(bArr));
        }
        f fVar = new f(1);
        com.hy.syma.usb.b bVar = new com.hy.syma.usb.b();
        bVar.h("192.168.100.1");
        bVar.m(4646);
        bVar.i(0);
        bVar.e(2);
        bVar.g(1);
        bVar.j(1);
        bVar.f(0);
        bVar.k(bArr);
        bVar.l(bArr.length);
        fVar.d(41 + bArr.length);
        e eVar = new e(fVar);
        eVar.b(bVar);
        if (this.f6203z) {
            Log.i(this.A, "sendTcp by USB " + eVar.toString());
        }
        byte[] bArrA = eVar.a();
        if (bArrA == null) {
            return false;
        }
        J(bArrA);
        return true;
    }

    public boolean l0(byte[] bArr, int i7) {
        f fVar = new f(1);
        com.hy.syma.usb.b bVar = new com.hy.syma.usb.b();
        bVar.h("192.168.100.1");
        bVar.m(i7);
        bVar.i(1);
        if (i7 == 19798) {
            bVar.e(0);
        } else if (i7 == 19799) {
            bVar.e(1);
        } else if (i7 == 23333) {
            bVar.e(4);
        }
        bVar.g(1);
        bVar.j(1);
        bVar.f(0);
        bVar.k(bArr);
        bVar.l(bArr.length);
        fVar.d(41 + bArr.length);
        e eVar = new e(fVar);
        eVar.b(bVar);
        byte[] bArrA = eVar.a();
        if (this.f6203z) {
            Log.i(this.A, "sendUDP by USB " + eVar.toString());
        }
        if (bArrA == null) {
            return false;
        }
        J(bArrA);
        return true;
    }

    public synchronized boolean m0(int i7, int i8, int i9, int i10, byte[] bArr) {
        f fVar = new f(4);
        h hVar = new h();
        hVar.j(i7);
        hVar.h(i8);
        hVar.k(i9);
        hVar.i(i10);
        hVar.l(bArr);
        fVar.d(29 + hVar.b());
        e eVar = new e(fVar);
        eVar.e(hVar);
        byte[] bArrA = eVar.a();
        if (bArrA == null) {
            return false;
        }
        synchronized (this.O) {
            try {
                Handler handler = this.C;
                if (handler != null) {
                    handler.obtainMessage(-7, i8 + "/" + i9 + "  len:" + i10).sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return J(bArrA);
    }

    public void o0(j4.d dVar) {
        this.I = dVar;
    }

    public void p0(d.b bVar) {
        this.H = bVar;
    }

    public void q0(Handler handler) {
        synchronized (this.O) {
            this.C = handler;
        }
    }

    public void u0(int i7, String str, String str2, String str3, String str4, l4.c cVar, m mVar) throws Throwable {
        a0(3, i7, str, str2, str3);
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        v0(0, str4, cVar, mVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0164, code lost:
    
        r12 = r7;
        r17 = r13;
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0169, code lost:
    
        if (r5 <= 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x016b, code lost:
    
        r13 = r2 + ((long) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x016e, code lost:
    
        if (r23 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0170, code lost:
    
        if (r24 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0172, code lost:
    
        r24.c(r13);
        r23.a(5, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x017b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x017d, code lost:
    
        r6 = new byte[r5];
        java.lang.System.arraycopy(r15, r7, r6, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x018e, code lost:
    
        if (n0(r21, r16, r17, r5, r6) != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0191, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0192, code lost:
    
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0193, code lost:
    
        r10.close();
        r0 = r12.C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0198, code lost:
    
        if (r0 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x019a, code lost:
    
        r0.obtainMessage(-7, "本地文件上传结束").sendToTarget();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01a4, code lost:
    
        if (r23 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01a6, code lost:
    
        if (r24 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01a8, code lost:
    
        r24.c(r2);
        r23.a(4, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01b0, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void v0(int r21, java.lang.String r22, l4.c r23, com.hy.syma.model.m r24, java.lang.String r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.usb.a.v0(int, java.lang.String, l4.c, com.hy.syma.model.m, java.lang.String):void");
    }

    @Override // com.hy.syma.usb.AccessoryInterface
    public String z() {
        return "HUIYUAN";
    }
}
