package com.hy.syma.usb;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class AccessoryInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6173e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PendingIntent f6176h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ByteBuffer f6183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Handler f6184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Handler f6185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f6186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ByteBuffer f6187s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ByteBuffer f6188t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6169a = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f6174f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6175g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private UsbManager f6177i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ParcelFileDescriptor f6178j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FileInputStream f6179k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private FileOutputStream f6180l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private FileChannel f6181m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private FileChannel f6182n = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f6189u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f6190v = 32768;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f6191w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final BroadcastReceiver f6192x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    byte[] f6193y = new byte[16384];

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Message.obtain(AccessoryInterface.this.f6185q, -7, "action : " + action).sendToTarget();
            if ("com.AccessoryInterface.USB_PERMISSION".equals(action)) {
                if (intent.getBooleanExtra("permission", false)) {
                    AccessoryInterface.this.x();
                } else {
                    Message.obtain(AccessoryInterface.this.f6185q, -4).sendToTarget();
                }
                AccessoryInterface.this.f6175g = false;
                return;
            }
            if ("android.hardware.usb.action.USB_ACCESSORY_DETACHED".equals(action)) {
                AccessoryInterface.this.t();
                Message.obtain(AccessoryInterface.this.f6185q, -3).sendToTarget();
                return;
            }
            AccessoryInterface.this.f6170b = intent.getBooleanExtra("connected", false);
            String str = (action + "\n") + "connected : " + AccessoryInterface.this.f6170b + "; ";
            boolean booleanExtra = intent.getBooleanExtra("configured", false);
            String str2 = (str + "configured : " + booleanExtra + "; ") + "function_adb : " + intent.getBooleanExtra("adb", false) + "; ";
            AccessoryInterface.this.f6171c = intent.getBooleanExtra("rndis", false);
            String str3 = str2 + "function_rndis : " + AccessoryInterface.this.f6171c + "; ";
            boolean booleanExtra2 = intent.getBooleanExtra("mtp", false);
            boolean booleanExtra3 = intent.getBooleanExtra("ptp", false);
            boolean booleanExtra4 = intent.getBooleanExtra("audio_source", false);
            boolean booleanExtra5 = intent.getBooleanExtra("midi", false);
            Message.obtain(AccessoryInterface.this.f6185q, -7, (((str3 + "function_mtp : " + booleanExtra2 + "; ") + "usb_function_ptp : " + booleanExtra3 + "; ") + "function_audio_source : " + booleanExtra4 + "; ") + "function_midi : " + booleanExtra5 + "; ").sendToTarget();
            if (booleanExtra) {
                if (AccessoryInterface.this.f6170b) {
                    Log.i("AccessoryInterface", "last_function_rndis:" + AccessoryInterface.this.f6172d + " isUsbAccessoryModel:" + AccessoryInterface.this.C());
                    if ((AccessoryInterface.this.f6173e != AccessoryInterface.this.f6170b || AccessoryInterface.this.f6172d != AccessoryInterface.this.f6171c) && !AccessoryInterface.this.C()) {
                        if (AccessoryInterface.this.f6185q.hasMessages(-12)) {
                            AccessoryInterface.this.f6185q.removeMessages(-12);
                        }
                        AccessoryInterface.this.f6185q.sendMessageDelayed(AccessoryInterface.this.f6185q.obtainMessage(-12, Boolean.valueOf(AccessoryInterface.this.f6171c)), AccessoryInterface.this.f6171c ? 100L : 3000L);
                    }
                    if (!AccessoryInterface.this.f6171c && !booleanExtra2 && !booleanExtra3 && !booleanExtra4 && !booleanExtra5) {
                        AccessoryInterface.this.x();
                    }
                } else {
                    AccessoryInterface.this.t();
                    if (AccessoryInterface.this.f6185q.hasMessages(-12)) {
                        AccessoryInterface.this.f6185q.removeMessages(-12);
                    }
                    Message.obtain(AccessoryInterface.this.f6185q, -3).sendToTarget();
                }
                AccessoryInterface accessoryInterface = AccessoryInterface.this;
                accessoryInterface.f6173e = accessoryInterface.f6170b;
                AccessoryInterface accessoryInterface2 = AccessoryInterface.this;
                accessoryInterface2.f6172d = accessoryInterface2.f6171c;
            }
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            AccessoryInterface.this.r(message);
            return true;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Message.obtain(AccessoryInterface.this.f6185q, -7, "重新查找设备").sendToTarget();
            AccessoryInterface.this.x();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AccessoryInterface.this.f6175g) {
                AccessoryInterface.this.x();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (AccessoryInterface.this.f6191w) {
                    try {
                        if (AccessoryInterface.this.f6181m != null) {
                            AccessoryInterface.this.v(null);
                            AccessoryInterface.this.f6184p.post(this);
                        }
                    } finally {
                    }
                }
            } catch (IOException unused) {
                AccessoryInterface.this.f6184p.removeCallbacks(this);
            }
        }
    }

    protected AccessoryInterface() {
        HandlerThread handlerThread = new HandlerThread("AccessoryInterface.WorkerHandlerThread");
        handlerThread.start();
        this.f6184p = new Handler(handlerThread.getLooper(), new b());
        this.f6183o = ByteBuffer.allocate(32768);
    }

    private void D(UsbAccessory usbAccessory) {
        Message.obtain(this.f6185q, -7, "打开设备").sendToTarget();
        ParcelFileDescriptor parcelFileDescriptorOpenAccessory = this.f6177i.openAccessory(usbAccessory);
        this.f6178j = parcelFileDescriptorOpenAccessory;
        if (parcelFileDescriptorOpenAccessory == null) {
            Message.obtain(this.f6185q, -7, "打开设备失败").sendToTarget();
            return;
        }
        Message.obtain(this.f6185q, -6).sendToTarget();
        FileDescriptor fileDescriptor = this.f6178j.getFileDescriptor();
        FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
        this.f6179k = fileInputStream;
        this.f6181m = fileInputStream.getChannel();
        FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
        this.f6180l = fileOutputStream;
        this.f6182n = fileOutputStream.getChannel();
        this.f6184p.post(new e());
    }

    private void E(byte[] bArr) {
        if (this.f6187s.position() + bArr.length <= this.f6187s.capacity()) {
            this.f6187s.put(bArr);
            H();
            return;
        }
        int iCapacity = this.f6187s.capacity() - this.f6187s.position();
        this.f6187s.put(bArr, 0, iCapacity);
        H();
        if (bArr.length - iCapacity < 13) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
            this.f6188t = byteBufferAllocate;
            byteBufferAllocate.put(bArr, iCapacity, bArr.length - iCapacity);
            return;
        }
        byte[] bArr2 = new byte[13];
        System.arraycopy(bArr, iCapacity, bArr2, 0, 13);
        h hVar = new h(bArr2);
        this.f6186r = hVar;
        if (hVar.c() >= 9) {
            return;
        }
        if (this.f6186r.c() == 5) {
            iCapacity += 4;
        }
        if (this.f6186r.c() == 3 && !this.f6189u) {
            y(8, "");
            s();
            return;
        }
        if (this.f6186r.b() > 10240 || this.f6186r.b() < 0) {
            Log.e("AccessoryInterface", "下载出错，停止下载 " + this.f6186r.toString());
            y(8, "");
            s();
            return;
        }
        this.f6187s = ByteBuffer.allocate(this.f6186r.b());
        if ((bArr.length - iCapacity) - 13 > 0) {
            int length = (bArr.length - iCapacity) - 13;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, iCapacity + 13, bArr3, 0, length);
            E(bArr3);
        }
    }

    private void F(byte[] bArr, int i7) throws IOException {
        if (i7 <= this.f6183o.remaining()) {
            this.f6183o.get(bArr);
            return;
        }
        int iRemaining = this.f6183o.remaining();
        this.f6183o.get(this.f6193y, 0, iRemaining);
        System.arraycopy(this.f6193y, 0, bArr, 0, iRemaining);
        while (iRemaining < i7) {
            this.f6183o.clear();
            int i8 = this.f6181m.read(this.f6183o);
            this.f6183o.flip();
            int i9 = iRemaining + i8;
            if (i9 > i7) {
                i8 = i7 - iRemaining;
            }
            this.f6183o.get(this.f6193y, 0, i8);
            System.arraycopy(this.f6193y, 0, bArr, iRemaining, i8);
            iRemaining = i9;
        }
    }

    private byte[] G(int i7) throws IOException {
        byte[] bArr = new byte[i7];
        if (i7 > this.f6183o.remaining()) {
            int iRemaining = this.f6183o.remaining();
            this.f6183o.get(this.f6193y, 0, iRemaining);
            System.arraycopy(this.f6193y, 0, bArr, 0, iRemaining);
            while (iRemaining < i7) {
                this.f6183o.clear();
                int i8 = this.f6181m.read(this.f6183o);
                this.f6183o.flip();
                int i9 = iRemaining + i8;
                if (i9 > i7) {
                    i8 = i7 - iRemaining;
                }
                this.f6183o.get(this.f6193y, 0, i8);
                System.arraycopy(this.f6193y, 0, bArr, iRemaining, i8);
                iRemaining = i9;
            }
        } else {
            this.f6183o.get(bArr);
        }
        return bArr;
    }

    private void H() {
        h hVar = this.f6186r;
        if (hVar == null || this.f6187s == null || hVar.b() != this.f6187s.position()) {
            return;
        }
        this.f6187s.flip();
        byte[] bArr = new byte[this.f6187s.remaining()];
        this.f6187s.get(bArr);
        this.f6186r.l(bArr);
        Message.obtain(this.f6185q, -15, this.f6186r).sendToTarget();
        this.f6187s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027 A[Catch: all -> 0x002b, IOException -> 0x002d, TRY_LEAVE, TryCatch #8 {IOException -> 0x002d, blocks: (B:20:0x0023, B:22:0x0027), top: B:94:0x0023, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x002f A[Catch: all -> 0x001c, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #9 {, blocks: (B:5:0x0004, B:14:0x0019, B:28:0x002f, B:40:0x0042, B:52:0x0055, B:64:0x0068, B:68:0x006f, B:70:0x0071, B:71:0x0073, B:72:0x0074, B:73:0x0076, B:74:0x0077, B:75:0x0079, B:76:0x007a, B:77:0x007c, B:78:0x007d, B:79:0x007f, B:44:0x0049, B:46:0x004d, B:54:0x0058, B:56:0x005c, B:58:0x0060, B:66:0x006b, B:6:0x000c, B:8:0x0010, B:18:0x001f, B:20:0x0023, B:22:0x0027, B:30:0x0032, B:32:0x0036, B:34:0x003a, B:42:0x0045), top: B:97:0x0004, inners: #0, #2, #3, #7, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003a A[Catch: all -> 0x003e, IOException -> 0x0040, TRY_LEAVE, TryCatch #6 {IOException -> 0x0040, blocks: (B:32:0x0036, B:34:0x003a), top: B:92:0x0036, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0042 A[Catch: all -> 0x001c, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #9 {, blocks: (B:5:0x0004, B:14:0x0019, B:28:0x002f, B:40:0x0042, B:52:0x0055, B:64:0x0068, B:68:0x006f, B:70:0x0071, B:71:0x0073, B:72:0x0074, B:73:0x0076, B:74:0x0077, B:75:0x0079, B:76:0x007a, B:77:0x007c, B:78:0x007d, B:79:0x007f, B:44:0x0049, B:46:0x004d, B:54:0x0058, B:56:0x005c, B:58:0x0060, B:66:0x006b, B:6:0x000c, B:8:0x0010, B:18:0x001f, B:20:0x0023, B:22:0x0027, B:30:0x0032, B:32:0x0036, B:34:0x003a, B:42:0x0045), top: B:97:0x0004, inners: #0, #2, #3, #7, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004d A[Catch: all -> 0x0051, IOException -> 0x0053, TRY_LEAVE, TryCatch #5 {IOException -> 0x0053, blocks: (B:44:0x0049, B:46:0x004d), top: B:82:0x0049, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0060 A[Catch: all -> 0x0064, IOException -> 0x0066, TRY_LEAVE, TryCatch #4 {IOException -> 0x0066, blocks: (B:56:0x005c, B:58:0x0060), top: B:89:0x005c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0068 A[Catch: all -> 0x001c, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #9 {, blocks: (B:5:0x0004, B:14:0x0019, B:28:0x002f, B:40:0x0042, B:52:0x0055, B:64:0x0068, B:68:0x006f, B:70:0x0071, B:71:0x0073, B:72:0x0074, B:73:0x0076, B:74:0x0077, B:75:0x0079, B:76:0x007a, B:77:0x007c, B:78:0x007d, B:79:0x007f, B:44:0x0049, B:46:0x004d, B:54:0x0058, B:56:0x005c, B:58:0x0060, B:66:0x006b, B:6:0x000c, B:8:0x0010, B:18:0x001f, B:20:0x0023, B:22:0x0027, B:30:0x0032, B:32:0x0036, B:34:0x003a, B:42:0x0045), top: B:97:0x0004, inners: #0, #2, #3, #7, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void t() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f6191w
            monitor-enter(r0)
            r1 = 0
            r3.f6175g = r1     // Catch: java.lang.Throwable -> L1c
            android.os.Handler r1 = r3.f6184p     // Catch: java.lang.Throwable -> L1c
            r2 = 0
            r1.removeCallbacksAndMessages(r2)     // Catch: java.lang.Throwable -> L1c
            android.os.ParcelFileDescriptor r1 = r3.f6178j     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L17
            if (r1 == 0) goto L19
            r1.close()     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L17
            goto L19
        L14:
            r1 = move-exception
            goto L7d
        L17:
            r1 = move-exception
            goto L1f
        L19:
            r3.f6178j = r2     // Catch: java.lang.Throwable -> L1c
            goto L23
        L1c:
            r1 = move-exception
            goto L80
        L1f:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L14
            goto L19
        L23:
            java.io.FileInputStream r1 = r3.f6179k     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d
            if (r1 == 0) goto L2f
            r1.close()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d
            goto L2f
        L2b:
            r1 = move-exception
            goto L7a
        L2d:
            r1 = move-exception
            goto L32
        L2f:
            r3.f6179k = r2     // Catch: java.lang.Throwable -> L1c
            goto L36
        L32:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L2b
            goto L2f
        L36:
            java.nio.channels.FileChannel r1 = r3.f6181m     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40
            if (r1 == 0) goto L42
            r1.close()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40
            goto L42
        L3e:
            r1 = move-exception
            goto L77
        L40:
            r1 = move-exception
            goto L45
        L42:
            r3.f6181m = r2     // Catch: java.lang.Throwable -> L1c
            goto L49
        L45:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L3e
            goto L42
        L49:
            java.io.FileOutputStream r1 = r3.f6180l     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L53
            if (r1 == 0) goto L55
            r1.close()     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L53
            goto L55
        L51:
            r1 = move-exception
            goto L74
        L53:
            r1 = move-exception
            goto L58
        L55:
            r3.f6180l = r2     // Catch: java.lang.Throwable -> L1c
            goto L5c
        L58:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L51
            goto L55
        L5c:
            java.nio.channels.FileChannel r1 = r3.f6182n     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66
            if (r1 == 0) goto L68
            r1.close()     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L66
            goto L68
        L64:
            r1 = move-exception
            goto L71
        L66:
            r1 = move-exception
            goto L6b
        L68:
            r3.f6182n = r2     // Catch: java.lang.Throwable -> L1c
            goto L6f
        L6b:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L64
            goto L68
        L6f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            return
        L71:
            r3.f6182n = r2     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L74:
            r3.f6180l = r2     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L77:
            r3.f6181m = r2     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L7a:
            r3.f6179k = r2     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L7d:
            r3.f6178j = r2     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L80:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.usb.AccessoryInterface.t():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(byte[] r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.usb.AccessoryInterface.v(byte[]):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        UsbAccessory usbAccessory;
        ParcelFileDescriptor parcelFileDescriptor = this.f6178j;
        if (parcelFileDescriptor != null) {
            Message.obtain(this.f6185q, -7, "快速插拔，关闭上次连接的设备").sendToTarget();
            t();
            this.f6185q.postDelayed(new c(), 500L);
            return;
        }
        if (parcelFileDescriptor != null) {
            Message.obtain(this.f6185q, -7, "设备已打开无需重新查找").sendToTarget();
            return;
        }
        Message.obtain(this.f6185q, -7, "查找设备").sendToTarget();
        UsbAccessory[] accessoryList = this.f6177i.getAccessoryList();
        if (accessoryList != null) {
            for (UsbAccessory usbAccessory2 : accessoryList) {
                if (this.f6185q.hasMessages(-12)) {
                    this.f6185q.removeMessages(-12);
                }
                Handler handler = this.f6185q;
                StringBuilder sb = new StringBuilder();
                sb.append("找到设备");
                sb.append(usbAccessory2);
                Message.obtain(handler, -7, sb.toString() != null ? usbAccessory2.toString() : " NULL").sendToTarget();
            }
        }
        if (accessoryList == null || (usbAccessory = accessoryList[0]) == null) {
            Message.obtain(this.f6185q, -2).sendToTarget();
            return;
        }
        if (!z().equals(usbAccessory.getManufacturer())) {
            Message.obtain(this.f6185q, -5, "Manufacturer is not matched!").sendToTarget();
            return;
        }
        if (!A().equals(usbAccessory.getModel())) {
            Message.obtain(this.f6185q, -5, "Model is not matched!").sendToTarget();
            return;
        }
        Message.obtain(this.f6185q, -7, "检查权限").sendToTarget();
        if (this.f6177i.hasPermission(usbAccessory)) {
            D(usbAccessory);
        } else {
            if (this.f6175g) {
                return;
            }
            Message.obtain(this.f6185q, -7, "请求权限").sendToTarget();
            this.f6177i.requestPermission(usbAccessory, this.f6176h);
            this.f6175g = true;
            this.f6185q.postDelayed(new d(), 2000L);
        }
    }

    public abstract String A();

    public boolean B() {
        return this.f6171c;
    }

    public boolean C() {
        UsbAccessory[] accessoryList = this.f6177i.getAccessoryList();
        return accessoryList != null && accessoryList.length > 0;
    }

    public void I(Handler handler) {
        this.f6185q = handler;
    }

    protected final synchronized boolean J(byte[] bArr) {
        try {
            if (this.f6182n == null) {
                return false;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            while (byteBufferWrap.hasRemaining()) {
                this.f6182n.write(byteBufferWrap);
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        return true;
    }

    protected void r(Message message) {
        Locale locale = Locale.ENGLISH;
        String str = String.format(locale, "default callback; override it; message code: %d", Integer.valueOf(message.what));
        if (message.what == -1) {
            String.format(locale, "%s; row data: %s", str, Arrays.toString((byte[]) message.obj));
        }
    }

    protected void s() {
        ByteBuffer byteBuffer = this.f6188t;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.f6188t = null;
        }
        ByteBuffer byteBuffer2 = this.f6187s;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
            this.f6187s = null;
        }
    }

    public final void u(Context context) {
        this.f6177i = (UsbManager) context.getSystemService("usb");
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 34) {
            this.f6176h = PendingIntent.getBroadcast(context, 0, new Intent("com.AccessoryInterface.USB_PERMISSION"), 201326592);
        } else if (i7 >= 31) {
            this.f6176h = PendingIntent.getBroadcast(context, 0, new Intent("com.AccessoryInterface.USB_PERMISSION"), 301989888);
        } else {
            this.f6176h = PendingIntent.getBroadcast(context, 0, new Intent("com.AccessoryInterface.USB_PERMISSION"), 0);
        }
        if (i7 >= 34) {
            context.registerReceiver(this.f6192x, new IntentFilter() { // from class: com.hy.syma.usb.AccessoryInterface.3
                {
                    addAction("com.AccessoryInterface.USB_PERMISSION");
                    addAction("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
                    addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
                    addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
                    addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
                    addAction("android.hardware.usb.action.USB_STATE");
                }
            }, 4);
        } else {
            context.registerReceiver(this.f6192x, new IntentFilter() { // from class: com.hy.syma.usb.AccessoryInterface.4
                {
                    addAction("com.AccessoryInterface.USB_PERMISSION");
                    addAction("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
                    addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
                    addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
                    addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
                    addAction("android.hardware.usb.action.USB_STATE");
                }
            });
        }
    }

    public final void w(Context context) {
        context.unregisterReceiver(this.f6192x);
        t();
    }

    protected boolean y(int i7, String str) {
        h hVar = new h();
        byte[] bytes = str.getBytes();
        hVar.j(i7);
        hVar.h(0);
        hVar.k(0);
        hVar.l(bytes);
        com.hy.syma.usb.d dVar = new com.hy.syma.usb.d();
        dVar.e(4645);
        dVar.d(hVar.f());
        f fVar = new f(5);
        fVar.d(com.hy.syma.usb.d.f6219d + 16 + dVar.a());
        com.hy.syma.usb.e eVar = new com.hy.syma.usb.e(fVar);
        eVar.d(dVar);
        byte[] bArrA = eVar.a();
        if (bArrA == null) {
            return false;
        }
        return J(bArrA);
    }

    public abstract String z();
}
