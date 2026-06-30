package d3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import e3.j;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class b extends d3.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f7195s = "b";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Socket f7196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InetAddress f7197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SocketAddress f7200h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e3.c f7202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e3.b f7203k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7206n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b3.a f7207o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f7201i = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i f7204l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h f7205m = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f7208p = new byte[128];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f7209q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ByteArrayOutputStream f7210r = new ByteArrayOutputStream();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f7203k.i();
        }
    }

    /* JADX INFO: renamed from: d3.b$b, reason: collision with other inner class name */
    class RunnableC0057b implements Runnable {
        RunnableC0057b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f7203k.R();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f7203k.r(b.this.f7207o);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f7203k.y();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f7203k.P();
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f7203k.P();
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7217a;

        static {
            int[] iArr = new int[e3.c.values().length];
            f7217a = iArr;
            try {
                iArr[e3.c.ESC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7217a[e3.c.TSC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7217a[e3.c.CPCL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class h extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7218a = true;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f7220a;

            a(byte[] bArr) {
                this.f7220a = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f7203k.Q(this.f7220a);
            }
        }

        /* JADX INFO: renamed from: d3.b$h$b, reason: collision with other inner class name */
        class RunnableC0058b implements Runnable {
            RunnableC0058b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e3.g.b(b.f7195s, "断开连接");
                b.this.f7203k.P();
            }
        }

        public h() {
        }

        public void a() {
            this.f7218a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f7218a) {
                try {
                    e3.g.b(b.f7195s, "读数据...");
                    b bVar = b.this;
                    bVar.f7201i = bVar.f7228b.read(bVar.f7208p);
                    e3.g.b(b.f7195s, "len..." + b.this.f7201i);
                    b bVar2 = b.this;
                    if (bVar2.f7201i > 0) {
                        synchronized (bVar2.f7209q) {
                            byte[] bArrD = e3.i.d(b.this.f7208p, 0, b.this.f7201i);
                            b.this.f7210r.write(bArrD);
                            b.this.f7209q.notifyAll();
                            Thread.sleep(10L);
                            j.a(new a(bArrD));
                        }
                    }
                } catch (Exception unused) {
                    if (b.this.f7203k != null) {
                        j.a(new RunnableC0058b());
                        return;
                    }
                    return;
                }
            }
        }
    }

    class i extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7223a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Process f7224b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e3.g.a("onDisconnect...");
                b.this.f7203k.P();
            }
        }

        public i() {
        }

        public void a() {
            this.f7223a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f7223a) {
                try {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                    try {
                        try {
                            Process processExec = Runtime.getRuntime().exec("ping -c 2 -w 2 " + b.this.f7198f);
                            this.f7224b = processExec;
                            InputStream inputStream = processExec.getInputStream();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    stringBuffer.append(line);
                                }
                            }
                            inputStream.close();
                            bufferedReader.close();
                            if (stringBuffer.toString().indexOf("100%") != -1 || stringBuffer.toString().equals("")) {
                                b.this.f7206n = false;
                                if (b.this.f7203k != null) {
                                    if (b.this.f7204l != null) {
                                        b.this.f7204l.a();
                                    }
                                    j.a(new a());
                                }
                            } else {
                                e3.g.a("connecting...");
                            }
                        } catch (Throwable th) {
                            this.f7224b.destroy();
                            throw th;
                        }
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                    this.f7224b.destroy();
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    public b(b3.a aVar) {
        this.f7202j = null;
        this.f7203k = null;
        if (aVar != null) {
            this.f7207o = aVar;
            this.f7198f = aVar.f();
            this.f7199g = aVar.h();
            this.f7203k = aVar.b();
            this.f7202j = aVar.c();
        }
    }

    public static List h(Bitmap bitmap, int i7) {
        ArrayList arrayList = new ArrayList();
        int height = bitmap.getHeight() % i7;
        int i8 = 0;
        while (i8 < bitmap.getHeight() - (bitmap.getHeight() % i7)) {
            arrayList.add(r(bitmap, i8, i7));
            i8 += i7;
        }
        if (height > 0) {
            arrayList.add(r(bitmap, bitmap.getHeight() - (bitmap.getHeight() % i7), bitmap.getHeight() % i7));
        }
        return arrayList;
    }

    private void q() {
        e3.c cVar = e3.c.ESC;
        if (d(cVar) != -1) {
            t(cVar);
            return;
        }
        e3.c cVar2 = e3.c.CPCL;
        if (d(cVar2) != -1) {
            t(cVar2);
            return;
        }
        e3.c cVar3 = e3.c.TSC;
        if (d(cVar3) == -1) {
            s();
        } else {
            t(cVar3);
        }
    }

    public static Bitmap r(Bitmap bitmap, int i7, int i8) {
        int width = bitmap.getWidth();
        Log.e(String.valueOf(width), String.valueOf(bitmap.getHeight()));
        return Bitmap.createBitmap(bitmap, 0, i7, width, i8, (Matrix) null, false);
    }

    private void s() {
        if (this.f7203k != null) {
            j.a(new d());
        }
    }

    private void t(e3.c cVar) {
        this.f7202j = cVar;
        this.f7207o.m(cVar);
        if (this.f7203k != null) {
            j.a(new c());
        }
    }

    @Override // d3.c
    public synchronized boolean a() {
        try {
            try {
                this.f7207o = null;
                this.f7206n = false;
                this.f7202j = null;
                i iVar = this.f7204l;
                if (iVar != null) {
                    iVar.a();
                    this.f7204l.interrupt();
                    this.f7204l = null;
                }
                h hVar = this.f7205m;
                if (hVar != null) {
                    hVar.a();
                    this.f7205m.interrupt();
                    this.f7205m = null;
                }
                OutputStream outputStream = this.f7229c;
                if (outputStream != null) {
                    outputStream.flush();
                    this.f7229c.close();
                }
                InputStream inputStream = this.f7228b;
                if (inputStream != null) {
                    inputStream.close();
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f7210r;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                Socket socket = this.f7196d;
                if (socket != null) {
                    socket.close();
                    this.f7196d = null;
                }
            } catch (IOException e8) {
                Log.e(f7195s, "Close port error!", e8);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // d3.c
    public e3.c b() {
        return this.f7202j;
    }

    @Override // d3.c
    public boolean c() {
        return this.f7206n;
    }

    @Override // d3.c
    public int d(e3.c cVar) throws IOException {
        int size;
        int i7;
        if (cVar == null) {
            return -1;
        }
        if (this.f7228b == null) {
            throw new IOException("Please connect Printer first...");
        }
        synchronized (this.f7209q) {
            try {
                if (this.f7210r.size() > 0) {
                    this.f7210r.reset();
                }
            } finally {
            }
        }
        synchronized (this) {
            try {
                int i8 = g.f7217a[cVar.ordinal()];
                if (i8 == 1) {
                    u(new byte[]{16, 4, 2});
                } else if (i8 == 2) {
                    u(new byte[]{27, 33, Utf8.REPLACEMENT_BYTE, 13, 10});
                } else if (i8 == 3) {
                    u(new byte[]{27, 104});
                }
                long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
                byte[] byteArray = null;
                if (this.f7205m == null) {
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
                    synchronized (this.f7209q) {
                        while (this.f7210r.size() == 0 && jUptimeMillis > SystemClock.uptimeMillis()) {
                            try {
                                this.f7209q.wait(500L);
                            } catch (InterruptedException unused2) {
                            }
                        }
                        ByteArrayOutputStream byteArrayOutputStream = this.f7210r;
                        if (byteArrayOutputStream == null || byteArrayOutputStream.size() <= 0) {
                            size = 0;
                        } else {
                            size = this.f7210r.size();
                            byteArray = this.f7210r.toByteArray();
                        }
                    }
                    if (byteArray != null) {
                        e3.g.a("model length" + size + "\thex:\t" + e3.f.a(byteArray));
                    }
                    i7 = size;
                }
                if (i7 <= 0) {
                    return -1;
                }
                int i9 = g.f7217a[cVar.ordinal()];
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
                    if ((b9 & 2) > 0) {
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
                }
                return byteArray[0] & 255;
            } finally {
            }
        }
    }

    @Override // d3.c
    public boolean e() {
        try {
            if (this.f7203k != null) {
                j.a(new a());
            }
            this.f7196d = new Socket();
            this.f7197e = InetAddress.getByName(this.f7198f);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f7197e, this.f7199g);
            this.f7200h = inetSocketAddress;
            this.f7196d.connect(inetSocketAddress, 10000);
            this.f7228b = this.f7196d.getInputStream();
            this.f7229c = this.f7196d.getOutputStream();
            if (this.f7203k != null) {
                e3.c cVar = this.f7202j;
                if (cVar == null) {
                    j.a(new RunnableC0057b());
                    q();
                } else {
                    t(cVar);
                }
            }
            this.f7206n = true;
            h hVar = new h();
            this.f7205m = hVar;
            hVar.start();
            i iVar = new i();
            this.f7204l = iVar;
            iVar.start();
            return true;
        } catch (UnknownHostException e8) {
            Log.e(f7195s, e8.getMessage());
            s();
            return false;
        } catch (IOException e9) {
            e9.printStackTrace();
            Log.e(f7195s, e9.getMessage());
            s();
            return false;
        }
    }

    @Override // d3.c
    public boolean f(Vector vector) {
        try {
            try {
                if (this.f7196d == null || this.f7229c == null || vector.size() <= 0) {
                    return false;
                }
                this.f7229c.write(e3.i.b(vector), 0, vector.size());
                this.f7229c.flush();
                vector.clear();
                return true;
            } catch (IOException e8) {
                Log.e(f7195s, "EthernetPort.class writeDataImmediately method error!", e8);
                this.f7206n = false;
                if (this.f7203k != null) {
                    j.a(new e());
                }
                throw e8;
            }
        } finally {
            vector.clear();
        }
        vector.clear();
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
        Bitmap[] bitmapArrA = e3.h.a(file, i7);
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
                u(sb.toString().getBytes("GB18030"));
                String str = "GAP " + i8 + " mm,0 mm\r\n";
                if (z7 && i11 == bitmapArrA.length - 1) {
                    u("SET CUTTER 1\r\n".getBytes("GB18030"));
                } else {
                    u("SET CUTTER OFF\r\n".getBytes("GB18030"));
                }
                u(str.getBytes("GB18030"));
                u("CLS\r\n".getBytes("GB18030"));
                if (z9) {
                    u(e3.h.d(bitmapArrA[i11]));
                } else {
                    u(e3.h.c(bitmapArrA[i11]));
                }
                u("\r\nPRINT 1\r\n".getBytes("GB18030"));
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
                    u(sb2.toString().getBytes("GB18030"));
                    if (z7 && i13 == listH.size() - 1 && i12 == bitmapArrA.length - 1) {
                        u("SET CUTTER 1\r\n".getBytes("GB18030"));
                    } else {
                        u("SET CUTTER OFF\r\n".getBytes("GB18030"));
                    }
                    u("GAP 0 mm,0 mm\r\n".getBytes("GB18030"));
                    u("CLS\r\n".getBytes("GB18030"));
                    if (z9) {
                        u(e3.h.d((Bitmap) listH.get(i13)));
                    } else {
                        u(e3.h.c((Bitmap) listH.get(i13)));
                    }
                    u("\r\nPRINT 1\r\n".getBytes("GB18030"));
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

    public boolean u(byte[] bArr) throws IOException {
        OutputStream outputStream;
        try {
            if (this.f7196d == null || (outputStream = this.f7229c) == null || bArr == null || bArr.length <= 0) {
                return false;
            }
            outputStream.write(bArr, 0, bArr.length);
            this.f7229c.flush();
            return true;
        } catch (IOException e8) {
            Log.e(f7195s, "EthernetPort.class writeDataImmediately method error!", e8);
            this.f7206n = false;
            if (this.f7203k != null) {
                j.a(new f());
            }
            throw e8;
        }
    }
}
