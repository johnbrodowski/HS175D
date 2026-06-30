package zendesk.support.request;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.DrawableCompat;
import com.zendesk.sdk.R$attr;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$dimen;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$layout;
import com.zendesk.sdk.R$string;
import zendesk.support.UiUtils;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ViewAttachmentsIndicator extends FrameLayout {
    private static final int COUNT_THRESHOLD = 9;
    private static final String COUNT_THRESHOLD_TEXT = String.valueOf(9) + "+";
    private int attachmentsCount;
    private View attachmentsIndicatorBottomBorder;
    private TextView attachmentsIndicatorCounter;
    private ImageView attachmentsIndicatorIcon;
    private int colorActive;
    private int colorInactive;

    public ViewAttachmentsIndicator(@NonNull Context context) {
        super(context);
        init(context);
    }

    void enableActiveState(boolean z7) {
        DrawableCompat.setTint(DrawableCompat.wrap(this.attachmentsIndicatorIcon.getDrawable()).mutate(), z7 ? this.colorActive : this.colorInactive);
        this.attachmentsIndicatorIcon.invalidate();
    }

    int getAttachmentsCount() {
        return this.attachmentsCount;
    }

    void init(@NonNull Context context) {
        View.inflate(context, R$layout.zs_view_request_attachments_indicator, this);
        if (isInEditMode()) {
            return;
        }
        this.attachmentsIndicatorIcon = (ImageView) findViewById(R$id.attachments_indicator_icon);
        this.attachmentsIndicatorBottomBorder = findViewById(R$id.attachments_indicator_bottom_border);
        this.attachmentsIndicatorCounter = (TextView) findViewById(R$id.attachments_indicator_counter);
        this.colorActive = UiUtils.themeAttributeToColor(R$attr.colorPrimary, context, R$color.zs_request_fallback_color_primary);
        this.colorInactive = UiUtils.resolveColor(R$color.zs_request_attachment_indicator_color_inactive, context);
        ((GradientDrawable) ((LayerDrawable) this.attachmentsIndicatorCounter.getBackground()).findDrawableByLayerId(R$id.inner_circle)).setColor(this.colorActive);
        getContext().getString(R$string.zs_request_attachment_indicator_accessibility);
        setContentDescription(UtilsAttachment.getContentDescriptionForAttachmentButton(getContext(), getAttachmentsCount()));
    }

    void reset() {
        setCounterVisible(false);
        setAttachmentsCount(0);
        setBottomBorderVisible(false);
        enableActiveState(false);
    }

    void setAttachmentsCount(int i7) {
        this.attachmentsCount = i7;
        int i8 = i7 > 9 ? R$dimen.zs_request_attachment_indicator_counter_width_double_digit : R$dimen.zs_request_attachment_indicator_counter_width_single_digit;
        ViewGroup.LayoutParams layoutParams = this.attachmentsIndicatorCounter.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelSize(i8);
        this.attachmentsIndicatorCounter.setLayoutParams(layoutParams);
        this.attachmentsIndicatorCounter.setText(i7 > 9 ? COUNT_THRESHOLD_TEXT : String.valueOf(i7));
        boolean z7 = i7 > 0;
        setCounterVisible(z7);
        setBottomBorderVisible(z7);
        enableActiveState(z7);
        setContentDescription(UtilsAttachment.getContentDescriptionForAttachmentButton(getContext(), getAttachmentsCount()));
    }

    void setBottomBorderVisible(boolean z7) {
        this.attachmentsIndicatorBottomBorder.setVisibility(z7 ? 0 : 4);
    }

    void setCounterVisible(boolean z7) {
        this.attachmentsIndicatorCounter.setVisibility(z7 ? 0 : 4);
    }

    public ViewAttachmentsIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public ViewAttachmentsIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        init(context);
    }

    public ViewAttachmentsIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7, @StyleRes int i8) {
        super(context, attributeSet, i7, i8);
        init(context);
    }
}
