package zendesk.messaging.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.ImageViewCompat;
import zendesk.commonui.d;
import zendesk.messaging.MessagingItem$Query$Status;
import zendesk.messaging.R$attr;
import zendesk.messaging.R$color;
import zendesk.messaging.R$drawable;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MessageStatusView extends AppCompatImageView {
    private int deliveredIconColor;
    private int failedIconColor;
    private int pendingIconColor;

    /* JADX INFO: renamed from: zendesk.messaging.ui.MessageStatusView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$messaging$MessagingItem$Query$Status;

        static {
            int[] iArr = new int[MessagingItem$Query$Status.values().length];
            $SwitchMap$zendesk$messaging$MessagingItem$Query$Status = iArr;
            try {
                iArr[MessagingItem$Query$Status.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem$Query$Status.FAILED_NO_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem$Query$Status.DELIVERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem$Query$Status.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MessageStatusView(Context context) {
        super(context);
        init();
    }

    private void init() {
        this.deliveredIconColor = d.c(R$attr.colorPrimary, getContext(), R$color.zui_color_primary);
        this.failedIconColor = d.a(R$color.zui_error_text_color, getContext());
        this.pendingIconColor = d.a(R$color.zui_cell_pending_indicator_color, getContext());
    }

    public void setStatus(MessagingItem$Query$Status messagingItem$Query$Status) {
        int i7 = AnonymousClass1.$SwitchMap$zendesk$messaging$MessagingItem$Query$Status[messagingItem$Query$Status.ordinal()];
        if (i7 == 1 || i7 == 2) {
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(this.failedIconColor));
            setImageResource(R$drawable.zui_ic_status_fail);
        } else if (i7 == 3) {
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(this.deliveredIconColor));
            setImageResource(R$drawable.zui_ic_status_sent);
        } else if (i7 != 4) {
            setImageResource(0);
        } else {
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(this.pendingIconColor));
            setImageResource(R$drawable.zui_ic_status_pending);
        }
    }

    public MessageStatusView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public MessageStatusView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
