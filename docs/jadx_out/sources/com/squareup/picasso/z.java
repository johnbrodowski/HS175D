package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.q;

/* JADX INFO: loaded from: classes.dex */
final class z extends a {
    z(q qVar, y yVar, t tVar, int i7, int i8, Drawable drawable, String str, Object obj, int i9) {
        super(qVar, yVar, tVar, i7, i8, i9, drawable, str, obj, false);
    }

    @Override // com.squareup.picasso.a
    void b(Bitmap bitmap, q.e eVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        y yVar = (y) k();
        if (yVar != null) {
            yVar.onBitmapLoaded(bitmap, eVar);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.a
    void c(Exception exc) {
        y yVar = (y) k();
        if (yVar != null) {
            if (this.f6903g != 0) {
                yVar.onBitmapFailed(exc, this.f6897a.f7012d.getResources().getDrawable(this.f6903g));
            } else {
                yVar.onBitmapFailed(exc, this.f6904h);
            }
        }
    }
}
