package x4;

import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f12829a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f12830b = 0;

    @Override // x4.c
    public void a(long j7) {
        this.f12829a = j7 & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        this.f12830b = (j7 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
    }

    @Override // x4.c
    public void b() {
        this.f12829a = 1L;
        this.f12830b = 0L;
    }

    @Override // x4.c
    public long getValue() {
        return (this.f12830b << 16) | this.f12829a;
    }

    @Override // x4.c
    public void update(byte[] bArr, int i7, int i8) {
        if (i8 == 1) {
            long j7 = this.f12829a + ((long) (bArr[i7] & 255));
            long j8 = this.f12830b + j7;
            this.f12829a = j7 % 65521;
            this.f12830b = j8 % 65521;
            return;
        }
        int i9 = i8 / 5552;
        int i10 = i8 % 5552;
        while (true) {
            int i11 = i9 - 1;
            if (i9 <= 0) {
                break;
            }
            int i12 = 5552;
            while (true) {
                int i13 = i12 - 1;
                if (i12 <= 0) {
                    break;
                }
                long j9 = this.f12829a + ((long) (bArr[i7] & 255));
                this.f12829a = j9;
                this.f12830b += j9;
                i7++;
                i12 = i13;
            }
            this.f12829a %= 65521;
            this.f12830b %= 65521;
            i9 = i11;
        }
        while (true) {
            int i14 = i10 - 1;
            if (i10 <= 0) {
                this.f12829a %= 65521;
                this.f12830b %= 65521;
                return;
            }
            long j10 = this.f12829a + ((long) (bArr[i7] & 255));
            this.f12829a = j10;
            this.f12830b += j10;
            i7++;
            i10 = i14;
        }
    }
}
