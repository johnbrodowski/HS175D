package w0;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class b implements l0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0.d f12545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.l f12546b;

    public b(p0.d dVar, l0.l lVar) {
        this.f12545a = dVar;
        this.f12546b = lVar;
    }

    @Override // l0.l
    public l0.c b(l0.j jVar) {
        return this.f12546b.b(jVar);
    }

    @Override // l0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(s sVar, File file, l0.j jVar) {
        return this.f12546b.a(new e(((BitmapDrawable) sVar.get()).getBitmap(), this.f12545a), file, jVar);
    }
}
