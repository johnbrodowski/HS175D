package a0;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class g extends Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f50a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f51b;

    public g() {
        setSeed(new Random().nextLong());
    }

    private static final long a(long j7) {
        long j8 = (j7 ^ (j7 >>> 33)) * (-49064778989728563L);
        long j9 = (j8 ^ (j8 >>> 33)) * (-4265267296055464877L);
        return j9 ^ (j9 >>> 33);
    }

    public void b(long j7, long j8) {
        this.f50a = j7;
        this.f51b = j8;
    }

    @Override // java.util.Random
    protected final int next(int i7) {
        return (int) (nextLong() & ((1 << i7) - 1));
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return (nextLong() & 1) != 0;
    }

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        int length = bArr.length;
        while (length != 0) {
            int i7 = length < 8 ? length : 8;
            long jNextLong = nextLong();
            while (true) {
                int i8 = i7 - 1;
                if (i7 != 0) {
                    length--;
                    bArr[length] = (byte) jNextLong;
                    jNextLong >>= 8;
                    i7 = i8;
                }
            }
        }
    }

    @Override // java.util.Random
    public double nextDouble() {
        return (nextLong() >>> 11) * 1.1102230246251565E-16d;
    }

    @Override // java.util.Random
    public float nextFloat() {
        return (float) ((nextLong() >>> 40) * 5.960464477539063E-8d);
    }

    @Override // java.util.Random
    public int nextInt() {
        return (int) nextLong();
    }

    @Override // java.util.Random
    public long nextLong() {
        long j7 = this.f50a;
        long j8 = this.f51b;
        this.f50a = j8;
        long j9 = j7 ^ (j7 << 23);
        long j10 = ((j9 >>> 17) ^ (j9 ^ j8)) ^ (j8 >>> 26);
        this.f51b = j10;
        return j10 + j8;
    }

    @Override // java.util.Random
    public void setSeed(long j7) {
        if (j7 == 0) {
            j7 = Long.MIN_VALUE;
        }
        long jA = a(j7);
        b(jA, a(jA));
    }

    @Override // java.util.Random
    public int nextInt(int i7) {
        return (int) nextLong(i7);
    }

    public long nextLong(long j7) {
        long jNextLong;
        long j8;
        if (j7 <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        do {
            jNextLong = nextLong() >>> 1;
            j8 = jNextLong % j7;
        } while ((jNextLong - j8) + (j7 - 1) < 0);
        return j8;
    }
}
