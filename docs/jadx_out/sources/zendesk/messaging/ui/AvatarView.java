package zendesk.messaging.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.squareup.picasso.q;
import com.squareup.picasso.u;
import zendesk.commonui.b;
import zendesk.commonui.d;
import zendesk.messaging.R$array;
import zendesk.messaging.R$attr;
import zendesk.messaging.R$color;
import zendesk.messaging.R$dimen;
import zendesk.messaging.R$id;
import zendesk.messaging.R$layout;
import zendesk.messaging.R$styleable;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AvatarView extends FrameLayout {
    private final int avatarSize;
    private final int[] colorPalette;
    private final ImageView imageView;
    private final int outlineColor;
    private final int outlineSize;
    private final TextView textView;

    public AvatarView(@NonNull Context context) {
        this(context, null, 0);
    }

    private Drawable generateBackground(@NonNull Object obj) {
        int i7 = this.colorPalette[Math.abs(obj.hashCode() % this.colorPalette.length)];
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(i7);
        if (this.outlineSize <= 0) {
            return shapeDrawable;
        }
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable2.getPaint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setColor(this.outlineColor);
        paint.setStrokeWidth(this.outlineSize);
        return new LayerDrawable(new Drawable[]{shapeDrawable, new InsetDrawable((Drawable) shapeDrawable2, this.outlineSize / 2)});
    }

    public void showDefault(@DrawableRes int i7, @NonNull Object obj) {
        setBackground(generateBackground(obj));
        this.imageView.setImageResource(i7);
        this.textView.setVisibility(8);
        this.imageView.setVisibility(0);
    }

    public void showDrawable(@DrawableRes int i7) {
        setBackground(null);
        this.imageView.setImageResource(i7);
        this.textView.setVisibility(8);
        this.imageView.setVisibility(0);
    }

    public void showImage(@NonNull q qVar, @NonNull String str) {
        if (this.avatarSize - this.outlineSize > 0) {
            setBackground(null);
            this.imageView.setImageResource(R$color.zui_color_transparent);
            this.imageView.setVisibility(0);
            this.textView.setVisibility(8);
            u uVarL = qVar.l(str);
            int i7 = this.avatarSize;
            int i8 = this.outlineSize;
            uVarL.k(i7 - i8, i7 - i8).a().j().l(b.a(this.avatarSize, this.outlineColor, this.outlineSize)).f(this.imageView);
        }
    }

    public void showLetter(@NonNull String str, @NonNull Object obj) {
        setBackground(generateBackground(obj));
        this.textView.setText(str);
        this.textView.setVisibility(0);
        this.imageView.setVisibility(8);
    }

    public AvatarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AvatarView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R$layout.zui_view_avatar, this);
        Resources resources = getResources();
        int color = resources.getColor(R$color.zui_color_white_80);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.zui_avatar_view_outline);
        int iC = d.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        this.imageView = (ImageView) findViewById(R$id.zui_avatar_image);
        TextView textView = (TextView) findViewById(R$id.zui_avatar_letter);
        this.textView = textView;
        this.avatarSize = resources.getDimensionPixelSize(R$dimen.zui_avatar_view_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AvatarView);
        this.colorPalette = resources.getIntArray(typedArrayObtainStyledAttributes.getResourceId(R$styleable.AvatarView_colorPalette, R$array.zui_avatar_view__background_color_palette));
        this.outlineSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AvatarView_outlineSize, dimensionPixelOffset);
        this.outlineColor = typedArrayObtainStyledAttributes.getColor(R$styleable.AvatarView_outlineColor, iC);
        textView.setTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.AvatarView_textColor, color));
        typedArrayObtainStyledAttributes.recycle();
    }
}
