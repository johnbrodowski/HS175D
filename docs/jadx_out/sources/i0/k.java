package i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h1.c f8455a = h1.a.b();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final k clone() {
        try {
            return (k) super.clone();
        } catch (CloneNotSupportedException e8) {
            throw new RuntimeException(e8);
        }
    }

    final h1.c b() {
        return this.f8455a;
    }
}
