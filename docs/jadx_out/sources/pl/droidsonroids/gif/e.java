package pl.droidsonroids.gif;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List f10185a = Arrays.asList("raw", "drawable", "mipmap");

    static void a(int i7, Drawable drawable) {
        if (drawable instanceof pl.droidsonroids.gif.b) {
            ((pl.droidsonroids.gif.b) drawable).h(i7);
        }
    }

    static float b(Resources resources, int i7) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i7, typedValue, true);
        int i8 = typedValue.density;
        if (i8 == 0) {
            i8 = 160;
        } else if (i8 == 65535) {
            i8 = 0;
        }
        int i9 = resources.getDisplayMetrics().densityDpi;
        if (i8 <= 0 || i9 <= 0) {
            return 1.0f;
        }
        return i9 / i8;
    }

    static a c(ImageView imageView, AttributeSet attributeSet, int i7, int i8) {
        if (attributeSet == null || imageView.isInEditMode()) {
            return new a();
        }
        a aVar = new a(imageView, attributeSet, i7, i8);
        int i9 = aVar.f10189b;
        if (i9 >= 0) {
            a(i9, imageView.getDrawable());
            a(i9, imageView.getBackground());
        }
        return aVar;
    }

    static boolean d(ImageView imageView, Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            imageView.setImageDrawable(new pl.droidsonroids.gif.b(imageView.getContext().getContentResolver(), uri));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    static boolean e(ImageView imageView, boolean z7, int i7) {
        Resources resources = imageView.getResources();
        if (resources != null) {
            try {
                if (!f10185a.contains(resources.getResourceTypeName(i7))) {
                    return false;
                }
                pl.droidsonroids.gif.b bVar = new pl.droidsonroids.gif.b(resources, i7);
                if (z7) {
                    imageView.setImageDrawable(bVar);
                    return true;
                }
                imageView.setBackground(bVar);
                return true;
            } catch (Resources.NotFoundException | IOException unused) {
            }
        }
        return false;
    }

    static class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f10186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f10187d;

        a(ImageView imageView, AttributeSet attributeSet, int i7, int i8) {
            super(imageView, attributeSet, i7, i8);
            this.f10186c = a(imageView, attributeSet, true);
            this.f10187d = a(imageView, attributeSet, false);
        }

        private static int a(ImageView imageView, AttributeSet attributeSet, boolean z7) {
            int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", z7 ? "src" : "background", 0);
            if (attributeResourceValue > 0) {
                if (e.f10185a.contains(imageView.getResources().getResourceTypeName(attributeResourceValue)) && !e.e(imageView, z7, attributeResourceValue)) {
                    return attributeResourceValue;
                }
            }
            return 0;
        }

        a() {
            this.f10186c = 0;
            this.f10187d = 0;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f10188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f10189b;

        b(View view, AttributeSet attributeSet, int i7, int i8) {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, R$styleable.GifView, i7, i8);
            this.f10188a = typedArrayObtainStyledAttributes.getBoolean(R$styleable.GifView_freezesAnimation, false);
            this.f10189b = typedArrayObtainStyledAttributes.getInt(R$styleable.GifView_loopCount, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        b() {
            this.f10188a = false;
            this.f10189b = -1;
        }
    }
}
