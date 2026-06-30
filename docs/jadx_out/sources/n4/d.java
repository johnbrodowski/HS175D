package n4;

/* JADX INFO: loaded from: classes.dex */
public class d extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f9263d = c.f9300a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f9264e = e.Takeoff;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f9265f = 361.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f9266g = 255.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f9267h = 63.0d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f9268i = 0.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f9269j = 0.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f9270k = -1000.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double f9271l = -1000.0d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private double f9272m = -1000.0d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f9273n = a.Unknown;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EnumC0092d f9274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EnumC0092d f9275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f9276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private double f9277r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double f9278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f9279t;

    public enum a {
        Unknown,
        kilometers_18_52,
        kilometers_7_408,
        kilometers_3_704,
        kilometers_1_852,
        meters_926,
        meters_555_6,
        meters_185_2,
        meters_92_6,
        meters_30,
        meters_10,
        meters_3,
        meters_1
    }

    public enum b {
        Unknown,
        meter_per_second_10,
        meter_per_second_3,
        meter_per_second_1,
        meter_per_second_0_3
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9300a = new c("Undeclared", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f9301b = new c("Ground", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f9302c = new c("Airborne", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f9303d = new c("Emergency", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f9304e = new a("Remote_ID_System_Failure", 4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ c[] f9305f = a();

        enum a extends c {
            @Override // java.lang.Enum
            public String toString() {
                return "Rem_ID_Sys_Fail";
            }

            private a(String str, int i7) {
                super(str, i7);
            }
        }

        private static /* synthetic */ c[] a() {
            return new c[]{f9300a, f9301b, f9302c, f9303d, f9304e};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f9305f.clone();
        }

        private c(String str, int i7) {
        }
    }

    /* JADX INFO: renamed from: n4.d$d, reason: collision with other inner class name */
    public enum EnumC0092d {
        Unknown,
        meters_150,
        meters_45,
        meters_25,
        meters_10,
        meters_3,
        meters_1
    }

    public enum e {
        Takeoff,
        Ground
    }

    public d() {
        EnumC0092d enumC0092d = EnumC0092d.Unknown;
        this.f9274o = enumC0092d;
        this.f9275p = enumC0092d;
        this.f9276q = b.Unknown;
        this.f9277r = 65535.0d;
        this.f9278s = 0.0d;
    }

    private EnumC0092d k(int i7) {
        switch (i7) {
            case 1:
                return EnumC0092d.meters_150;
            case 2:
                return EnumC0092d.meters_45;
            case 3:
                return EnumC0092d.meters_25;
            case 4:
                return EnumC0092d.meters_10;
            case 5:
                return EnumC0092d.meters_3;
            case 6:
                return EnumC0092d.meters_1;
            default:
                return EnumC0092d.Unknown;
        }
    }

    public void A(double d8) {
        if (d8 < 0.0d) {
            d8 = 0.0d;
        }
        if (d8 > 1.5d) {
            d8 = 1.5d;
        }
        this.f9278s = d8;
    }

    public void B(int i7) {
        this.f9274o = k(i7);
    }

    public double g() {
        return this.f9271l;
    }

    public double h() {
        return this.f9268i;
    }

    public double i() {
        return this.f9269j;
    }

    public c j() {
        return this.f9263d;
    }

    public void l(double d8) {
        if (d8 < -1000.0d || d8 > 31767.0d) {
            d8 = -1000.0d;
        }
        this.f9271l = d8;
    }

    public void m(double d8) {
        if (d8 < -1000.0d || d8 > 31767.0d) {
            d8 = -1000.0d;
        }
        this.f9270k = d8;
    }

    public void n(int i7) {
        this.f9275p = k(i7);
    }

    public void o(double d8) {
        if (d8 < 0.0d || d8 > 360.0d) {
            d8 = 361.0d;
        }
        this.f9265f = d8;
    }

    public void p(float f7) {
        this.f9279t = f7;
    }

    public void q(double d8) {
        if (d8 < -1000.0d || d8 > 31767.0d) {
            d8 = -1000.0d;
        }
        this.f9272m = d8;
    }

    public void r(int i7) {
        if (i7 == 1) {
            this.f9264e = e.Ground;
        } else {
            this.f9264e = e.Takeoff;
        }
    }

    public void s(int i7) {
        switch (i7) {
            case 1:
                this.f9273n = a.kilometers_18_52;
                break;
            case 2:
                this.f9273n = a.kilometers_7_408;
                break;
            case 3:
                this.f9273n = a.kilometers_3_704;
                break;
            case 4:
                this.f9273n = a.kilometers_1_852;
                break;
            case 5:
                this.f9273n = a.meters_926;
                break;
            case 6:
                this.f9273n = a.meters_555_6;
                break;
            case 7:
                this.f9273n = a.meters_185_2;
                break;
            case 8:
                this.f9273n = a.meters_92_6;
                break;
            case 9:
                this.f9273n = a.meters_30;
                break;
            case 10:
                this.f9273n = a.meters_10;
                break;
            case 11:
                this.f9273n = a.meters_3;
                break;
            case 12:
                this.f9273n = a.meters_1;
                break;
            default:
                this.f9273n = a.Unknown;
                break;
        }
    }

    public void t(double d8) {
        if (d8 < -90.0d || d8 > 90.0d) {
            d8 = 0.0d;
            this.f9269j = 0.0d;
        }
        this.f9268i = d8;
    }

    public String toString() {
        return "LocationData{status=" + this.f9263d + ", heightType=" + this.f9264e + ", direction=" + this.f9265f + ", speedHorizontal=" + this.f9266g + ", speedVertical=" + this.f9267h + ", latitude=" + this.f9268i + ", longitude=" + this.f9269j + ", altitudePressure=" + this.f9270k + ", altitudeGeodetic=" + this.f9271l + ", height=" + this.f9272m + ", horizontalAccuracy=" + this.f9273n + ", verticalAccuracy=" + this.f9274o + ", baroAccuracy=" + this.f9275p + ", speedAccuracy=" + this.f9276q + ", locationTimestamp=" + this.f9277r + ", timeAccuracy=" + this.f9278s + ", distance=" + this.f9279t + '}';
    }

    public void u(double d8) {
        if (d8 < 0.0d) {
            d8 = 0.0d;
        }
        if (d8 != 65535.0d && d8 > 36000.0d) {
            d8 = 36000.0d;
        }
        this.f9277r = d8;
    }

    public void v(double d8) {
        if (d8 < -180.0d || d8 > 180.0d) {
            d8 = 0.0d;
            this.f9268i = 0.0d;
        }
        this.f9269j = d8;
    }

    public void w(int i7) {
        if (i7 == 1) {
            this.f9276q = b.meter_per_second_10;
            return;
        }
        if (i7 == 2) {
            this.f9276q = b.meter_per_second_3;
            return;
        }
        if (i7 == 3) {
            this.f9276q = b.meter_per_second_1;
        } else if (i7 != 4) {
            this.f9276q = b.Unknown;
        } else {
            this.f9276q = b.meter_per_second_0_3;
        }
    }

    public void x(double d8) {
        if (d8 < 0.0d || d8 > 254.25d) {
            d8 = 255.0d;
        }
        this.f9266g = d8;
    }

    public void y(double d8) {
        if (d8 < -62.0d || d8 > 62.0d) {
            d8 = 63.0d;
        }
        this.f9267h = d8;
    }

    public void z(int i7) {
        if (i7 == 1) {
            this.f9263d = c.f9301b;
            return;
        }
        if (i7 == 2) {
            this.f9263d = c.f9302c;
            return;
        }
        if (i7 == 3) {
            this.f9263d = c.f9303d;
        } else if (i7 != 4) {
            this.f9263d = c.f9300a;
        } else {
            this.f9263d = c.f9304e;
        }
    }
}
