package n4;

/* JADX INFO: loaded from: classes.dex */
public class m extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f9345d = d.Invalid;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f9346e = c.Undeclared;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f9347f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f9348g = 0.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9349h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9350i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f9351j = -1000.0d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f9352k = -1000.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f9353l = a.Undeclared;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f9354m = b.Undeclared;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private double f9355n = -1000.0d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f9356o = 0;

    public enum a {
        Undeclared,
        EU_Open,
        EU_Specific,
        EU_Certified
    }

    public enum b {
        Undeclared,
        EU_Class_0,
        EU_Class_1,
        EU_Class_2,
        EU_Class_3,
        EU_Class_4,
        EU_Class_5,
        EU_Class_6
    }

    public enum c {
        Undeclared,
        EU
    }

    public enum d {
        TakeOff,
        Dynamic,
        Fixed,
        Invalid
    }

    public void g(double d8) {
        this.f9351j = d8;
    }

    public void h(int i7) {
        this.f9349h = i7;
    }

    public void i(double d8) {
        this.f9352k = d8;
    }

    public void j(int i7) {
        this.f9350i = i7;
    }

    public void k(int i7) {
        if (this.f9346e != c.EU) {
            this.f9353l = a.Undeclared;
            return;
        }
        if (i7 == 1) {
            this.f9353l = a.EU_Open;
            return;
        }
        if (i7 == 2) {
            this.f9353l = a.EU_Specific;
        } else if (i7 != 3) {
            this.f9353l = a.Undeclared;
        } else {
            this.f9353l = a.EU_Certified;
        }
    }

    public void l(int i7) {
        if (this.f9346e != c.EU) {
            this.f9354m = b.Undeclared;
        }
        switch (i7) {
            case 1:
                this.f9354m = b.EU_Class_0;
                break;
            case 2:
                this.f9354m = b.EU_Class_1;
                break;
            case 3:
                this.f9354m = b.EU_Class_2;
                break;
            case 4:
                this.f9354m = b.EU_Class_3;
                break;
            case 5:
                this.f9354m = b.EU_Class_4;
                break;
            case 6:
                this.f9354m = b.EU_Class_5;
                break;
            case 7:
                this.f9354m = b.EU_Class_6;
                break;
            default:
                this.f9354m = b.Undeclared;
                break;
        }
    }

    public void m(int i7) {
        if (i7 == 1) {
            this.f9346e = c.EU;
        } else {
            this.f9346e = c.Undeclared;
        }
    }

    public void n(double d8) {
        this.f9355n = d8;
    }

    public void o(double d8) {
        if (d8 < -90.0d || d8 > 90.0d) {
            d8 = 0.0d;
            this.f9348g = 0.0d;
        }
        this.f9347f = d8;
    }

    public void p(int i7) {
        if (i7 == 0) {
            this.f9345d = d.TakeOff;
            return;
        }
        if (i7 == 1) {
            this.f9345d = d.Dynamic;
        } else if (i7 != 2) {
            this.f9345d = d.Invalid;
        } else {
            this.f9345d = d.Fixed;
        }
    }

    public void q(double d8) {
        if (d8 < -180.0d || d8 > 180.0d) {
            d8 = 0.0d;
            this.f9347f = 0.0d;
        }
        this.f9348g = d8;
    }

    public void r(long j7) {
        this.f9356o = j7;
    }
}
