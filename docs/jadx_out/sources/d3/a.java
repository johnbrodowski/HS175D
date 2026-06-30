package d3;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import e3.i;
import e3.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Vector;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class a extends d3.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f7166s = "a";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final UUID f7167t = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BluetoothDevice f7169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BluetoothSocket f7170f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f7172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e3.b f7173i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e3.c f7175k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7178n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b3.a f7181q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BluetoothAdapter f7168d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7171g = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f7174j = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f7176l = new byte[128];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7177m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h f7179o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f7180p = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ByteArrayOutputStream f7182r = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: d3.a$a, reason: collision with other inner class name */
    class RunnableC0055a implements Runnable {
        RunnableC0055a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f7173i.i();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f7173i.R();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f7173i.r(a.this.f7181q);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f7173i.y();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f7173i.P();
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f7173i.P();
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7189a;

        static {
            int[] iArr = new int[e3.c.values().length];
            f7189a = iArr;
            try {
                iArr[e3.c.ESC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7189a[e3.c.TSC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7189a[e3.c.CPCL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class h extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7190a = true;

        /* JADX INFO: renamed from: d3.a$h$a, reason: collision with other inner class name */
        class RunnableC0056a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f7192a;

            RunnableC0056a(byte[] bArr) {
                this.f7192a = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f7173i.Q(this.f7192a);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e3.g.b(a.f7166s, "断开连接");
                a.this.f7173i.P();
            }
        }

        public h() {
        }

        public void a() {
            this.f7190a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f7190a) {
                try {
                    e3.g.b(a.f7166s, "读数据...");
                    a aVar = a.this;
                    aVar.f7171g = aVar.f7228b.read(aVar.f7176l);
                    e3.g.b(a.f7166s, "len..." + a.this.f7171g);
                    if (a.this.f7171g > 0) {
                        synchronized (a.this.f7180p) {
                            byte[] bArrD = i.d(a.this.f7176l, 0, a.this.f7171g);
                            a.this.f7182r.write(bArrD);
                            a.this.f7180p.notifyAll();
                            Thread.sleep(10L);
                            j.a(new RunnableC0056a(bArrD));
                        }
                    }
                } catch (Exception unused) {
                    a.this.f7177m = false;
                    if (a.this.f7173i != null) {
                        j.a(new b());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public a(b3.a aVar) {
        this.f7175k = null;
        this.f7178n = false;
        this.f7181q = null;
        if (aVar != null) {
            this.f7181q = aVar;
            this.f7172h = aVar.g();
            this.f7173i = aVar.b();
            this.f7175k = aVar.c();
            this.f7178n = aVar.k();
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
        if (this.f7173i != null) {
            j.a(new d());
        }
    }

    private void t(e3.c cVar) {
        this.f7175k = cVar;
        this.f7181q.m(cVar);
        if (this.f7173i != null) {
            j.a(new c());
        }
    }

    @Override // d3.c
    public synchronized boolean a() {
        try {
            try {
                this.f7181q = null;
                this.f7177m = false;
                this.f7175k = null;
                if (this.f7168d != null) {
                    this.f7168d = null;
                }
                h hVar = this.f7179o;
                if (hVar != null) {
                    hVar.a();
                    this.f7179o.interrupt();
                    this.f7179o = null;
                }
                BluetoothSocket bluetoothSocket = this.f7170f;
                if (bluetoothSocket != null) {
                    bluetoothSocket.close();
                }
                if (this.f7169e != null) {
                    this.f7169e = null;
                }
                InputStream inputStream = this.f7228b;
                if (inputStream != null) {
                    inputStream.close();
                }
                OutputStream outputStream = this.f7229c;
                if (outputStream != null) {
                    outputStream.close();
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f7182r;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                this.f7172h = null;
                e3.g.b(f7166s, "close success");
            } catch (IOException e8) {
                e3.g.b(f7166s, "close error" + e8);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // d3.c
    public e3.c b() {
        return this.f7175k;
    }

    @Override // d3.c
    public boolean c() {
        return this.f7177m;
    }

    @Override // d3.c
    public int d(e3.c cVar) throws IOException {
        int size;
        int i7;
        if (cVar == null) {
            return -1;
        }
        synchronized (this.f7180p) {
            try {
                if (this.f7182r.size() > 0) {
                    this.f7182r.reset();
                }
            } finally {
            }
        }
        int i8 = g.f7189a[cVar.ordinal()];
        if (i8 == 1) {
            u(new byte[]{16, 4, 2});
        } else if (i8 == 2) {
            u(new byte[]{27, 33, Utf8.REPLACEMENT_BYTE, 13, 10});
        } else if (i8 == 3) {
            u(new byte[]{27, 104});
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
        byte[] byteArray = null;
        if (this.f7179o == null) {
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
            synchronized (this.f7180p) {
                while (this.f7182r.size() == 0 && jUptimeMillis > SystemClock.uptimeMillis()) {
                    try {
                        this.f7180p.wait(500L);
                    } catch (InterruptedException unused2) {
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f7182r;
                if (byteArrayOutputStream == null || byteArrayOutputStream.size() <= 0) {
                    size = 0;
                } else {
                    size = this.f7182r.size();
                    byteArray = this.f7182r.toByteArray();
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
        int i9 = g.f7189a[cVar.ordinal()];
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
    }

    @Override // d3.c
    public boolean e() {
        String str = f7166s;
        e3.g.b(str, "try to open connect printer");
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.f7168d = defaultAdapter;
        if (defaultAdapter == null) {
            throw new RuntimeException("The device does not support Bluetooth！");
        }
        if (defaultAdapter.isDiscovering()) {
            this.f7168d.cancelDiscovery();
        }
        if (!this.f7168d.isEnabled()) {
            e3.g.b(str, "Bluetooth is not turned on...");
            return false;
        }
        try {
            if (this.f7173i != null) {
                j.a(new RunnableC0055a());
            }
            if (!BluetoothAdapter.checkBluetoothAddress(this.f7172h)) {
                new RuntimeException("Bluetooth address is invalid");
                s();
                return false;
            }
            BluetoothDevice remoteDevice = this.f7168d.getRemoteDevice(this.f7172h);
            this.f7169e = remoteDevice;
            this.f7181q.l(remoteDevice.getName());
            if (this.f7178n) {
                this.f7170f = this.f7169e.createRfcommSocketToServiceRecord(f7167t);
            } else {
                this.f7170f = this.f7169e.createInsecureRfcommSocketToServiceRecord(f7167t);
            }
            this.f7170f.connect();
            this.f7228b = this.f7170f.getInputStream();
            this.f7229c = this.f7170f.getOutputStream();
            this.f7177m = true;
            if (this.f7173i != null) {
                e3.c cVar = this.f7175k;
                if (cVar == null) {
                    j.a(new b());
                    q();
                } else {
                    t(cVar);
                }
            }
            h hVar = new h();
            this.f7179o = hVar;
            hVar.start();
            return true;
        } catch (IOException unused) {
            s();
            return false;
        }
    }

    @Override // d3.c
    public boolean f(Vector vector) {
        if (this.f7170f != null && this.f7229c != null) {
            try {
                if (vector != null) {
                    try {
                        Log.e(f7166s, "send\r\n" + vector.size() + "\t" + i.a(i.b(vector)));
                        this.f7229c.write(i.b(vector), 0, vector.size());
                        this.f7229c.flush();
                        vector.clear();
                        return true;
                    } catch (IOException e8) {
                        Log.e(f7166s, "Exception occur while sending data to printer: ", e8);
                        this.f7177m = false;
                        if (this.f7173i != null) {
                            j.a(new f());
                        }
                        throw e8;
                    }
                }
            } catch (Throwable th) {
                vector.clear();
                throw th;
            }
        }
        return false;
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
        if (this.f7170f == null || (outputStream = this.f7229c) == null || bArr == null) {
            return false;
        }
        try {
            outputStream.write(bArr, 0, bArr.length);
            this.f7229c.flush();
            return true;
        } catch (IOException e8) {
            Log.e(f7166s, "Exception occur while sending data immediately: ", e8);
            this.f7177m = false;
            if (this.f7173i != null) {
                j.a(new e());
            }
            throw e8;
        }
    }
}
