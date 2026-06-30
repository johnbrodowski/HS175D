package zendesk.messaging.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import c5.a;
import java.util.HashSet;
import java.util.Set;
import zendesk.commonui.d;
import zendesk.messaging.MessagingItem$FileQuery$FailureReason;
import zendesk.messaging.MessagingItem$Query$Status;
import zendesk.messaging.R$attr;
import zendesk.messaging.R$color;
import zendesk.messaging.R$dimen;
import zendesk.messaging.R$drawable;
import zendesk.messaging.R$string;
import zendesk.messaging.ui.MessagePopUpHelper;

/* JADX INFO: loaded from: classes2.dex */
abstract class UtilsEndUserCellView {

    @DrawableRes
    private static final int ERROR_BACKGROUND = R$drawable.zui_background_cell_errored;

    @DrawableRes
    private static final int FILE_BACKGROUND = R$drawable.zui_background_cell_file;

    @DrawableRes
    private static final int USER_MESSAGE_BACKGROUND = R$drawable.zui_background_end_user_cell;

    @StringRes
    private static final int TAP_TO_RETRY = R$string.zui_label_tap_retry;

    @StringRes
    private static final int EXCEEDING_MAX_FILE_SIZE = R$string.zui_message_log_message_file_exceeds_max_size;

    @StringRes
    private static final int ATTACHMENTS_NOT_SUPPORTED = R$string.zui_message_log_message_attachments_not_supported;

    @StringRes
    private static final int ATTACHMENT_TYPE_NOT_SUPPORTED = R$string.zui_message_log_message_attachment_type_not_supported;

    @StringRes
    private static final int ATTACHMENT_COULD_NOT_BE_SENT = R$string.zui_message_log_attachment_sending_failed;

    @ColorRes
    private static final int ERROR_BACKGROUND_COLOR = R$color.zui_error_background_color;

    @ColorRes
    private static final int PENDING_COLOR = R$color.zui_color_white_60;

    /* JADX INFO: renamed from: zendesk.messaging.ui.UtilsEndUserCellView$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$messaging$MessagingItem$FileQuery$FailureReason;
        static final /* synthetic */ int[] $SwitchMap$zendesk$messaging$MessagingItem$Query$Status;

