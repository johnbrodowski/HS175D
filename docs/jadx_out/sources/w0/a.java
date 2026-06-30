package w0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class a implements l0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0.k f12542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f12543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.d f12544c;

    public a(Resources resources, p0.d dVar, l0.k kVar) {
        this.f12543b = (Resources) j1.h.d(resources);
        this.f12544c = (p0.d) j1.h.d(dVar);
        this.f12542a = (l0.k) j1.h.d(kVar);
    }

    @Override // l0.k
    public s a(Object obj, int i7, int i8, l0.j jVar) {
        s sVarA = this.f12542a.a(obj, i7, i8, jVar);
        if (sVarA == null) {
            return null;
        }
        return n.f(this.f12543b, this.f12544c, (Bitmap) sVarA.get());
    }

    @Override // l0.k
    public boolean b(Object obj, l0.j jVar) {
        return this.f12542a.b(obj, jVar);
    }
}
