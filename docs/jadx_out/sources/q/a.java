package q;

import f0.r;

/* JADX INFO: loaded from: classes.dex */
public class a extends p.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f10197h = p.a.d("blended");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10201g;

    public a(boolean z7, int i7, int i8, float f7) {
        super(f10197h);
        this.f10198d = z7;
        this.f10199e = i7;
        this.f10200f = i8;
        this.f10201g = f7;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(p.a aVar) {
        long j7 = this.f9975a;
        long j8 = aVar.f9975a;
        if (j7 != j8) {
            return (int) (j7 - j8);
        }
        a aVar2 = (a) aVar;
        boolean z7 = this.f10198d;
        if (z7 != aVar2.f10198d) {
            return z7 ? 1 : -1;
        }
        int i7 = this.f10199e;
        int i8 = aVar2.f10199e;
        if (i7 != i8) {
            return i7 - i8;
        }
        int i9 = this.f10200f;
        int i10 = aVar2.f10200f;
        if (i9 != i10) {
            return i9 - i10;
        }
        if (a0.d.a(this.f10201g, aVar2.f10201g)) {
            return 0;
        }
        return this.f10201g < aVar2.f10201g ? 1 : -1;
    }

    @Override // p.a
    public int hashCode() {
        return (((((((super.hashCode() * 947) + (this.f10198d ? 1 : 0)) * 947) + this.f10199e) * 947) + this.f10200f) * 947) + r.b(this.f10201g);
    }

    public a(int i7, int i8, float f7) {
        this(true, i7, i8, f7);
    }
}
