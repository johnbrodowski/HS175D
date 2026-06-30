package v5;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import q5.e;
import z5.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f12492i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f12493j = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f12497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicReferenceArray f12498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f12499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    AtomicReferenceArray f12500g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicLong f12494a = new AtomicLong();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicLong f12501h = new AtomicLong();

    public c(int i7) {
        int iA = q.a(Math.max(8, i7));
        int i8 = iA - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iA + 1);
        this.f12498e = atomicReferenceArray;
        this.f12497d = i8;
        b(iA);
        this.f12500g = atomicReferenceArray;
        this.f12499f = i8;
        this.f12496c = iA - 2;
        t(0L);
    }

    private void b(int i7) {
        this.f12495b = Math.min(i7 / 4, f12492i);
    }

    private static int d(long j7, int i7) {
        return c(((int) j7) & i7);
    }

    private long e() {
        return this.f12501h.get();
    }

    private long f() {
        return this.f12494a.get();
    }

    private long g() {
        return this.f12501h.get();
    }

    private static Object h(AtomicReferenceArray atomicReferenceArray, int i7) {
        return atomicReferenceArray.get(i7);
    }

    private AtomicReferenceArray i(AtomicReferenceArray atomicReferenceArray) {
        return (AtomicReferenceArray) h(atomicReferenceArray, c(atomicReferenceArray.length() - 1));
    }

    private long j() {
        return this.f12494a.get();
    }

    private Object k(AtomicReferenceArray atomicReferenceArray, long j7, int i7) {
        this.f12500g = atomicReferenceArray;
        return h(atomicReferenceArray, d(j7, i7));
    }

    private Object l(AtomicReferenceArray atomicReferenceArray, long j7, int i7) {
        this.f12500g = atomicReferenceArray;
        int iD = d(j7, i7);
        Object objH = h(atomicReferenceArray, iD);
        if (objH != null) {
            r(atomicReferenceArray, iD, null);
            q(j7 + 1);
        }
        return objH;
    }

    private void o(AtomicReferenceArray atomicReferenceArray, long j7, int i7, Object obj, long j8) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f12498e = atomicReferenceArray2;
        this.f12496c = (j8 + j7) - 1;
        r(atomicReferenceArray2, i7, obj);
        s(atomicReferenceArray, atomicReferenceArray2);
        r(atomicReferenceArray, i7, f12493j);
        t(j7 + 1);
    }

    private void q(long j7) {
        this.f12501h.lazySet(j7);
    }

    private static void r(AtomicReferenceArray atomicReferenceArray, int i7, Object obj) {
        atomicReferenceArray.lazySet(i7, obj);
    }

    private void s(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        r(atomicReferenceArray, c(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void t(long j7) {
        this.f12494a.lazySet(j7);
    }

    private boolean u(AtomicReferenceArray atomicReferenceArray, Object obj, long j7, int i7) {
        r(atomicReferenceArray, i7, obj);
        t(j7 + 1);
        return true;
    }

    @Override // q5.f
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // q5.f
    public boolean isEmpty() {
        return j() == g();
    }

    public boolean m(Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f12498e;
        long j7 = j();
        int i7 = this.f12497d;
        long j8 = 2 + j7;
        if (h(atomicReferenceArray, d(j8, i7)) == null) {
            int iD = d(j7, i7);
            r(atomicReferenceArray, iD + 1, obj2);
            r(atomicReferenceArray, iD, obj);
            t(j8);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f12498e = atomicReferenceArray2;
        int iD2 = d(j7, i7);
        r(atomicReferenceArray2, iD2 + 1, obj2);
        r(atomicReferenceArray2, iD2, obj);
        s(atomicReferenceArray, atomicReferenceArray2);
        r(atomicReferenceArray, iD2, f12493j);
        t(j8);
        return true;
    }

    public Object n() {
        AtomicReferenceArray atomicReferenceArray = this.f12500g;
        long jE = e();
        int i7 = this.f12499f;
        Object objH = h(atomicReferenceArray, d(jE, i7));
        return objH == f12493j ? k(i(atomicReferenceArray), jE, i7) : objH;
    }

    @Override // q5.f
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f12498e;
        long jF = f();
        int i7 = this.f12497d;
        int iD = d(jF, i7);
        if (jF < this.f12496c) {
            return u(atomicReferenceArray, obj, jF, iD);
        }
        long j7 = ((long) this.f12495b) + jF;
        if (h(atomicReferenceArray, d(j7, i7)) == null) {
            this.f12496c = j7 - 1;
            return u(atomicReferenceArray, obj, jF, iD);
        }
        if (h(atomicReferenceArray, d(1 + jF, i7)) == null) {
            return u(atomicReferenceArray, obj, jF, iD);
        }
        o(atomicReferenceArray, jF, iD, obj, i7);
        return true;
    }

    public int p() {
        long jG = g();
        while (true) {
            long j7 = j();
            long jG2 = g();
            if (jG == jG2) {
                return (int) (j7 - jG2);
            }
            jG = jG2;
        }
    }

    @Override // q5.e, q5.f
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f12500g;
        long jE = e();
        int i7 = this.f12499f;
        int iD = d(jE, i7);
        Object objH = h(atomicReferenceArray, iD);
        boolean z7 = objH == f12493j;
        if (objH == null || z7) {
            if (z7) {
                return l(i(atomicReferenceArray), jE, i7);
            }
            return null;
        }
        r(atomicReferenceArray, iD, null);
        q(jE + 1);
        return objH;
    }

    private static int c(int i7) {
        return i7;
    }
}
