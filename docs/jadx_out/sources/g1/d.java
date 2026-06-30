package g1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import h1.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends i implements b.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animatable f8222f;

    public d(ImageView imageView) {
        super(imageView);
    }

    private void l(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f8222f = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f8222f = animatable;
        animatable.start();
    }

    private void o(Object obj) {
        l(obj);
        n(obj);
    }

    @Override // g1.h
    public void c(Object obj, h1.b bVar) {
        if (bVar == null || !bVar.a(obj, this)) {
            o(obj);
        } else {
            l(obj);
        }
    }

    @Override // g1.a, g1.h
    public void d(Drawable drawable) {
        super.d(drawable);
        o(null);
        m(drawable);
    }

    @Override // g1.a, g1.h
    public void f(Drawable drawable) {
        super.f(drawable);
        o(null);
        m(drawable);
    }

    @Override // g1.i, g1.a, g1.h
    public void h(Drawable drawable) {
        super.h(drawable);
        o(null);
        m(drawable);
    }

    public void m(Drawable drawable) {
        ((ImageView) this.f8227b).setImageDrawable(drawable);
    }

    protected abstract void n(Object obj);

    @Override // g1.a, c1.i
    public void onStart() {
        Animatable animatable = this.f8222f;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // g1.a, c1.i
    public void onStop() {
        Animatable animatable = this.f8222f;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
