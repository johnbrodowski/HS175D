package b0;

import a0.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static i f215c = new i();
    private static final long serialVersionUID = -620692054835390878L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f217b;

    public b(i iVar, i iVar2) {
        i iVar3 = new i();
        this.f216a = iVar3;
        i iVar4 = new i();
        this.f217b = iVar4;
        iVar3.o(iVar);
        iVar4.o(iVar2).k();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f217b.equals(bVar.f217b) && this.f216a.equals(bVar.f216a);
    }

    public int hashCode() {
        return ((this.f217b.hashCode() + 73) * 73) + this.f216a.hashCode();
    }

    public String toString() {
        return "ray [" + this.f216a + ":" + this.f217b + "]";
    }
}
