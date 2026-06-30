package m4;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f8981d;

    public b(byte[] bArr) {
        this.f8978a = bArr[0];
        this.f8979b = bArr[1];
        byte b8 = bArr[2];
        this.f8980c = b8;
        byte[] bArr2 = new byte[bArr.length - 3];
        this.f8981d = bArr2;
        System.arraycopy(bArr, 3, bArr2, 0, b8);
    }

    public byte[] a() {
        return this.f8981d;
    }

    public int b() {
        return this.f8979b;
    }

    public void c(byte[] bArr) {
        byte[] bArr2 = this.f8981d;
        if (bArr2 == null || bArr2.length != 25) {
            this.f8981d = new byte[25];
        }
        System.arraycopy(bArr, 3, this.f8981d, 0, 25);
    }

    public String toString() {
        return "RemoteIdInfo{magic=" + this.f8978a + ", type=" + this.f8979b + ", pkt_len=" + this.f8980c + '}';
    }

    public b() {
    }
}
