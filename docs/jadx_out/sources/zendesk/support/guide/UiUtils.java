package zendesk.support.guide;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import c5.a;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class UiUtils {
    private static final String LOG_TAG = "UiUtils";

    private UiUtils() {
    }

    public static CharSequence decodeHtmlEntities(String str) {
        return Html.fromHtml(str, 0);
    }

    public static int resolveColor(@ColorRes int i7, @NonNull Context context) {
        return ContextCompat.getColor(context, i7);
    }

    public static void setTint(@ColorInt int i7, @Nullable Drawable drawable, @Nullable View view) {
        if (drawable == null) {
            a.e(LOG_TAG, "Drawable is null, cannot apply a tint", new Object[0]);
            return;
        }
        DrawableCompat.setTint(DrawableCompat.wrap(drawable).mutate(), i7);
        if (view != null) {
            view.invalidate();
        }
    }

    public static void setVisibility(View view, int i7) {
        if (view == null) {
            a.k(LOG_TAG, "View is null and can't change visibility", new Object[0]);
        } else {
            view.setVisibility(i7);
        }
    }

    @ColorInt
    public static int themeAttributeToColor(@AttrRes int i7, @NonNull Context context, @ColorRes int i8) {
        if (i7 == 0 || context == null || i8 == 0) {
            a.b(LOG_TAG, "themeAttributeId, context, and fallbackColorId are required.", new Object[0]);
            return ViewCompat.MEASURED_STATE_MASK;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            int i9 = typedValue.resourceId;
            return i9 == 0 ? typedValue.data : resolveColor(i9, context);
        }
        a.e(LOG_TAG, String.format(Locale.US, "Resource %d not found. Resource is either missing or you are using a non-ui context.", Integer.valueOf(i7)), new Object[0]);
        return resolveColor(i8, context);
    }

    public int themeAttributeToPixels(@AttrRes int i7, Context context, int i8, float f7) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return Math.round(typedValue.getDimension(context.getResources().getDisplayMetrics()));
        }
        a.e(LOG_TAG, String.format(Locale.US, "Resource %d not found. Resource is either missing or you are using a non-ui context.", Integer.valueOf(i7)), new Object[0]);
        return Math.round(TypedValue.applyDimension(i8, f7, context.getResources().getDisplayMetrics()));
    }
}
