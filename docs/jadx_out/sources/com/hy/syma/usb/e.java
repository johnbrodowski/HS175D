package com.hy.syma.usb;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6223a = "USBAoaFrame";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f6224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f6225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f6226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f6227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f6228f;

    public e(f fVar) {
        this.f6224b = fVar;
    }

    public byte[] a() {
        byte[] bArr;
        byte[] bArrC = this.f6224b.c();
        int iB = this.f6224b.b();
        if (iB == 1) {
            byte[] bArrD = this.f6225c.d();
            bArr = new byte[bArrC.length + bArrD.length];
            System.arraycopy(bArrC, 0, bArr, 0, bArrC.length);
            System.arraycopy(bArrD, 0, bArr, bArrC.length, bArrD.length);
        } else if (iB == 4) {
            byte[] bArrF = this.f6227e.f();
            bArr = new byte[bArrC.length + bArrF.length];
            System.arraycopy(bArrC, 0, bArr, 0, bArrC.length);
            System.arraycopy(bArrF, 0, bArr, bArrC.length, bArrF.length);
        } else {
            if (iB != 5) {
                return null;
            }
            byte[] bArrC2 = this.f6228f.c();
            bArr = new byte[bArrC.length + bArrC2.length];
            System.arraycopy(bArrC, 0, bArr, 0, bArrC.length);
            System.arraycopy(bArrC2, 0, bArr, bArrC.length, bArrC2.length);
        }
        return bArr;
    }

    public void b(b bVar) {
        this.f6225c = bVar;
    }

    public void c(c cVar) {
        this.f6226d = cVar;
    }

    public void d(d dVar) {
        this.f6228f = dVar;
    }

    public void e(h hVar) {
        this.f6227e = hVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("USBAoaFrame{");
        sb.append(this.f6224b.toString());
        sb.append(", ");
        sb.append(this.f6224b.b() == 1 ? this.f6225c.toString() : "");
        sb.append(this.f6224b.b() == 2 ? this.f6226d.toString() : "");
        sb.append('}');
        return sb.toString();
    }
}
