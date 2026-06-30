package y2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2.h f13152a;

    j0() {
        this.f13152a = null;
    }

    protected abstract void a();

    final i2.h b() {
        return this.f13152a;
    }

    public final void c(Exception exc) {
        i2.h hVar = this.f13152a;
        if (hVar != null) {
            hVar.d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e8) {
            c(e8);
        }
    }

    public j0(i2.h hVar) {
        this.f13152a = hVar;
    }
}
