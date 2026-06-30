package f0;

/* JADX INFO: loaded from: classes.dex */
public class z extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f8064a;

    public z(String str, Throwable th) {
        super(str, th);
    }

    public void a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("info cannot be null.");
        }
        if (this.f8064a == null) {
            this.f8064a = new f0(512);
        }
        this.f8064a.append('\n');
        this.f8064a.n(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f8064a == null) {
            return super.getMessage();
        }
        f0 f0Var = new f0(512);
        f0Var.n(super.getMessage());
        if (f0Var.length() > 0) {
            f0Var.append('\n');
        }
        f0Var.n("Serialization trace:");
        f0Var.j(this.f8064a);
        return f0Var.toString();
    }

    public z(String str) {
        super(str);
    }

    public z(Throwable th) {
        super("", th);
    }
}
