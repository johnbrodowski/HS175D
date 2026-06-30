package p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f0.a f9974c = new f0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9976b;

    protected a(long j7) {
        this.f9975a = j7;
        this.f9976b = Long.numberOfTrailingZeros(j7);
    }

    public static final String b(long j7) {
        int i7 = -1;
        while (j7 != 0 && (i7 = i7 + 1) < 63 && ((j7 >> i7) & 1) == 0) {
        }
        if (i7 >= 0) {
            f0.a aVar = f9974c;
            if (i7 < aVar.f7834b) {
                return (String) aVar.get(i7);
            }
        }
        return null;
    }

    public static final long c(String str) {
        int i7 = 0;
        while (true) {
            f0.a aVar = f9974c;
            if (i7 >= aVar.f7834b) {
                return 0L;
            }
            if (((String) aVar.get(i7)).compareTo(str) == 0) {
                return 1 << i7;
            }
            i7++;
        }
    }

    protected static final long d(String str) {
        long jC = c(str);
        if (jC > 0) {
            return jC;
        }
        f9974c.a(str);
        return 1 << (r0.f7834b - 1);
    }

    protected boolean a(a aVar) {
        return aVar.hashCode() == hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f9975a != aVar.f9975a) {
            return false;
        }
        return a(aVar);
    }

    public int hashCode() {
        return this.f9976b * 7489;
    }

    public String toString() {
        return b(this.f9975a);
    }
}
