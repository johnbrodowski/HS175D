package f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8050c;

    public w() {
        this(16, Integer.MAX_VALUE);
    }

    public void a(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("objects cannot be null.");
        }
        a aVar2 = this.f8050c;
        int i7 = this.f8048a;
        for (int i8 = 0; i8 < aVar.f7834b; i8++) {
            Object obj = aVar.get(i8);
            if (obj != null) {
                if (aVar2.f7834b < i7) {
                    aVar2.a(obj);
                }
                b(obj);
            }
        }
        this.f8049b = Math.max(this.f8049b, aVar2.f7834b);
    }

    public w(int i7, int i8) {
        this.f8050c = new a(false, i7);
        this.f8048a = i8;
    }

    protected void b(Object obj) {
    }
}
