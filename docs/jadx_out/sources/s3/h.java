package s3;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h f10540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d3.c f10541c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3.a f10542a = null;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b3.a f10543a;

        a(b3.a aVar) {
            this.f10543a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d3.c cVar = h.f10541c;
            if (cVar != null) {
                cVar.a();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
            }
            b3.a aVar = this.f10543a;
            if (aVar != null) {
                int i7 = b.f10545a[aVar.d().ordinal()];
                if (i7 == 1) {
                    d3.a aVar2 = new d3.a(this.f10543a);
                    h.f10541c = aVar2;
                    aVar2.e();
                    return;
                }
                if (i7 == 2) {
                    d3.e eVar = new d3.e(this.f10543a);
                    h.f10541c = eVar;
                    eVar.e();
                } else if (i7 == 3) {
                    d3.b bVar = new d3.b(this.f10543a);
                    h.f10541c = bVar;
                    bVar.e();
                } else {
                    if (i7 != 4) {
                        return;
                    }
                    d3.d dVar = new d3.d(this.f10543a);
                    h.f10541c = dVar;
                    dVar.e();
                }
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10545a;

        static {
            int[] iArr = new int[e3.d.values().length];
            f10545a = iArr;
            try {
                iArr[e3.d.BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10545a[e3.d.USB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10545a[e3.d.WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10545a[e3.d.SERIALPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static h d() {
        if (f10540b == null) {
            f10540b = new h();
        }
        return f10540b;
    }

    public void a() {
        d3.c cVar = f10541c;
        if (cVar != null) {
            cVar.a();
            f10541c = null;
        }
    }

    public void b(b3.a aVar) {
        i.d().c(new a(aVar));
    }

    public boolean c() {
        return f10541c.c();
    }

    public d3.c e() {
        return f10541c;
    }

    public int f(e3.c cVar, long j7) {
        return f10541c.d(cVar);
    }
}
