package zendesk.support;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import com.squareup.picasso.q;
import com.squareup.picasso.u;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$drawable;
import com.zendesk.sdk.R$id;
import e5.f;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ZendeskAvatarView extends FrameLayout {
    private static final int[] AVATAR_COLORS = {R$color.zs_avatar_view_color_01, R$color.zs_avatar_view_color_02, R$color.zs_avatar_view_color_03, R$color.zs_avatar_view_color_04, R$color.zs_avatar_view_color_05, R$color.zs_avatar_view_color_06, R$color.zs_avatar_view_color_07, R$color.zs_avatar_view_color_08, R$color.zs_avatar_view_color_09, R$color.zs_avatar_view_color_10, R$color.zs_avatar_view_color_11, R$color.zs_avatar_view_color_12, R$color.zs_avatar_view_color_13, R$color.zs_avatar_view_color_14, R$color.zs_avatar_view_color_15, R$color.zs_avatar_view_color_16, R$color.zs_avatar_view_color_17, R$color.zs_avatar_view_color_18, R$color.zs_avatar_view_color_19};
    private boolean enableOutline;
    private ImageView imageView;
    private int strokeColor;
    private int strokeWidth;
    private TextView textView;

    public ZendeskAvatarView(@NonNull Context context) {
        this(context, null, 0);
    }

    private Drawable getBackgroundShape(@ColorRes int i7) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(ContextCompat.getColor(getContext(), i7));
        if (!this.enableOutline) {
            return shapeDrawable;
        }
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable2.getPaint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setColor(this.strokeColor);
        paint.setStrokeWidth(this.strokeWidth);
        return new LayerDrawable(new Drawable[]{shapeDrawable, new InsetDrawable((Drawable) shapeDrawable2, this.strokeWidth / 2)});
    }

    private int getColorId(Object obj) {
        int[] iArr = AVATAR_COLORS;
        return iArr[Math.abs(obj.hashCode() % iArr.length)];
    }

    private void initViews() {
        TextView textView = new TextView(getContext());
        this.textView = textView;
        textView.setId(R$id.zs_avatar_view_text_view);
        this.textView.setTextColor(ContextCompat.getColor(getContext(), R$color.zs_avatar_text_color));
        this.textView.setGravity(17);
        this.textView.setTextSize(2, 16.0f);
        ImageView imageView = new ImageView(getContext());
        this.imageView = imageView;
        imageView.setId(R$id.zs_avatar_view_image_view);
        addView(this.textView);
        addView(this.imageView);
    }

    private void setTextView(@NonNull String str) {
        setBackground(getBackgroundShape(getColorId(str)));
        this.textView.setText(String.valueOf(Character.toUpperCase(str.charAt(0))));
    }

    public void setStroke(int i7, int i8) {
        this.strokeColor = i7;
        this.strokeWidth = i8;
        this.enableOutline = true;
    }

    public void showUserWithAvatarImage(@NonNull q qVar, @NonNull String str, @Nullable String str2, int i7) {
        this.imageView.setVisibility(0);
        this.imageView.setImageResource(R$color.zs_color_transparent);
        if (f.b(str2)) {
            this.textView.setVisibility(0);
            setTextView(str2);
        }
        this.imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        u uVarL = qVar.l(str);
        int i8 = i7 * 2;
        uVarL.k(i8, i8).a().j().l(PicassoTransformations.getRoundWithBorderTransformation(i7, this.strokeColor, this.strokeWidth)).f(this.imageView);
    }

    public void showUserWithIdentifier(@Nullable Object obj) {
        if (obj != null) {
            setBackground(getBackgroundShape(getColorId(obj)));
            this.imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.imageView.setImageResource(R$drawable.zs_request_list_account_icon);
            this.textView.setVisibility(4);
            this.imageView.setVisibility(0);
        }
    }

    public void showUserWithName(@NonNull String str) {
        if (f.b(str)) {
            setTextView(str);
            this.textView.setVisibility(0);
            this.imageView.setVisibility(4);
        }
    }

    public ZendeskAvatarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZendeskAvatarView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.enableOutline = false;
        this.strokeColor = 0;
        this.strokeWidth = 0;
        initViews();
    }
}
