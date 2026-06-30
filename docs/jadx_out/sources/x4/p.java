package x4;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f12994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f12998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f13002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    d f13003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    l f13004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f13005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    c f13006m;

    public p() {
        this(new a());
    }

    public int a(int i7) {
        d dVar = this.f13003j;
        if (dVar == null) {
            return -2;
        }
        return dVar.j(i7);
    }

    public int b(int i7) {
        return c(i7, 15);
    }

    public int c(int i7, int i8) {
        return d(i7, i8, false);
    }

    public int d(int i7, int i8, boolean z7) {
        d dVar = new d(this);
        this.f13003j = dVar;
        if (z7) {
            i8 = -i8;
        }
        return dVar.l(i7, i8);
    }

    void e() {
        d dVar = this.f13003j;
        int i7 = dVar.f12845f;
        int i8 = this.f13000g;
        if (i7 > i8) {
            i7 = i8;
        }
        if (i7 == 0) {
            return;
        }
        byte[] bArr = dVar.f12839c;
        int length = bArr.length;
        int i9 = dVar.f12843e;
        if (length > i9) {
            byte[] bArr2 = this.f12998e;
            if (bArr2.length > this.f12999f && bArr.length >= i9 + i7) {
                int length2 = bArr2.length;
            }
        }
        System.arraycopy(bArr, i9, this.f12998e, this.f12999f, i7);
        this.f12999f += i7;
        d dVar2 = this.f13003j;
        dVar2.f12843e += i7;
        this.f13001h += (long) i7;
        this.f13000g -= i7;
        int i10 = dVar2.f12845f - i7;
        dVar2.f12845f = i10;
        if (i10 == 0) {
            dVar2.f12843e = 0;
        }
    }

    public void f() {
        this.f12994a = null;
        this.f12998e = null;
        this.f13002i = null;
    }

    public int g(int i7) {
        l lVar = this.f13004k;
        if (lVar == null) {
            return -2;
        }
        return lVar.b(i7);
    }

    public int h() {
        return i(15);
    }

    public int i(int i7) {
        return j(i7, false);
    }

    public int j(int i7, boolean z7) {
        l lVar = new l(this);
        this.f13004k = lVar;
        if (z7) {
            i7 = -i7;
        }
        return lVar.d(i7);
    }

    int k(byte[] bArr, int i7, int i8) {
        int i9 = this.f12996c;
        if (i9 <= i8) {
            i8 = i9;
        }
        if (i8 == 0) {
            return 0;
        }
        this.f12996c = i9 - i8;
        if (this.f13003j.f12847g != 0) {
            this.f13006m.update(this.f12994a, this.f12995b, i8);
        }
        System.arraycopy(this.f12994a, this.f12995b, bArr, i7, i8);
        this.f12995b += i8;
        this.f12997d += (long) i8;
        return i8;
    }

    public void l(byte[] bArr, int i7, int i8, boolean z7) {
        if (i8 > 0 || !z7 || this.f12994a == null) {
            int i9 = this.f12996c;
            if (i9 <= 0 || !z7) {
                this.f12994a = bArr;
                this.f12995b = i7;
                this.f12996c = i8;
            } else {
                byte[] bArr2 = new byte[i9 + i8];
                System.arraycopy(this.f12994a, this.f12995b, bArr2, 0, i9);
                System.arraycopy(bArr, i7, bArr2, this.f12996c, i8);
                this.f12994a = bArr2;
                this.f12995b = 0;
                this.f12996c += i8;
            }
        }
    }

    public void m(byte[] bArr, int i7, int i8) {
        this.f12998e = bArr;
        this.f12999f = i7;
        this.f13000g = i8;
    }

    public p(c cVar) {
        this.f13006m = cVar;
    }
}
