package v2;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    static d a(int i7) {
        return i7 != 0 ? i7 != 1 ? b() : new e() : new l();
    }

    static d b() {
        return new l();
    }

    static f c() {
        return new f();
    }

    public static void d(View view, float f7) {
        Drawable background = view.getBackground();
        if (background instanceof h) {
            ((h) background).Z(f7);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof h) {
            f(view, (h) background);
        }
    }

    public static void f(View view, h hVar) {
        if (hVar.R()) {
            hVar.e0(q.g(view));
        }
    }
}
