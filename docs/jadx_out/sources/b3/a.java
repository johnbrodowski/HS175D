package b3;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.os.Handler;
import e3.c;
import e3.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UsbDevice f235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f242m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e3.b f244o;

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0005a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f245a;

        static {
            int[] iArr = new int[d.values().length];
            f245a = iArr;
            try {
                iArr[d.BLE_BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f245a[d.BLUETOOTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f245a[d.USB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f245a[d.WIFI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f245a[d.SERIALPORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f250e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private UsbDevice f251f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f252g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f253h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f254i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f255j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Handler f256k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private e3.b f257l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private c f258m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f259n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f260o;

        public a p() {
            return new a(this, null);
        }

        public b q(e3.b bVar) {
            this.f257l = bVar;
            return this;
        }

        public b r(c cVar) {
            this.f258m = cVar;
            return this;
        }

        public b s(d dVar) {
            this.f248c = dVar;
            return this;
        }

        public b t(Context context) {
            this.f246a = context;
            return this;
        }

        public b u(String str) {
            this.f249d = str;
            return this;
        }
    }

    /* synthetic */ a(b bVar, C0005a c0005a) {
        this(bVar);
    }

    public int a() {
        return this.f239j;
    }

    public e3.b b() {
        return this.f244o;
    }

    public c c() {
        return this.f242m;
    }

    public d d() {
        return this.f232c;
    }

    public Context e() {
        return this.f230a;
    }

    public String f() {
        return this.f236g;
    }

    public String g() {
        return this.f233d;
    }

    public int h() {
        return this.f237h;
    }

    public String i() {
        return this.f238i;
    }

    public UsbDevice j() {
        return this.f235f;
    }

    public boolean k() {
        return this.f243n;
    }

    public void l(String str) {
        this.f234e = str;
    }

    public void m(c cVar) {
        this.f242m = cVar;
    }

    public String toString() {
        String str = "" + this.f232c.toString() + "\n";
        int i7 = C0005a.f245a[this.f232c.ordinal()];
        if (i7 == 1 || i7 == 2) {
            return str + "Name:\t" + this.f234e + "\nMac:\t" + this.f233d + "\n";
        }
        if (i7 == 3) {
            return str + this.f235f.getDeviceName() + "\npid:\t" + String.format("%04x", Integer.valueOf(this.f235f.getProductId())) + " (" + this.f235f.getProductId() + ")\nvid:\t" + String.format("%04x", Integer.valueOf(this.f235f.getVendorId())) + " (" + this.f235f.getVendorId() + ")\n";
        }
        if (i7 == 4) {
            return str + "ip:\t" + this.f236g + "\nport:\t" + this.f237h + "\n";
        }
        if (i7 != 5) {
            return str;
        }
        return str + "Path:\t" + this.f238i + "\nBaudRate:\t" + this.f239j + "\n";
    }

    private a(b bVar) {
        this.f232c = bVar.f248c;
        this.f233d = bVar.f249d;
        this.f234e = bVar.f250e;
        this.f237h = bVar.f253h;
        this.f236g = bVar.f252g;
        this.f235f = bVar.f251f;
        this.f230a = bVar.f246a;
        this.f238i = bVar.f254i;
        this.f239j = bVar.f255j;
        this.f231b = bVar.f247b;
        this.f240k = bVar.f256k;
        this.f244o = bVar.f257l;
        this.f242m = bVar.f258m;
        this.f241l = bVar.f259n;
        this.f243n = bVar.f260o;
    }
}
