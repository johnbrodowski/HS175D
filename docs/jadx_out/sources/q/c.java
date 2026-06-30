package q;

/* JADX INFO: loaded from: classes.dex */
public class c extends p.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f10211e = p.a.d("directionalLights");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0.a f10212d;

    public c() {
        super(f10211e);
        this.f10212d = new f0.a(1);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(p.a aVar) {
        long j7 = this.f9975a;
        long j8 = aVar.f9975a;
        if (j7 != j8) {
            return j7 < j8 ? -1 : 1;
        }
        return 0;
    }

    @Override // p.a
    public int hashCode() {
        int iHashCode = super.hashCode();
        for (r.b bVar : this.f10212d) {
            iHashCode = (iHashCode * 1229) + (bVar == null ? 0 : bVar.hashCode());
        }
        return iHashCode;
    }
}