        static {
            int[] iArr = new int[MessagingItem$Query$Status.values().length];
            $SwitchMap$zendesk$messaging$MessagingItem$Query$Status = iArr;
            try {
                iArr[MessagingItem$Query$Status.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem$Query$Status.FAILED_NO_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem$Query$Status.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem$Query$Status.DELIVERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[MessagingItem$FileQuery$FailureReason.values().length];
            $SwitchMap$zendesk$messaging$MessagingItem$FileQuery$FailureReason = iArr2;
            try {
                iArr2[MessagingItem$FileQuery$FailureReason.FILE_SIZE_TOO_LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$FileQuery$FailureReason[MessagingItem$FileQuery$FailureReason.FILE_SENDING_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$FileQuery$FailureReason[MessagingItem$FileQuery$FailureReason.UNSUPPORTED_FILE_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static String getAttachmentLabelErrorMessage(EndUserCellFileState endUserCellFileState, Context context) {
        return endUserCellFileState.getStatus() == MessagingItem$Query$Status.FAILED ? context.getString(TAP_TO_RETRY) : getAttachmentNonRetryableErrorMessage(endUserCellFileState, context);
    }

    private static String getAttachmentNonRetryableErrorMessage(EndUserCellFileState endUserCellFileState, Context context) {
        String string = context.getString(ATTACHMENT_COULD_NOT_BE_SENT);
        if (endUserCellFileState.getFailureReason() == null) {
            return string;
        }
        int i7 = AnonymousClass5.$SwitchMap$zendesk$messaging$MessagingItem$FileQuery$FailureReason[endUserCellFileState.getFailureReason().ordinal()];
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? string : context.getString(ATTACHMENT_TYPE_NOT_SUPPORTED) : context.getString(ATTACHMENTS_NOT_SUPPORTED) : endUserCellFileState.getAttachmentSettings() != null ? context.getString(EXCEEDING_MAX_FILE_SIZE, UtilsAttachment.formatFileSize(context, endUserCellFileState.getAttachmentSettings().getMaxFileSize())) : string;
    }

    static Drawable getImageLoadingPlaceholder(Context context) {
        int iC = d.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        int iC2 = d.c(R$attr.colorPrimaryDark, context, R$color.zui_color_primary_dark);
        float dimension = context.getResources().getDimension(R$dimen.zui_cell_bubble_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iC2, iC, iC2});
        gradientDrawable.setCornerRadius(dimension);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<MessagePopUpHelper.Option> getMenuOptions(MessagingItem$Query$Status messagingItem$Query$Status) {
        HashSet hashSet = new HashSet(2);
        if (messagingItem$Query$Status == MessagingItem$Query$Status.FAILED) {
            hashSet.add(MessagePopUpHelper.Option.DELETE);
            hashSet.add(MessagePopUpHelper.Option.RETRY);
        } else if (messagingItem$Query$Status == MessagingItem$Query$Status.FAILED_NO_RETRY) {
            hashSet.add(MessagePopUpHelper.Option.DELETE);
        }
        return hashSet;
    }

    static boolean isFailedCell(EndUserCellBaseState endUserCellBaseState) {
        MessagingItem$Query$Status status = endUserCellBaseState.getStatus();
        return status == MessagingItem$Query$Status.FAILED || status == MessagingItem$Query$Status.FAILED_NO_RETRY;
    }

    private static void setAttachmentClickListener(EndUserCellFileState endUserCellFileState, View view) {
        int i7 = AnonymousClass5.$SwitchMap$zendesk$messaging$MessagingItem$Query$Status[endUserCellFileState.getStatus().ordinal()];
        if (i7 == 1 || i7 == 2) {
            view.setOnClickListener(null);
        } else if (i7 == 3) {
            view.setOnClickListener(new View.OnClickListener(endUserCellFileState) { // from class: zendesk.messaging.ui.UtilsEndUserCellView.2
                final /* synthetic */ EndUserCellFileState val$state;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (this.val$state.getMessageActionListener() != null) {
                        this.val$state.getMessageActionListener().retry(this.val$state.getId());
                    }
                }
            });
        } else {
            if (i7 != 4) {
                return;
            }
            view.setOnClickListener(new View.OnClickListener(endUserCellFileState) { // from class: zendesk.messaging.ui.UtilsEndUserCellView.3
                final /* synthetic */ EndUserCellFileState val$state;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.val$state.getAttachment();
                    throw null;
                }
            });
        }
    }

    static void setCellBackground(EndUserCellBaseState endUserCellBaseState, View view) {
        if (isFailedCell(endUserCellBaseState)) {
            view.setBackgroundResource(ERROR_BACKGROUND);
            return;
        }
        if (endUserCellBaseState instanceof EndUserCellFileState) {
            view.setBackgroundResource(FILE_BACKGROUND);
            return;
        }
        Drawable drawable = ContextCompat.getDrawable(view.getContext(), USER_MESSAGE_BACKGROUND);
        if (drawable == null) {
            a.k("UtilsEndUserCellView", "Failed to set background, resource R.drawable.zui_background_end_user_cell could not be found", new Object[0]);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(d.c(R$attr.colorPrimary, view.getContext(), R$color.zui_color_primary), PorterDuff.Mode.SRC_ATOP));
            view.setBackground(drawable);
        }
    }

    static void setClickListener(EndUserCellBaseState endUserCellBaseState, View view) {
        if (endUserCellBaseState instanceof EndUserCellMessageState) {
            setMessageClickListener((EndUserCellMessageState) endUserCellBaseState, view);
        } else if (endUserCellBaseState instanceof EndUserCellFileState) {
            setAttachmentClickListener((EndUserCellFileState) endUserCellBaseState, view);
        }
    }

    static void setImageViewColorFilter(EndUserCellBaseState endUserCellBaseState, ImageView imageView, Context context) {
        if (isFailedCell(endUserCellBaseState)) {
            imageView.setColorFilter(d.a(ERROR_BACKGROUND_COLOR, context), PorterDuff.Mode.MULTIPLY);
        } else if (endUserCellBaseState.getStatus() == MessagingItem$Query$Status.PENDING) {
            imageView.setColorFilter(d.a(PENDING_COLOR, context), PorterDuff.Mode.MULTIPLY);
        } else {
            imageView.clearColorFilter();
        }
    }

    static void setLabelErrorMessage(EndUserCellBaseState endUserCellBaseState, TextView textView, Context context) {
        if (!isFailedCell(endUserCellBaseState)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (endUserCellBaseState instanceof EndUserCellFileState) {
            textView.setText(getAttachmentLabelErrorMessage((EndUserCellFileState) endUserCellBaseState, context));
        } else {
            textView.setText(context.getString(TAP_TO_RETRY));
        }
    }

    static void setLongClickListener(EndUserCellBaseState endUserCellBaseState, View view) {
        view.setOnLongClickListener(new View.OnLongClickListener(view, endUserCellBaseState) { // from class: zendesk.messaging.ui.UtilsEndUserCellView.4
            final /* synthetic */ EndUserCellBaseState val$state;
            final /* synthetic */ View val$view;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                MessagePopUpHelper.showPopUpMenu(this.val$view, UtilsEndUserCellView.getMenuOptions(this.val$state.getStatus()), this.val$state.getMessageActionListener(), this.val$state.getId());
                return true;
            }
        });
    }

    private static void setMessageClickListener(EndUserCellMessageState endUserCellMessageState, View view) {
        if (endUserCellMessageState.getStatus() == MessagingItem$Query$Status.FAILED || endUserCellMessageState.getStatus() == MessagingItem$Query$Status.FAILED_NO_RETRY) {
            view.setOnClickListener(new View.OnClickListener(endUserCellMessageState) { // from class: zendesk.messaging.ui.UtilsEndUserCellView.1
                final /* synthetic */ EndUserCellMessageState val$state;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (this.val$state.getMessageActionListener() != null) {
                        this.val$state.getMessageActionListener().retry(this.val$state.getId());
                    }
                }
            });
        }
    }
}
