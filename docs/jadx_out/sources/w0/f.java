package w0;

import android.content.Context;
import android.graphics.Bitmap;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements l0.m {
    @Override // l0.m
    public final s a(Context context, s sVar, int i7, int i8) {
        if (!j1.i.l(i7, i8)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i7 + " or height: " + i8 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        p0.d dVarE = i0.c.b(context).e();
        Bitmap bitmap = (Bitmap) sVar.get();
        if (i7 == Integer.MIN_VALUE) {
            i7 = bitmap.getWidth();
        }
        if (i8 == Integer.MIN_VALUE) {
            i8 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarE, bitmap, i7, i8);
        return bitmap.equals(bitmapC) ? sVar : e.e(bitmapC, dVarE);
    }

    protected abstract Bitmap c(p0.d dVar, Bitmap bitmap, int i7, int i8);
}
