package t;

import a0.i;
import n.h;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b0.a f10614i = new b0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f10619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f10620f = new i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f10621g = new i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10622h = -1.0f;

    public boolean a(b bVar) {
        return bVar == this || (bVar != null && bVar.f10619e == this.f10619e && bVar.f10616b == this.f10616b && bVar.f10617c == this.f10617c && bVar.f10618d == this.f10618d);
    }

    public void b() {
        h hVar = this.f10619e;
        b0.a aVar = f10614i;
        hVar.f(aVar, this.f10617c, this.f10618d);
        aVar.c(this.f10620f);
        aVar.d(this.f10621g).m(0.5f);
        this.f10622h = this.f10621g.g();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return a((b) obj);
        }
        return false;
    }
}
