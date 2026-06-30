package f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final f.a f7902a;

    public j0() {
        f.a aVar = f.f.f7817a;
        this.f7902a = aVar;
        if (aVar == null) {
            throw new IllegalStateException("Gdx.app not available.");
        }
    }
}
