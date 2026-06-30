package x;

import n.l;

/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n.g f12781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.b f12782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l.b f12783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l.c f12784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l.c f12785e;

    public i(n.g gVar, l.b bVar, l.b bVar2, l.c cVar, l.c cVar2) {
        this.f12781a = null;
        b(gVar, bVar, bVar2, cVar, cVar2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        if (iVar == this) {
            return 0;
        }
        n.g gVar = this.f12781a;
        int i7 = gVar == null ? 0 : gVar.f9111a;
        n.g gVar2 = iVar.f12781a;
        int i8 = gVar2 == null ? 0 : gVar2.f9111a;
        if (i7 != i8) {
            return i7 - i8;
        }
        int iJ = gVar == null ? 0 : gVar.j();
        n.g gVar3 = iVar.f12781a;
        int iJ2 = gVar3 == null ? 0 : gVar3.j();
        if (iJ != iJ2) {
            return iJ - iJ2;
        }
        l.b bVar = this.f12782b;
        if (bVar != iVar.f12782b) {
            int iB = bVar == null ? 0 : bVar.b();
            l.b bVar2 = iVar.f12782b;
            return iB - (bVar2 != null ? bVar2.b() : 0);
        }
        l.b bVar3 = this.f12783c;
        if (bVar3 != iVar.f12783c) {
            int iB2 = bVar3 == null ? 0 : bVar3.b();
            l.b bVar4 = iVar.f12783c;
            return iB2 - (bVar4 != null ? bVar4.b() : 0);
        }
        l.c cVar = this.f12784d;
        if (cVar != iVar.f12784d) {
            int iB3 = cVar == null ? 0 : cVar.b();
            l.c cVar2 = iVar.f12784d;
            return iB3 - (cVar2 != null ? cVar2.b() : 0);
        }
        l.c cVar3 = this.f12785e;
        if (cVar3 == iVar.f12785e) {
            return 0;
        }
        int iB4 = cVar3 == null ? 0 : cVar3.b();
        l.c cVar4 = iVar.f12785e;
        return iB4 - (cVar4 != null ? cVar4.b() : 0);
    }

    public void b(n.g gVar, l.b bVar, l.b bVar2, l.c cVar, l.c cVar2) {
        this.f12781a = gVar;
        this.f12782b = bVar;
        this.f12783c = bVar2;
        this.f12784d = cVar;
        this.f12785e = cVar2;
    }

    public void c(i iVar) {
        this.f12781a = iVar.f12781a;
        this.f12782b = iVar.f12782b;
        this.f12783c = iVar.f12783c;
        this.f12784d = iVar.f12784d;
        this.f12785e = iVar.f12785e;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.f12781a == this.f12781a && iVar.f12782b == this.f12782b && iVar.f12783c == this.f12783c && iVar.f12784d == this.f12784d && iVar.f12785e == this.f12785e;
    }

    public int hashCode() {
        n.g gVar = this.f12781a;
        long j7 = ((((long) (gVar == null ? 0 : gVar.f9111a)) * 811) + ((long) (gVar == null ? 0 : gVar.j()))) * 811;
        l.b bVar = this.f12782b;
        long jB = (j7 + ((long) (bVar == null ? 0 : bVar.b()))) * 811;
        l.b bVar2 = this.f12783c;
        long jB2 = (jB + ((long) (bVar2 == null ? 0 : bVar2.b()))) * 811;
        l.c cVar = this.f12784d;
        long jB3 = (jB2 + ((long) (cVar == null ? 0 : cVar.b()))) * 811;
        l.c cVar2 = this.f12785e;
        long jB4 = jB3 + ((long) (cVar2 != null ? cVar2.b() : 0));
        return (int) ((jB4 >> 32) ^ jB4);
    }

    public i(n.g gVar) {
        this(gVar, null, null, null, null);
    }

    public i() {
        this.f12781a = null;
    }
}
