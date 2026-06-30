package q;

import f0.r;

/* JADX INFO: loaded from: classes.dex */
public class d extends p.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f10213e = p.a.d("shininess");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f10214f = p.a.d("alphaTest");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10215d;

    public d(long j7, float f7) {
        super(j7);
        this.f10215d = f7;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(p.a aVar) {
        long j7 = this.f9975a;
        long j8 = aVar.f9975a;
        if (j7 != j8) {
            return (int) (j7 - j8);
        }
        float f7 = ((d) aVar).f10215d;
        if (a0.d.a(this.f10215d, f7)) {
            return 0;
        }
        return this.f10215d < f7 ? -1 : 1;
    }

    @Override // p.a
    public int hashCode() {
        return (super.hashCode() * 977) + r.b(this.f10215d);
    }
}
