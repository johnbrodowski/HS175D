package r;

import a0.i;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f10339b = new i();

    public boolean a(b bVar) {
        return bVar != null && (bVar == this || (this.f10338a.equals(bVar.f10338a) && this.f10339b.equals(bVar.f10339b)));
    }

    public b b(float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f10338a.d(f7, f8, f9, 1.0f);
        this.f10339b.n(f10, f11, f12).k();
        return this;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && a((b) obj);
    }
}
