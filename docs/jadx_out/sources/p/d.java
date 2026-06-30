package p;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f9980e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9981d;

    public d() {
        StringBuilder sb = new StringBuilder();
        sb.append("mtl");
        int i7 = f9980e + 1;
        f9980e = i7;
        sb.append(i7);
        this(sb.toString());
    }

    @Override // p.b, java.util.Comparator
    public boolean equals(Object obj) {
        return (obj instanceof d) && (obj == this || (((d) obj).f9981d.equals(this.f9981d) && super.equals(obj)));
    }

    @Override // p.b
    public int hashCode() {
        return super.hashCode() + (this.f9981d.hashCode() * 3);
    }

    public d(String str) {
        this.f9981d = str;
    }
}
