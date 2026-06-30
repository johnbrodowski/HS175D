package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.q;

/* JADX INFO: loaded from: classes.dex */
class i extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    a5.b f6971m;

    i(q qVar, ImageView imageView, t tVar, int i7, int i8, int i9, Drawable drawable, String str, Object obj, a5.b bVar, boolean z7) {
        super(qVar, imageView, tVar, i7, i8, i9, drawable, str, obj, z7);
        this.f6971m = bVar;
    }

    @Override // com.squareup.picasso.a
    void a() {
        super.a();
        if (this.f6971m != null) {
            this.f6971m = null;
        }
    }

    @Override // com.squareup.picasso.a
    public void b(Bitmap bitmap, q.e eVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView imageView = (ImageView) this.f6899c.get();
        if (imageView == null) {
            return;
        }
        q qVar = this.f6897a;
        r.c(imageView, qVar.f7012d, bitmap, eVar, this.f6900d, qVar.f7020l);
        a5.b bVar = this.f6971m;
        if (bVar != null) {
            bVar.onSuccess();
        }
    }

    @Override // com.squareup.picasso.a
    public void c(Exception exc) {
        ImageView imageView = (ImageView) this.f6899c.get();
        if (imageView == null) {
            return;
        }
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        int i7 = this.f6903g;
        if (i7 != 0) {
            imageView.setImageResource(i7);
        } else {
            Drawable drawable2 = this.f6904h;
            if (drawable2 != null) {
                imageView.setImageDrawable(drawable2);
            }
        }
        a5.b bVar = this.f6971m;
        if (bVar != null) {
            bVar.onError(exc);
        }
    }
}
