package w0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class n implements s, o0.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f12582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f12583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.d f12584c;

    n(Resources resources, p0.d dVar, Bitmap bitmap) {
        this.f12583b = (Resources) j1.h.d(resources);
        this.f12584c = (p0.d) j1.h.d(dVar);
        this.f12582a = (Bitmap) j1.h.d(bitmap);
    }

    public static n e(Context context, Bitmap bitmap) {
        return f(context.getResources(), i0.c.b(context).e(), bitmap);
    }

    public static n f(Resources resources, p0.d dVar, Bitmap bitmap) {
        return new n(resources, dVar, bitmap);
    }

    @Override // o0.p
    public void a() {
        this.f12582a.prepareToDraw();
    }

    @Override // o0.s
    public int b() {
        return j1.i.f(this.f12582a);
    }

    @Override // o0.s
    public Class c() {
        return BitmapDrawable.class;
    }

    @Override // o0.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f12583b, this.f12582a);
    }

    @Override // o0.s
    public void recycle() {
        this.f12584c.d(this.f12582a);
    }
}
