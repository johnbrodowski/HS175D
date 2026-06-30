package zendesk.commonui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static int a(int i7, Context context) {
        return ContextCompat.getColor(context, i7);
    }

    public static void b(int i7, Drawable drawable, View view) {
        if (drawable == null) {
            c5.a.e("UiUtils", "Drawable is null, cannot apply a tint", new Object[0]);
            return;
        }
        DrawableCompat.setTint(DrawableCompat.wrap(drawable).mutate(), i7);
        if (view != null) {
            view.invalidate();
        }
    }

    public static int c(int i7, Context context, int i8) {
        if (i7 == 0 || context == null || i8 == 0) {
            c5.a.b("UiUtils", "themeAttributeId, context, and fallbackColorId are required.", new Object[0]);
            return ViewCompat.MEASURED_STATE_MASK;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            int i9 = typedValue.resourceId;
            return i9 == 0 ? typedValue.data : a(i9, context);
        }
        c5.a.e("UiUtils", String.format(Locale.US, "Resource %d not found. Resource is either missing or you are using a non-ui context.", Integer.valueOf(i7)), new Object[0]);
        return a(i8, context);
    }
}
