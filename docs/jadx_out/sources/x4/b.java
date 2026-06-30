package x4;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int[] f12831b = new int[256];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12832a = 0;

    static {
        for (int i7 = 0; i7 < 256; i7++) {
            int i8 = 8;
            int i9 = i7;
            while (true) {
                i8--;
                if (i8 < 0) {
                    break;
                } else {
                    i9 = (i9 & 1) != 0 ? (i9 >>> 1) ^ (-306674912) : i9 >>> 1;
                }
            }
            f12831b[i7] = i9;
        }
    }

    @Override // x4.c
    public void a(long j7) {
        this.f12832a = (int) (j7 & 4294967295L);
    }

    @Override // x4.c
    public void b() {
        this.f12832a = 0;
    }

    @Override // x4.c
    public long getValue() {
        return ((long) this.f12832a) & 4294967295L;
    }

    @Override // x4.c
    public void update(byte[] bArr, int i7, int i8) {
        int i9 = ~this.f12832a;
        while (true) {
            i8--;
            if (i8 < 0) {
                this.f12832a = ~i9;
                return;
            }
            i9 = (i9 >>> 8) ^ f12831b[(bArr[i7] ^ i9) & 255];
            i7++;
        }
    }
}
