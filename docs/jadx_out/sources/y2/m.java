package y2;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class m extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f13156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f13157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f13158c;

    public m(l lVar, long j7, long j8, boolean z7) {
        this.f13156a = lVar;
        long jD = d(j7);
        this.f13157b = jD;
        this.f13158c = d(jD + j8);
    }

    private final long d(long j7) {
        if (j7 < 0) {
            return 0L;
        }
        return j7 > this.f13156a.a() ? this.f13156a.a() : j7;
    }

    @Override // y2.l
    public final long a() {
        return this.f13158c - this.f13157b;
    }

    @Override // y2.l
    protected final InputStream b(long j7, long j8) {
        long jD = d(this.f13157b);
        return this.f13156a.b(jD, d(j8 + jD) - jD);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
