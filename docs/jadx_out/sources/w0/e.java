package w0;

import android.graphics.Bitmap;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class e implements s, o0.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f12550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f12551b;

    public e(Bitmap bitmap, p0.d dVar) {
        this.f12550a = (Bitmap) j1.h.e(bitmap, "Bitmap must not be null");
        this.f12551b = (p0.d) j1.h.e(dVar, "BitmapPool must not be null");
    }

    public static e e(Bitmap bitmap, p0.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // o0.p
    public void a() {
        this.f12550a.prepareToDraw();
    }

    @Override // o0.s
    public int b() {
        return j1.i.f(this.f12550a);
    }

    @Override // o0.s
    public Class c() {
        return Bitmap.class;
    }

    @Override // o0.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f12550a;
    }

    @Override // o0.s
    public void recycle() {
        this.f12551b.d(this.f12550a);
    }
}
