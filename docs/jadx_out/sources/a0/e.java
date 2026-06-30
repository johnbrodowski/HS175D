package a0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class e implements Serializable {
    private static final long serialVersionUID = -1240652082930747866L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f42a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f43b;

    public e(i iVar, float f7) {
        i iVar2 = new i();
        this.f42a = iVar2;
        this.f43b = 0.0f;
        iVar2.o(iVar).k();
        this.f43b = f7;
    }

    public void a(i iVar, i iVar2, i iVar3) {
        this.f42a.o(iVar).q(iVar2).c(iVar2.f62a - iVar3.f62a, iVar2.f63b - iVar3.f63b, iVar2.f64c - iVar3.f64c).k();
        this.f43b = -iVar.e(this.f42a);
    }

    public String toString() {
        return this.f42a.toString() + ", " + this.f43b;
    }
}
