package n4;

/* JADX INFO: loaded from: classes.dex */
public class a extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumC0091a f9211d = EnumC0091a.None;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9212e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9213f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9214g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9215h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f9216i = new byte[0];

    /* JADX INFO: renamed from: n4.a$a, reason: collision with other inner class name */
    public enum EnumC0091a {
        None(0),
        UAS_ID_Signature(1),
        Operator_ID_Signature(2),
        Message_Set_Signature(3),
        Network_Remote_ID(4),
        Specific_Authentication(5),
        Private_Use_0xA(10),
        Private_Use_0xB(11),
        Private_Use_0xC(12),
        Private_Use_0xD(13),
        Private_Use_0xE(14),
        Private_Use_0xF(15);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9230a;

        EnumC0091a(int i7) {
            this.f9230a = i7;
        }
    }

    byte[] g() {
        return this.f9216i;
    }

    int h() {
        return this.f9212e;
    }

    int i() {
        return this.f9213f;
    }

    int j() {
        return this.f9214g;
    }

    long k() {
        return this.f9215h;
    }

    public EnumC0091a l() {
        return this.f9211d;
    }

    public void m(byte[] bArr) {
        this.f9216i = bArr;
    }

    public void n(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 > 15) {
            i7 = 15;
        }
        this.f9212e = i7;
    }

    public void o(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 > 15) {
            i7 = 15;
        }
        this.f9213f = i7;
    }

    public void p(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 > 362) {
            i7 = 362;
        }
        this.f9214g = i7;
    }

    public void q(long j7) {
        this.f9215h = j7;
    }

    public void r(int i7) {
        if (i7 == 1) {
            this.f9211d = EnumC0091a.UAS_ID_Signature;
        }
        if (i7 == 2) {
            this.f9211d = EnumC0091a.Operator_ID_Signature;
            return;
        }
        if (i7 == 3) {
            this.f9211d = EnumC0091a.Message_Set_Signature;
            return;
        }
        if (i7 == 4) {
            this.f9211d = EnumC0091a.Network_Remote_ID;
            return;
        }
        if (i7 == 5) {
            this.f9211d = EnumC0091a.Specific_Authentication;
            return;
        }
        switch (i7) {
            case 10:
                this.f9211d = EnumC0091a.Private_Use_0xA;
                break;
            case 11:
                this.f9211d = EnumC0091a.Private_Use_0xB;
                break;
            case 12:
                this.f9211d = EnumC0091a.Private_Use_0xC;
                break;
            case 13:
                this.f9211d = EnumC0091a.Private_Use_0xD;
                break;
            case 14:
                this.f9211d = EnumC0091a.Private_Use_0xE;
                break;
            case 15:
                this.f9211d = EnumC0091a.Private_Use_0xF;
                break;
            default:
                this.f9211d = EnumC0091a.None;
                break;
        }
    }

    void s(EnumC0091a enumC0091a) {
        this.f9211d = enumC0091a;
    }
}
