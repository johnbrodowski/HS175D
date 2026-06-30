package v5;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import q5.e;
import z5.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AtomicReferenceArray implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Integer f12486f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f12487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicLong f12488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicLong f12490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f12491e;

    public b(int i7) {
        super(q.a(i7));
        this.f12487a = length() - 1;
        this.f12488b = new AtomicLong();
        this.f12490d = new AtomicLong();
        this.f12491e = Math.min(i7 / 4, f12486f.intValue());
    }

    int b(long j7) {
        return ((int) j7) & this.f12487a;
    }

    int c(long j7, int i7) {
        return ((int) j7) & i7;
    }

    @Override // q5.f
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    Object d(int i7) {
        return get(i7);
    }

    void e(long j7) {
        this.f12490d.lazySet(j7);
    }

    void f(int i7, Object obj) {
        lazySet(i7, obj);
    }

    void g(long j7) {
        this.f12488b.lazySet(j7);
    }

    @Override // q5.f
    public boolean isEmpty() {
        return this.f12488b.get() == this.f12490d.get();
    }

    @Override // q5.f
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i7 = this.f12487a;
        long j7 = this.f12488b.get();
        int iC = c(j7, i7);
        if (j7 >= this.f12489c) {
            long j8 = ((long) this.f12491e) + j7;
            if (d(c(j8, i7)) == null) {
                this.f12489c = j8;
            } else if (d(iC) != null) {
                return false;
            }
        }
        f(iC, obj);
        g(j7 + 1);
        return true;
    }

    @Override // q5.e, q5.f
    public Object poll() {
        long j7 = this.f12490d.get();
        int iB = b(j7);
        Object objD = d(iB);
        if (objD == null) {
            return null;
        }
        e(j7 + 1);
        f(iB, null);
        return objD;
    }
}
