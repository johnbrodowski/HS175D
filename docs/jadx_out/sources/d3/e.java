package d3;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import e3.h;
import e3.i;
import e3.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class e extends d3.c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f7255v = "e";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UsbDevice f7256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UsbManager f7257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f7258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private UsbDeviceConnection f7259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private UsbInterface f7260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private UsbEndpoint f7261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private UsbEndpoint f7262j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e3.c f7265m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e3.b f7266n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b3.a f7267o;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PendingIntent f7273u;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7263k = 64;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7264l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f7268p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ByteArrayOutputStream f7269q = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f7270r = new byte[128];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g f7271s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private BroadcastReceiver f7272t = new a();

    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: d3.e$a$a, reason: collision with other inner class name */
        class RunnableC0060a implements Runnable {
            RunnableC0060a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.e();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f7266n.P();
            }
        }

        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.d(getClass().getName(), action);
            if (!"com.android.example.USB_PERMISSION".equals(action)) {
                if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                    Log.e(e.f7255v, "USB Device Detached");
                    if (!((UsbDevice) intent.getParcelableExtra("device")).equals(e.this.f7256d) || e.this.f7266n == null) {
                        return;
                    }
                    j.a(new b());
                    return;
                }
                return;
            }
            synchronized (this) {
                try {
                    e.this.f7256d = (UsbDevice) intent.getParcelableExtra("device");
                    if (intent.getBooleanExtra("permission", false)) {
                        Log.e(e.f7255v, "Allow USB Permission");
                        new Thread(new RunnableC0060a()).start();
                    } else {
                        Log.e(e.f7255v, "permission denied for accessory ");
                        e.this.v();
                    }
                } finally {
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f7266n.i();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f7266n.r(e.this.f7267o);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f7266n.r(e.this.f7267o);
        }
    }

    /* JADX INFO: renamed from: d3.e$e, reason: collision with other inner class name */
    class RunnableC0061e implements Runnable {
        RunnableC0061e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f7266n.y();
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7281a;

        static {
            int[] iArr = new int[e3.c.values().length];
            f7281a = iArr;
            try {
                iArr[e3.c.ESC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7281a[e3.c.TSC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7281a[e3.c.CPCL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class g extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7282a = true;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f7284a;

            a(byte[] bArr) {
                this.f7284a = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f7266n.Q(this.f7284a);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e3.g.b(e.f7255v, "断开连接");
                e.this.f7266n.P();
            }
        }

        public g() {
        }

        public void a() {
            this.f7282a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int iBulkTransfer;
            while (this.f7282a) {
                try {
                    if (e.this.f7259g != null && (iBulkTransfer = e.this.f7259g.bulkTransfer(e.this.f7261i, e.this.f7270r, e.this.f7270r.length, 2000)) > 0) {
                        synchronized (e.this.f7268p) {
                            byte[] bArrD = i.d(e.this.f7270r, 0, iBulkTransfer);
                            e.this.f7269q.write(bArrD);
                            e.this.f7268p.notifyAll();
                            Thread.sleep(10L);
                            j.a(new a(bArrD));
                        }
                    }
                } catch (Exception unused) {
                    if (e.this.f7266n != null) {
                        j.a(new b());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public e(b3.a aVar) {
        this.f7265m = null;
        this.f7267o = null;
        if (aVar != null) {
            this.f7267o = aVar;
            this.f7258f = aVar.e();
            this.f7256d = aVar.j();
            this.f7266n = aVar.b();
            this.f7265m = aVar.c();
            u(this.f7258f);
        }
    }

    public static List h(Bitmap bitmap, int i7) {
        ArrayList arrayList = new ArrayList();
        int height = bitmap.getHeight() % i7;
        int i8 = 0;
        while (i8 < bitmap.getHeight() - (bitmap.getHeight() % i7)) {
            arrayList.add(t(bitmap, i8, i7));
            i8 += i7;
        }
        if (height > 0) {
            arrayList.add(t(bitmap, bitmap.getHeight() - (bitmap.getHeight() % i7), bitmap.getHeight() % i7));
        }
        return arrayList;
    }

    private void s() {
        e3.c cVar = e3.c.ESC;
        if (d(cVar) != -1) {
            w(cVar);
            return;
        }
        e3.c cVar2 = e3.c.CPCL;
        if (d(cVar2) != -1) {
            w(cVar2);
            return;
        }
        e3.c cVar3 = e3.c.TSC;
        if (d(cVar3) == -1) {
            v();
        } else {
            w(cVar3);
        }
    }

    public static Bitmap t(Bitmap bitmap, int i7, int i8) {
        int width = bitmap.getWidth();
        Log.e(String.valueOf(width), String.valueOf(bitmap.getHeight()));
        return Bitmap.createBitmap(bitmap, 0, i7, width, i8, (Matrix) null, false);
    }

    private void u(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.android.example.USB_PERMISSION");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            context.registerReceiver(this.f7272t, intentFilter);
        } catch (Exception e8) {
            e3.g.a(e8.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (this.f7266n != null) {
            j.a(new RunnableC0061e());
        }
    }

    private void w(e3.c cVar) {
        this.f7265m = cVar;
        this.f7267o.m(cVar);
        if (this.f7266n != null) {
            j.a(new d());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[Catch: all -> 0x0015, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000d, B:13:0x0032, B:15:0x003b, B:16:0x0045, B:18:0x004b, B:19:0x004d, B:21:0x0051, B:22:0x0053, B:24:0x0057, B:26:0x005b, B:12:0x0018), top: B:34:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b A[Catch: all -> 0x0015, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000d, B:13:0x0032, B:15:0x003b, B:16:0x0045, B:18:0x004b, B:19:0x004d, B:21:0x0051, B:22:0x0053, B:24:0x0057, B:26:0x005b, B:12:0x0018), top: B:34:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051 A[Catch: all -> 0x0015, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000d, B:13:0x0032, B:15:0x003b, B:16:0x0045, B:18:0x004b, B:19:0x004d, B:21:0x0051, B:22:0x0053, B:24:0x0057, B:26:0x005b, B:12:0x0018), top: B:34:0x0001, inners: #1 }] */
    @Override // d3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a() {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = d3.e.f7255v     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = "close"
            android.util.Log.e(r0, r1)     // Catch: java.lang.Throwable -> L15
            r0 = 0
            android.content.BroadcastReceiver r1 = r5.f7272t     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            if (r1 == 0) goto L32
            android.content.Context r2 = r5.f7258f     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            r2.unregisterReceiver(r1)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            r5.f7272t = r0     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            goto L32
        L15:
            r0 = move-exception
            goto L70
        L17:
            r1 = move-exception
            java.lang.String r2 = d3.e.f7255v     // Catch: java.lang.Throwable -> L15
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15
            r3.<init>()     // Catch: java.lang.Throwable -> L15
            java.lang.String r4 = "close"
            r3.append(r4)     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L15
            r3.append(r1)     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L15
            android.util.Log.e(r2, r1)     // Catch: java.lang.Throwable -> L15
        L32:
            r5.f7267o = r0     // Catch: java.lang.Throwable -> L15
            r1 = 0
            r5.f7264l = r1     // Catch: java.lang.Throwable -> L15
            d3.e$g r2 = r5.f7271s     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L45
            r2.a()     // Catch: java.lang.Throwable -> L15
            d3.e$g r2 = r5.f7271s     // Catch: java.lang.Throwable -> L15
            r2.interrupt()     // Catch: java.lang.Throwable -> L15
            r5.f7271s = r0     // Catch: java.lang.Throwable -> L15
        L45:
            r5.f7265m = r0     // Catch: java.lang.Throwable -> L15
            android.hardware.usb.UsbManager r2 = r5.f7257e     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L4d
            r5.f7257e = r0     // Catch: java.lang.Throwable -> L15
        L4d:
            android.hardware.usb.UsbDevice r2 = r5.f7256d     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L53
            r5.f7256d = r0     // Catch: java.lang.Throwable -> L15
        L53:
            android.hardware.usb.UsbInterface r2 = r5.f7260h     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L6e
            android.hardware.usb.UsbDeviceConnection r3 = r5.f7259g     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L6e
            r3.releaseInterface(r2)     // Catch: java.lang.Throwable -> L15
            android.hardware.usb.UsbDeviceConnection r1 = r5.f7259g     // Catch: java.lang.Throwable -> L15
            r1.close()     // Catch: java.lang.Throwable -> L15
            r5.f7259g = r0     // Catch: java.lang.Throwable -> L15
            r5.f7260h = r0     // Catch: java.lang.Throwable -> L15
            r5.f7261i = r0     // Catch: java.lang.Throwable -> L15
            r5.f7262j = r0     // Catch: java.lang.Throwable -> L15
            monitor-exit(r5)
            r0 = 1
            return r0
        L6e:
            monitor-exit(r5)
            return r1
        L70:
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.e.a():boolean");
    }

    @Override // d3.c
    public e3.c b() {
        return this.f7265m;
    }

    @Override // d3.c
    public boolean c() {
        return this.f7264l;
    }

    @Override // d3.c
    public int d(e3.c cVar) throws IOException {
        int size;
        int iBulkTransfer;
        if (this.f7262j == null || this.f7261i == null) {
            throw new IOException("Please connect Printer First...");
        }
        if (cVar == null) {
            return -1;
        }
        synchronized (this.f7268p) {
            try {
                if (this.f7269q.size() > 0) {
                    this.f7269q.reset();
                }
            } finally {
            }
        }
        synchronized (this) {
            try {
                int i7 = f.f7281a[cVar.ordinal()];
                if (i7 == 1) {
                    this.f7259g.bulkTransfer(this.f7262j, new byte[]{16, 4, 2}, 3, 1000);
                } else if (i7 == 2) {
                    this.f7259g.bulkTransfer(this.f7262j, new byte[]{27, 33, Utf8.REPLACEMENT_BYTE, 13, 10}, 5, 1000);
                } else if (i7 == 3) {
                    this.f7259g.bulkTransfer(this.f7262j, new byte[]{27, 104}, 2, 1000);
                }
                long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
                byte[] byteArray = new byte[1];
                if (this.f7271s == null) {
                    do {
                        UsbEndpoint usbEndpoint = this.f7261i;
                        if (usbEndpoint == null) {
                            throw new IOException("Please connect Printer first...");
                        }
                        iBulkTransfer = this.f7259g.bulkTransfer(usbEndpoint, byteArray, 1, 2000);
                        if (iBulkTransfer > 0) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused) {
                        }
                    } while (jUptimeMillis > SystemClock.uptimeMillis());
                } else {
                    synchronized (this.f7268p) {
                        while (this.f7269q.size() == 0 && jUptimeMillis > SystemClock.uptimeMillis()) {
                            try {
                                this.f7268p.wait(500L);
                            } catch (InterruptedException unused2) {
                            }
                        }
                        ByteArrayOutputStream byteArrayOutputStream = this.f7269q;
                        if (byteArrayOutputStream == null || byteArrayOutputStream.size() <= 0) {
                            size = -1;
                        } else {
                            size = this.f7269q.size();
                            byteArray = this.f7269q.toByteArray();
                        }
                    }
                    if (byteArray != null) {
                        e3.g.a("model length" + size + "\thex:\t" + e3.f.a(byteArray));
                    }
                    iBulkTransfer = size;
                }
                if (iBulkTransfer <= 0) {
                    return -1;
                }
                e3.g.b(f7255v, "printer data return : " + i.a(byteArray));
                int i8 = f.f7281a[cVar.ordinal()];
                if (i8 == 1) {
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
                } else if (i8 == 2) {
                    byte b9 = byteArray[0];
                    if ((b9 & 32) > 0) {
                        return 1;
                    }
                    if (b9 == 0) {
                        return 0;
                    }
                    if ((1 & b9) > 0) {
                        return -3;
                    }
                    if ((b9 & 4) > 0) {
                        return -2;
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
                } else if (i8 == 3) {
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
        if (this.f7257e == null) {
            this.f7257e = (UsbManager) this.f7258f.getSystemService("usb");
        }
        if (this.f7256d != null) {
            if (this.f7266n != null) {
                j.a(new b());
            }
            if (this.f7257e.hasPermission(this.f7256d)) {
                int interfaceCount = this.f7256d.getInterfaceCount();
                UsbInterface usbInterface = null;
                for (int i7 = 0; i7 < interfaceCount; i7++) {
                    usbInterface = this.f7256d.getInterface(i7);
                    if (usbInterface.getInterfaceClass() == 7) {
                        break;
                    }
                }
                if (usbInterface != null) {
                    this.f7260h = usbInterface;
                    this.f7259g = null;
                    UsbDeviceConnection usbDeviceConnectionOpenDevice = this.f7257e.openDevice(this.f7256d);
                    this.f7259g = usbDeviceConnectionOpenDevice;
                    if (usbDeviceConnectionOpenDevice != null && usbDeviceConnectionOpenDevice.claimInterface(usbInterface, true)) {
                        for (int i8 = 0; i8 < usbInterface.getEndpointCount(); i8++) {
                            UsbEndpoint endpoint = usbInterface.getEndpoint(i8);
                            if (endpoint.getType() == 2) {
                                if (endpoint.getDirection() == 0) {
                                    this.f7262j = endpoint;
                                } else {
                                    this.f7261i = endpoint;
                                }
                            }
                        }
                    }
                }
                if (this.f7262j != null && this.f7261i != null) {
                    try {
                        if (this.f7265m == null) {
                            s();
                        } else if (this.f7266n != null) {
                            j.a(new c());
                        }
                    } catch (IOException unused) {
                        v();
                    }
                    g gVar = new g();
                    this.f7271s = gVar;
                    gVar.start();
                    this.f7264l = true;
                    return true;
                }
                v();
            } else {
                Log.e(f7255v, "USB is not permission");
                PendingIntent broadcast = PendingIntent.getBroadcast(this.f7258f, 0, new Intent("com.android.example.USB_PERMISSION"), 0);
                this.f7273u = broadcast;
                this.f7257e.requestPermission(this.f7256d, broadcast);
            }
        } else {
            Log.e(f7255v, "USB devices is null");
            v();
        }
        return false;
    }

    @Override // d3.c
    public boolean f(Vector vector) throws IOException {
        if (vector == null) {
            throw new RuntimeException("data is empty");
        }
        if (this.f7259g == null) {
            throw new IOException("no connect");
        }
        byte[] bArrB = i.b(vector);
        List listC = i.c(bArrB, this.f7263k);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= listC.size()) {
                break;
            }
            int iBulkTransfer = this.f7259g.bulkTransfer(this.f7262j, (byte[]) listC.get(i7), ((byte[]) listC.get(i7)).length, 1000);
            String str = f7255v;
            Log.e(str, "send result" + iBulkTransfer);
            if (iBulkTransfer > 0) {
                i8 += iBulkTransfer;
                i7++;
            } else {
                Log.e(str, "send error");
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
            if (!this.f7264l) {
                Log.e(f7255v, "Interrupt transmission");
                break;
            }
        }
        vector.clear();
        listC.clear();
        if (i8 != bArrB.length) {
            return false;
        }
        Log.e(f7255v, "send success");
        return true;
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
                x(sb.toString().getBytes("GB18030"));
                String str = "GAP " + i8 + " mm,0 mm\r\n";
                if (z7 && i11 == bitmapArrA.length - 1) {
                    x("SET CUTTER 1\r\n".getBytes("GB18030"));
                } else {
                    x("SET CUTTER OFF\r\n".getBytes("GB18030"));
                }
                x(str.getBytes("GB18030"));
                x("CLS\r\n".getBytes("GB18030"));
                if (z9) {
                    x(h.d(bitmapArrA[i11]));
                } else {
                    x(h.c(bitmapArrA[i11]));
                }
                x("\r\nPRINT 1\r\n".getBytes("GB18030"));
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
                    x(sb2.toString().getBytes("GB18030"));
                    if (z7 && i13 == listH.size() - 1 && i12 == bitmapArrA.length - 1) {
                        x("SET CUTTER 1\r\n".getBytes("GB18030"));
                    } else {
                        x("SET CUTTER OFF\r\n".getBytes("GB18030"));
                    }
                    x("GAP 0 mm,0 mm\r\n".getBytes("GB18030"));
                    x("CLS\r\n".getBytes("GB18030"));
                    if (z9) {
                        x(h.d((Bitmap) listH.get(i13)));
                    } else {
                        x(h.c((Bitmap) listH.get(i13)));
                    }
                    x("\r\nPRINT 1\r\n".getBytes("GB18030"));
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

    public boolean x(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new RuntimeException("data is empty");
        }
        if (this.f7259g == null) {
            throw new IOException("no connect");
        }
        List listC = i.c(bArr, this.f7263k);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= listC.size()) {
                break;
            }
            int iBulkTransfer = this.f7259g.bulkTransfer(this.f7262j, (byte[]) listC.get(i7), ((byte[]) listC.get(i7)).length, 1000);
            String str = f7255v;
            Log.e(str, "send result" + iBulkTransfer);
            if (iBulkTransfer > 0) {
                i8 += iBulkTransfer;
                i7++;
            } else {
                Log.e(str, "send error");
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                }
            }
            if (!this.f7264l) {
                Log.e(f7255v, "Interrupt transmission");
                break;
            }
        }
        listC.clear();
        if (i8 != bArr.length) {
            return false;
        }
        Log.e(f7255v, "send success");
        return true;
    }
}
