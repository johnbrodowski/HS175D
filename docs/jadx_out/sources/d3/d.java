package d3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.gprinter.utils.SerialPortControl;
import e3.g;
import e3.h;
import e3.i;
import e3.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class d extends d3.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f7230r = "d";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SerialPortControl f7233f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e3.c f7238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e3.b f7239l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b3.a f7244q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7234g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7235h = 64;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7236i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f7237j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f7240m = new byte[128];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private f f7241n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f7242o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ByteArrayOutputStream f7243p = new ByteArrayOutputStream();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7239l.i();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7239l.R();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7239l.r(d.this.f7244q);
        }
    }

    /* JADX INFO: renamed from: d3.d$d, reason: collision with other inner class name */
    class RunnableC0059d implements Runnable {
        RunnableC0059d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7239l.y();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7249a;

        static {
            int[] iArr = new int[e3.c.values().length];
            f7249a = iArr;
            try {
                iArr[e3.c.ESC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7249a[e3.c.TSC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7249a[e3.c.CPCL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class f extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7250a = true;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f7252a;

            a(byte[] bArr) {
                this.f7252a = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f7239l.Q(this.f7252a);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f7239l.P();
            }
        }

        public f() {
        }

        public void a() {
            this.f7250a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f7250a) {
                try {
                    d dVar = d.this;
                    dVar.f7234g = dVar.f7228b.read(dVar.f7240m);
                    if (d.this.f7234g > 0) {
                        synchronized (d.this.f7242o) {
                            int i7 = 0;
                            while (true) {
                                try {
                                    if (i7 >= d.this.f7234g) {
                                        break;
                                    }
                                    if (d.this.f7240m[i7] == 19) {
                                        d.this.f7237j = true;
                                        break;
                                    } else {
                                        if (d.this.f7240m[i7] == 17) {
                                            d.this.f7237j = false;
                                            break;
                                        }
                                        i7++;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            byte[] bArrD = i.d(d.this.f7240m, 0, d.this.f7234g);
                            d.this.f7243p.write(bArrD);
                            d.this.f7242o.notifyAll();
                            Thread.sleep(10L);
                            j.a(new a(bArrD));
                        }
                    }
                } catch (Exception unused) {
                    if (d.this.f7239l != null) {
                        j.a(new b());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public d(b3.a aVar) {
        this.f7238k = null;
        this.f7244q = null;
        if (aVar != null) {
            this.f7244q = aVar;
            this.f7232e = aVar.i();
            this.f7231d = aVar.a();
            this.f7239l = aVar.b();
            this.f7238k = aVar.c();
        }
    }

    public static List h(Bitmap bitmap, int i7) {
        ArrayList arrayList = new ArrayList();
        int height = bitmap.getHeight() % i7;
        int i8 = 0;
        while (i8 < bitmap.getHeight() - (bitmap.getHeight() % i7)) {
            arrayList.add(q(bitmap, i8, i7));
            i8 += i7;
        }
        if (height > 0) {
            arrayList.add(q(bitmap, bitmap.getHeight() - (bitmap.getHeight() % i7), bitmap.getHeight() % i7));
        }
        return arrayList;
    }

    private void p() {
        e3.c cVar = e3.c.ESC;
        if (d(cVar) != -1) {
            s(cVar);
            return;
        }
        e3.c cVar2 = e3.c.CPCL;
        if (d(cVar2) != -1) {
            s(cVar2);
            return;
        }
        e3.c cVar3 = e3.c.TSC;
        if (d(cVar3) == -1) {
            r();
        } else {
            s(cVar3);
        }
    }

    public static Bitmap q(Bitmap bitmap, int i7, int i8) {
        int width = bitmap.getWidth();
        Log.e(String.valueOf(width), String.valueOf(bitmap.getHeight()));
        return Bitmap.createBitmap(bitmap, 0, i7, width, i8, (Matrix) null, false);
    }

    private void r() {
        if (this.f7239l != null) {
            j.a(new RunnableC0059d());
        }
    }

    private void s(e3.c cVar) {
        this.f7238k = cVar;
        this.f7244q.m(cVar);
        if (this.f7239l != null) {
            j.a(new c());
        }
    }

    @Override // d3.c
    public synchronized boolean a() {
        try {
            try {
                this.f7244q = null;
                this.f7238k = null;
                f fVar = this.f7241n;
                if (fVar != null) {
                    fVar.a();
                    this.f7241n.interrupt();
                    this.f7241n = null;
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f7243p;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                InputStream inputStream = this.f7228b;
                if (inputStream != null) {
                    inputStream.close();
                }
                OutputStream outputStream = this.f7229c;
                if (outputStream != null) {
                    outputStream.flush();
                    this.f7229c.close();
                }
                SerialPortControl serialPortControl = this.f7233f;
                if (serialPortControl != null) {
                    serialPortControl.close();
                    this.f7233f = null;
                }
                this.f7236i = false;
            } catch (IOException e8) {
                Log.e(f7230r, "Close the steam or serial port error!", e8);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // d3.c
    public e3.c b() {
        return this.f7238k;
    }

    @Override // d3.c
    public int d(e3.c cVar) throws IOException {
        int size;
        int i7;
        if (cVar == null) {
            return -1;
        }
        if (this.f7229c == null || this.f7228b == null) {
            throw new IOException("Please connect the printer first");
        }
        synchronized (this.f7242o) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = this.f7243p;
                if (byteArrayOutputStream != null && byteArrayOutputStream.size() > 0) {
                    this.f7243p.reset();
                }
            } finally {
            }
        }
        int i8 = e.f7249a[cVar.ordinal()];
        if (i8 == 1) {
            this.f7229c.write(new byte[]{16, 4, 2});
        } else if (i8 == 2) {
            this.f7229c.write(new byte[]{27, 33, Utf8.REPLACEMENT_BYTE, 13, 10});
        } else if (i8 == 3) {
            this.f7229c.write(new byte[]{27, 104});
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
        byte[] byteArray = null;
        if (this.f7241n == null) {
            i7 = 0;
            do {
                if (this.f7228b.available() > 0) {
                    if (byteArray == null) {
                        byteArray = new byte[this.f7228b.available()];
                    }
                    i7 = this.f7228b.read(byteArray);
                }
                if (i7 > 0) {
                    break;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            } while (jUptimeMillis > SystemClock.uptimeMillis());
        } else {
            synchronized (this.f7242o) {
                while (this.f7243p.size() == 0 && jUptimeMillis > SystemClock.uptimeMillis()) {
                    try {
                        this.f7242o.wait(500L);
                    } catch (InterruptedException unused2) {
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream2 = this.f7243p;
                if (byteArrayOutputStream2 == null || byteArrayOutputStream2.size() <= 0) {
                    size = 0;
                } else {
                    size = this.f7243p.size();
                    byteArray = this.f7243p.toByteArray();
                }
            }
            if (byteArray != null) {
                g.a("model length" + size + "\thex:\t" + e3.f.a(byteArray));
            }
            i7 = size;
        }
        if (i7 <= 0) {
            return -1;
        }
        int i9 = e.f7249a[cVar.ordinal()];
        if (i9 == 1) {
            byte b8 = byteArray[0];
            if (b8 == 18) {
                return 0;
            }
            if ((b8 & 32) > 0) {
                return -2;
            }
            if ((b8 & 4) > 0) {
                return -3;
            }
            if ((b8 & 64) > 0) {
                return -4;
            }
            if (b8 == 19) {
                return -5;
            }
        } else if (i9 == 2) {
            byte b9 = byteArray[0];
            if (b9 == 0) {
                return 0;
            }
            if ((b9 & 32) > 0) {
                return 1;
            }
            if ((4 & b9) > 0) {
                return -2;
            }
            if ((1 & b9) > 0) {
                return -3;
            }
            if ((b9 & 128) > 0) {
                return -4;
            }
            if (b9 == 19) {
                return -5;
            }
            if ((b9 & 3) > 0) {
                return -6;
            }
            if ((5 & b9) > 0) {
                return -7;
            }
            if ((b9 & 8) > 0) {
                return -8;
            }
            if ((b9 & 9) > 0) {
                return -9;
            }
            if ((b9 & 10) > 0) {
                return -10;
            }
            if ((b9 & 11) > 0) {
                return -11;
            }
            if ((b9 & 12) > 0) {
                return -12;
            }
            if ((b9 & 13) > 0) {
                return -13;
            }
            if ((b9 & 16) > 0) {
                return -14;
            }
            if ((b9 & 2) > 0) {
                return -15;
            }
        } else if (i9 == 3) {
            byte b10 = byteArray[0];
            if (b10 == 0) {
                return 0;
            }
            if ((b10 & 1) > 0) {
                return 1;
            }
            if (b10 == 2) {
                return -2;
            }
            if (b10 == 4) {
                return -3;
            }
            if (b10 == 6) {
                return -4;
            }
            if (b10 == 19) {
                return -5;
            }
        }
        return byteArray[0] & 255;
    }

    @Override // d3.c
    public synchronized boolean e() {
        try {
            try {
                if (this.f7239l != null) {
                    j.a(new a());
                }
                File file = new File(this.f7232e);
                if (file.exists()) {
                    SerialPortControl serialPortControl = new SerialPortControl(file, this.f7231d, 0);
                    this.f7233f = serialPortControl;
                    this.f7228b = serialPortControl.a();
                    OutputStream outputStreamB = this.f7233f.b();
                    this.f7229c = outputStreamB;
                    if (this.f7228b != null && outputStreamB != null) {
                        if (this.f7239l != null) {
                            e3.c cVar = this.f7238k;
                            if (cVar == null) {
                                j.a(new b());
                                p();
                            } else {
                                s(cVar);
                            }
                        }
                        this.f7236i = true;
                        f fVar = new f();
                        this.f7241n = fVar;
                        fVar.start();
                        return true;
                    }
                }
            } catch (IOException unused) {
                r();
            } catch (Exception e8) {
                r();
                Log.e(f7230r, "OS File error" + e8.getMessage());
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        android.util.Log.e(d3.d.f7230r, "Interrupt transmission");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r2 == r8.size()) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        r8.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r2 != r8.size()) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        return false;
     */
    @Override // d3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean f(java.util.Vector r8) {
        /*
            r7 = this;
            java.lang.String r0 = "send success"
            byte[] r8 = e3.i.b(r8)
            int r1 = r7.f7235h
            java.util.List r8 = e3.i.c(r8, r1)
            r1 = 0
            r2 = r1
        Le:
            r3 = 1
            int r4 = r8.size()     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            if (r2 >= r4) goto L53
            boolean r4 = r7.f7237j     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            if (r4 == 0) goto L2a
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Thread.sleep(r4)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            java.lang.String r4 = d3.d.f7230r     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            java.lang.String r5 = "Waiting to send.."
            android.util.Log.e(r4, r5)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            goto L48
        L26:
            r1 = move-exception
            goto L71
        L28:
            r4 = move-exception
            goto L66
        L2a:
            java.io.OutputStream r4 = r7.f7229c     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            java.lang.Object r5 = r8.get(r2)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            java.lang.Object r6 = r8.get(r2)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            byte[] r6 = (byte[]) r6     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            int r6 = r6.length     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            r4.write(r5, r1, r6)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            java.io.OutputStream r4 = r7.f7229c     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            r4.flush()     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            int r2 = r2 + 1
            r4 = 10
            java.lang.Thread.sleep(r4)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
        L48:
            boolean r4 = r7.f7236i     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            if (r4 != 0) goto Le
            java.lang.String r4 = d3.d.f7230r     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
            java.lang.String r5 = "Interrupt transmission"
            android.util.Log.e(r4, r5)     // Catch: java.lang.Throwable -> L26 java.lang.InterruptedException -> L28
        L53:
            int r4 = r8.size()
            if (r2 != r4) goto L62
        L59:
            r8.clear()
            java.lang.String r8 = d3.d.f7230r
            android.util.Log.e(r8, r0)
            return r3
        L62:
            r8.clear()
            goto L70
        L66:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L26
            int r4 = r8.size()
            if (r2 != r4) goto L62
            goto L59
        L70:
            return r1
        L71:
            int r4 = r8.size()
            if (r2 != r4) goto L78
            goto L59
        L78:
            r8.clear()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.d.f(java.util.Vector):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d3.c
    public boolean g(File file, int i7, int i8, boolean z7, boolean z8, boolean z9, int i9) throws Exception {
        if (file == null) {
            throw new Exception("File cannot be empty");
        }
        if (TextUtils.isEmpty(String.valueOf(i7))) {
            throw new Exception("printWidth cannot be empty");
        }
        if (TextUtils.isEmpty(String.valueOf(i8))) {
            throw new Exception("gap cannot be empty");
        }
        if (TextUtils.isEmpty(String.valueOf(i9))) {
            throw new Exception("cutHeight cannot be empty");
        }
        Bitmap[] bitmapArrA = h.a(file, i7);
        int i10 = 0;
        if (bitmapArrA == null) {
            return false;
        }
        if ((i8 > 0) || (i9 == 0)) {
            for (int i11 = 0; i11 < bitmapArrA.length; i11++) {
                StringBuilder sb = new StringBuilder();
                sb.append("\r\nSIZE ");
                sb.append(bitmapArrA[i11].getWidth() / (z8 ? 8 : 12));
                sb.append(" mm,");
                sb.append(bitmapArrA[i11].getHeight() / (z8 ? 8 : 12));
                sb.append(" mm\r\n");
                t(sb.toString().getBytes("GB18030"));
                String str = "GAP " + i8 + " mm,0 mm\r\n";
                if (z7 && i11 == bitmapArrA.length - 1) {
                    t("SET CUTTER 1\r\n".getBytes("GB18030"));
                } else {
                    t("SET CUTTER OFF\r\n".getBytes("GB18030"));
                }
                t(str.getBytes("GB18030"));
                t("CLS\r\n".getBytes("GB18030"));
                if (z9) {
                    t(h.d(bitmapArrA[i11]));
                } else {
                    t(h.c(bitmapArrA[i11]));
                }
                t("\r\nPRINT 1\r\n".getBytes("GB18030"));
                if (i11 == bitmapArrA.length - 1) {
                    return true;
                }
            }
        } else {
            int i12 = 0;
            while (i12 < bitmapArrA.length) {
                List listH = h(bitmapArrA[i12], i9);
                for (int i13 = i10; i13 < listH.size(); i13++) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("\r\nSIZE ");
                    sb2.append(((Bitmap) listH.get(i13)).getWidth() / (z8 ? 8 : 12));
                    sb2.append(" mm,");
                    sb2.append(((Bitmap) listH.get(i13)).getHeight() / (z8 ? 8 : 12));
                    sb2.append(" mm\r\n");
                    t(sb2.toString().getBytes("GB18030"));
                    if (z7 && i13 == listH.size() - 1 && i12 == bitmapArrA.length - 1) {
                        t("SET CUTTER 1\r\n".getBytes("GB18030"));
                    } else {
                        t("SET CUTTER OFF\r\n".getBytes("GB18030"));
                    }
                    t("GAP 0 mm,0 mm\r\n".getBytes("GB18030"));
                    t("CLS\r\n".getBytes("GB18030"));
                    if (z9) {
                        t(h.d((Bitmap) listH.get(i13)));
                    } else {
                        t(h.c((Bitmap) listH.get(i13)));
                    }
                    t("\r\nPRINT 1\r\n".getBytes("GB18030"));
                }
                if (i12 == bitmapArrA.length - 1) {
                    listH.clear();
                    return true;
                }
                i12++;
                i10 = 0;
            }
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        android.util.Log.e(d3.d.f7230r, "Interrupt transmission");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean t(byte[] r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.f7235h     // Catch: java.lang.Throwable -> L60
            java.util.List r7 = e3.i.c(r7, r0)     // Catch: java.lang.Throwable -> L60
            r0 = 0
            r1 = r0
        L9:
            r2 = 1
            int r3 = r7.size()     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            if (r1 >= r3) goto L4e
            boolean r3 = r6.f7237j     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            if (r3 == 0) goto L25
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Thread.sleep(r3)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            java.lang.String r3 = d3.d.f7230r     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            java.lang.String r4 = "Waiting to send.."
            android.util.Log.e(r3, r4)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            goto L43
        L21:
            r0 = move-exception
            goto L7d
        L23:
            r3 = move-exception
            goto L66
        L25:
            java.io.OutputStream r3 = r6.f7229c     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            java.lang.Object r4 = r7.get(r1)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            byte[] r4 = (byte[]) r4     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            java.lang.Object r5 = r7.get(r1)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            int r5 = r5.length     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            r3.write(r4, r0, r5)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            java.io.OutputStream r3 = r6.f7229c     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            r3.flush()     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            int r1 = r1 + 1
            r3 = 10
            java.lang.Thread.sleep(r3)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
        L43:
            boolean r3 = r6.f7236i     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            if (r3 != 0) goto L9
            java.lang.String r3 = d3.d.f7230r     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
            java.lang.String r4 = "Interrupt transmission"
            android.util.Log.e(r3, r4)     // Catch: java.lang.Throwable -> L21 java.lang.InterruptedException -> L23
        L4e:
            int r3 = r7.size()     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L62
            r7.clear()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = d3.d.f7230r     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "send success"
            android.util.Log.e(r7, r0)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r6)
            return r2
        L60:
            r7 = move-exception
            goto L93
        L62:
            r7.clear()     // Catch: java.lang.Throwable -> L60
            goto L7b
        L66:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L21
            int r3 = r7.size()     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L62
            r7.clear()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = d3.d.f7230r     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "send success"
            android.util.Log.e(r7, r0)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r6)
            return r2
        L7b:
            monitor-exit(r6)
            return r0
        L7d:
            int r3 = r7.size()     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L8f
            r7.clear()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = d3.d.f7230r     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = "send success"
            android.util.Log.e(r7, r0)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r6)
            return r2
        L8f:
            r7.clear()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L93:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.d.t(byte[]):boolean");
    }
}
