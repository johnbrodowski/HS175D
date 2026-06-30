package b1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import j1.h;
import o0.s;
import w0.n;

/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f221b;

    public b(Resources resources, p0.d dVar) {
        this.f220a = (Resources) h.d(resources);
        this.f221b = (p0.d) h.d(dVar);
    }

    @Override // b1.d
    public s a(s sVar) {
        return n.f(this.f220a, this.f221b, (Bitmap) sVar.get());
    }
}
