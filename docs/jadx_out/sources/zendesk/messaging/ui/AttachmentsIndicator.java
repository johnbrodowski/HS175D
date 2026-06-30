package zendesk.messaging.ui;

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
import zendesk.commonui.d;
import zendesk.messaging.R$attr;
import zendesk.messaging.R$color;
import zendesk.messaging.R$dimen;
import zendesk.messaging.R$id;
import zendesk.messaging.R$layout;
import zendesk.messaging.R$string;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AttachmentsIndicator extends FrameLayout {
    private static final String COUNT_THRESHOLD_TEXT = String.valueOf(9) + "+";
    private int attachmentsCount;
    private View attachmentsIndicatorBottomBorder;
    private TextView attachmentsIndicatorCounter;
    private ImageView attachmentsIndicatorIcon;
    private int colorActive;
    private int colorInactive;

    public AttachmentsIndicator(@NonNull Context context) {
        super(context);
        init(context);
    }

    static String getContentDescriptionForAttachmentButton(Context context, int i7) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(R$string.zui_attachment_indicator_accessibility));
        sb.append(". ");
        if (i7 == 0) {
            sb.append(context.getString(R$string.zui_attachment_indicator_no_attachments_selected_accessibility));
        } else if (i7 == 1) {
            sb.append(context.getString(R$string.zui_attachment_indicator_one_attachments_selected_accessibility));
        } else {
            sb.append(context.getString(R$string.zui_attachment_indicator_n_attachments_selected_accessibility, Integer.valueOf(i7)));
        }
        return sb.toString();
    }

    void enableActiveState(boolean z7) {
        d.b(z7 ? this.colorActive : this.colorInactive, this.attachmentsIndicatorIcon.getDrawable(), this.attachmentsIndicatorIcon);
    }

    int getAttachmentsCount() {
        return this.attachmentsCount;
    }

    void init(@NonNull Context context) {
        View.inflate(context, R$layout.zui_view_attachments_indicator, this);
        if (isInEditMode()) {
            return;
        }
        this.attachmentsIndicatorIcon = (ImageView) findViewById(R$id.attachments_indicator_icon);
        this.attachmentsIndicatorBottomBorder = findViewById(R$id.attachments_indicator_bottom_border);
        this.attachmentsIndicatorCounter = (TextView) findViewById(R$id.attachments_indicator_counter);
        this.colorActive = d.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        this.colorInactive = d.a(R$color.zui_attachment_indicator_color_inactive, context);
        ((GradientDrawable) ((LayerDrawable) this.attachmentsIndicatorCounter.getBackground()).findDrawableByLayerId(R$id.inner_circle)).setColor(this.colorActive);
        setContentDescription(getContentDescriptionForAttachmentButton(getContext(), this.attachmentsCount));
    }

    void reset() {
        setCounterVisible(false);
        setAttachmentsCount(0);
        setBottomBorderVisible(false);
        enableActiveState(false);
    }

    void setAttachmentsCount(int i7) {
        this.attachmentsCount = i7;
        int i8 = i7 > 9 ? R$dimen.zui_attachment_indicator_counter_width_double_digit : R$dimen.zui_attachment_indicator_counter_width_single_digit;
        ViewGroup.LayoutParams layoutParams = this.attachmentsIndicatorCounter.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelSize(i8);
        this.attachmentsIndicatorCounter.setLayoutParams(layoutParams);
        this.attachmentsIndicatorCounter.setText(i7 > 9 ? COUNT_THRESHOLD_TEXT : String.valueOf(i7));
        boolean z7 = i7 > 0;
        setCounterVisible(z7);
        setBottomBorderVisible(z7);
        enableActiveState(z7);
        setContentDescription(getContentDescriptionForAttachmentButton(getContext(), i7));
    }

    void setBottomBorderVisible(boolean z7) {
        this.attachmentsIndicatorBottomBorder.setVisibility(z7 ? 0 : 4);
    }

    void setCounterVisible(boolean z7) {
        this.attachmentsIndicatorCounter.setVisibility(z7 ? 0 : 4);
    }

    public AttachmentsIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public AttachmentsIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        init(context);
    }
}
