package d6;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f7676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f7677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f7678c;

    public b(Object obj, long j7, TimeUnit timeUnit) {
        this.f7676a = obj;
        this.f7677b = j7;
        this.f7678c = (TimeUnit) p5.b.e(timeUnit, "unit is null");
    }

    public long a() {
        return this.f7677b;
    }

    public Object b() {
        return this.f7676a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return p5.b.c(this.f7676a, bVar.f7676a) && this.f7677b == bVar.f7677b && p5.b.c(this.f7678c, bVar.f7678c);
    }

    public int hashCode() {
        Object obj = this.f7676a;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        long j7 = this.f7677b;
        return (((iHashCode * 31) + ((int) (j7 ^ (j7 >>> 31)))) * 31) + this.f7678c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f7677b + ", unit=" + this.f7678c + ", value=" + this.f7676a + "]";
    }
}
