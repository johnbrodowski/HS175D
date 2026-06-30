package n4;

/* JADX INFO: loaded from: classes.dex */
public class h extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9320d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f9321e = new byte[0];

    public void g(byte[] bArr) {
        if (bArr.length <= 20) {
            this.f9321e = bArr;
        }
    }

    public void h(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 > 255) {
            i7 = 255;
        }
        this.f9320d = i7;
    }
}
