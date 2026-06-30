package x4;

/* JADX INFO: loaded from: classes.dex */
public class h implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12884d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    byte[] f12886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f12887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    byte[] f12888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f12889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f12890j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f12881a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12882b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f12885e = 255;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f12891k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long f12892l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    void a(d dVar) {
        boolean z7 = this.f12881a;
        ?? r02 = z7;
        if (this.f12882b) {
            r02 = (z7 ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (this.f12886f != null) {
            r03 = (r02 == true ? 1 : 0) | 4;
        }
        ?? r04 = r03;
        if (this.f12887g != null) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        int i7 = r04;
        if (this.f12888h != null) {
            i7 = (r04 == true ? 1 : 0) | 16;
        }
        int i8 = dVar.G;
        int i9 = i8 == 1 ? 4 : i8 == 9 ? 2 : 0;
        dVar.E(-29921);
        dVar.C((byte) 8);
        dVar.C((byte) i7);
        dVar.C((byte) this.f12892l);
        dVar.C((byte) (this.f12892l >> 8));
        dVar.C((byte) (this.f12892l >> 16));
        dVar.C((byte) (this.f12892l >> 24));
        dVar.C((byte) i9);
        dVar.C((byte) this.f12885e);
        byte[] bArr = this.f12886f;
        if (bArr != null) {
            dVar.C((byte) bArr.length);
            dVar.C((byte) (this.f12886f.length >> 8));
            byte[] bArr2 = this.f12886f;
            dVar.D(bArr2, 0, bArr2.length);
        }
        byte[] bArr3 = this.f12887g;
        if (bArr3 != null) {
            dVar.D(bArr3, 0, bArr3.length);
            dVar.C((byte) 0);
        }
        byte[] bArr4 = this.f12888h;
        if (bArr4 != null) {
            dVar.D(bArr4, 0, bArr4.length);
            dVar.C((byte) 0);
        }
    }

    public void b(long j7) {
        this.f12890j = j7;
    }

    public Object clone() {
        h hVar = (h) super.clone();
        byte[] bArr = hVar.f12886f;
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            hVar.f12886f = bArr2;
        }
        byte[] bArr3 = hVar.f12887g;
        if (bArr3 != null) {
            int length2 = bArr3.length;
            byte[] bArr4 = new byte[length2];
            System.arraycopy(bArr3, 0, bArr4, 0, length2);
            hVar.f12887g = bArr4;
        }
        byte[] bArr5 = hVar.f12888h;
        if (bArr5 != null) {
            int length3 = bArr5.length;
            byte[] bArr6 = new byte[length3];
            System.arraycopy(bArr5, 0, bArr6, 0, length3);
            hVar.f12888h = bArr6;
        }
        return hVar;
    }
}
