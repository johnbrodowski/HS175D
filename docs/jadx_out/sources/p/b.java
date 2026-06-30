package p;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Iterable, Comparator, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f9977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f0.a f9978b = new f0.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f9979c = true;

    private final void d(long j7) {
        this.f9977a = j7 | this.f9977a;
    }

    public int a() {
        j();
        int i7 = this.f9978b.f7834b;
        long jHashCode = this.f9977a + 71;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            i8 = (i8 * 7) & 65535;
            jHashCode += this.f9977a * ((long) ((a) this.f9978b.get(i9)).hashCode()) * ((long) i8);
        }
        return (int) ((jHashCode >> 32) ^ jHashCode);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compare(a aVar, a aVar2) {
        return (int) (aVar.f9975a - aVar2.f9975a);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        if (bVar == this) {
            return 0;
        }
        long j7 = this.f9977a;
        long j8 = bVar.f9977a;
        if (j7 != j8) {
            return j7 < j8 ? -1 : 1;
        }
        j();
        bVar.j();
        int i7 = 0;
        while (true) {
            f0.a aVar = this.f9978b;
            if (i7 >= aVar.f7834b) {
                return 0;
            }
            int iCompareTo = ((a) aVar.get(i7)).compareTo((a) bVar.f9978b.get(i7));
            if (iCompareTo != 0) {
                if (iCompareTo < 0) {
                    return -1;
                }
                return iCompareTo > 0 ? 1 : 0;
            }
            i7++;
        }
    }

    public final a e(long j7) {
        if (!f(j7)) {
            return null;
        }
        int i7 = 0;
        while (true) {
            f0.a aVar = this.f9978b;
            if (i7 >= aVar.f7834b) {
                return null;
            }
            if (((a) aVar.get(i7)).f9975a == j7) {
                return (a) this.f9978b.get(i7);
            }
            i7++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return h((b) obj, true);
    }

    public final boolean f(long j7) {
        return j7 != 0 && (this.f9977a & j7) == j7;
    }

    protected int g(long j7) {
        if (!f(j7)) {
            return -1;
        }
        int i7 = 0;
        while (true) {
            f0.a aVar = this.f9978b;
            if (i7 >= aVar.f7834b) {
                return -1;
            }
            if (((a) aVar.get(i7)).f9975a == j7) {
                return i7;
            }
            i7++;
        }
    }

    public final boolean h(b bVar, boolean z7) {
        if (bVar == this) {
            return true;
        }
        if (bVar == null || this.f9977a != bVar.f9977a) {
            return false;
        }
        if (!z7) {
            return true;
        }
        j();
        bVar.j();
        int i7 = 0;
        while (true) {
            f0.a aVar = this.f9978b;
            if (i7 >= aVar.f7834b) {
                return true;
            }
            if (!((a) aVar.get(i7)).a((a) bVar.f9978b.get(i7))) {
                return false;
            }
            i7++;
        }
    }

    public int hashCode() {
        return a();
    }

    public final void i(a aVar) {
        int iG = g(aVar.f9975a);
        if (iG < 0) {
            d(aVar.f9975a);
            this.f9978b.a(aVar);
            this.f9979c = false;
        } else {
            this.f9978b.j(iG, aVar);
        }
        j();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f9978b.iterator();
    }

    public final void j() {
        if (this.f9979c) {
            return;
        }
        this.f9978b.sort(this);
        this.f9979c = true;
    }
}
