package zendesk.support.request;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.squareup.picasso.q;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$integer;
import com.zendesk.sdk.R$string;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.a;
import zendesk.support.request.CellType;
import zendesk.support.suas.Dispatcher;

/* JADX INFO: loaded from: classes2.dex */
class CellBindHelper {
    private final ActionFactory af;
    private final CellAttachmentLoadingUtil attachmentUtil;
    private final Context context;
    private final Dispatcher dispatcher;
    private final String today;
    private final String yesterday;

    CellBindHelper(Context context, q qVar, ActionFactory actionFactory, Dispatcher dispatcher) {
        this.context = context;
        this.af = actionFactory;
        this.dispatcher = dispatcher;
        this.attachmentUtil = new CellAttachmentLoadingUtil(qVar, context);
        this.today = context.getString(R$string.request_message_date_today);
        this.yesterday = context.getString(R$string.request_message_date_yesterday);
    }

    private boolean basicCellChecks(CellType.Base base, CellType.Base base2) {
        if (base == base2) {
            return true;
        }
        return base.getPositionType() == base2.getPositionType() && base.getClass().isInstance(base2);
    }

    private int getPixelForDp(int i7) {
        if (i7 != 0) {
            return this.context.getResources().getDimensionPixelOffset(i7);
        }
        return 0;
    }

    private boolean nullSafeEquals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openAttachment(Context context, StateRequestAttachment stateRequestAttachment) {
        Intent intentF = a.c(context).f(stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getMimeType());
        if (context.getPackageManager().queryIntentActivities(intentF, 0).size() > 0) {
            context.startActivity(intentF);
        }
    }

    void addOnClickListenerForFileAttachment(View view, final StateRequestAttachment stateRequestAttachment) {
        if (stateRequestAttachment.isAvailableLocally()) {
            view.setAlpha(1.0f);
            view.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.request.CellBindHelper.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    CellBindHelper.this.openAttachment(view2.getContext(), stateRequestAttachment);
                }
            });
        } else {
            view.setAlpha(this.context.getResources().getInteger(R$integer.zs_request_file_attachment_downloading_cell_alpha) / 100.0f);
            view.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.request.CellBindHelper.2
                private final String toastMessage;

                {
                    this.toastMessage = CellBindHelper.this.context.getString(R$string.request_file_attachment_download_in_progress);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Toast.makeText(view2.getContext(), this.toastMessage, 0).show();
                }
            });
        }
    }

    void addOnClickListenerForImageAttachment(View view, final StateRequestAttachment stateRequestAttachment) {
        if (stateRequestAttachment.isAvailableLocally()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.request.CellBindHelper.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    CellBindHelper.this.openAttachment(view2.getContext(), stateRequestAttachment);
                }
            });
        } else {
            view.setOnClickListener(null);
        }
    }

    boolean areAgentCellContentsTheSame(CellType.Agent agent, CellType.Base base) {
        if (!basicCellChecks(agent, base) || !(base instanceof CellType.Agent)) {
            return false;
        }
        CellType.Agent agent2 = (CellType.Agent) base;
        return ((agent.getAgent().getId() > agent2.getAgent().getId() ? 1 : (agent.getAgent().getId() == agent2.getAgent().getId() ? 0 : -1)) == 0) && agent.getAgent().getName().equals(agent2.getAgent().getName()) && (agent.isAgentNameVisible() == agent2.isAgentNameVisible());
    }

    boolean areAttachmentCellContentsTheSame(CellType.Attachment attachment, CellType.Base base) {
        if (!basicCellChecks(attachment, base) || !(base instanceof CellType.Attachment)) {
            return false;
        }
        StateRequestAttachment attachment2 = attachment.getAttachment();
        StateRequestAttachment attachment3 = ((CellType.Attachment) base).getAttachment();
        return nullSafeEquals(attachment2.getLocalFile(), attachment3.getLocalFile()) && nullSafeEquals(attachment2.getLocalUri(), attachment3.getLocalUri()) && nullSafeEquals(attachment2.getUrl(), attachment3.getUrl());
    }

    boolean areMessageContentsTheSame(CellType.Message message, CellType.Base base) {
        if (basicCellChecks(message, base) && (base instanceof CellType.Message)) {
            return message.getMessage().equals(((CellType.Message) base).getMessage());
        }
        return false;
    }

    boolean areStatefulCellContentsTheSame(CellType.Stateful stateful, CellType.Base base) {
        if (!basicCellChecks(stateful, base) || !(base instanceof CellType.Stateful)) {
            return false;
        }
        CellType.Stateful stateful2 = (CellType.Stateful) base;
        return (stateful.isErrorShown() == stateful2.isErrorShown()) && (stateful.isMarkedAsDelivered() == stateful2.isMarkedAsDelivered()) && (stateful.getErrorGroupMessages().size() == stateful2.getErrorGroupMessages().size()) && (stateful.isLastErrorCellOfBlock() == stateful2.isLastErrorCellOfBlock());
    }

    void bindAgentName(TextView textView, boolean z7, StateRequestUser stateRequestUser) {
        if (!z7) {
            textView.setVisibility(4);
        } else {
            textView.setVisibility(0);
            textView.setText(stateRequestUser.getName());
        }
    }

    void bindAppInfo(ResolveInfo resolveInfo, TextView textView, ImageView imageView) {
        textView.setText(UtilsAttachment.getAppName(this.context, resolveInfo));
        imageView.setImageDrawable(UtilsAttachment.getAppIcon(this.context, resolveInfo));
    }

    void bindDate(TextView textView, Date date) {
        textView.setText((UtilsDate.isToday(date) ? this.today : UtilsDate.isYesterday(date) ? this.yesterday : new SimpleDateFormat("d MMMM yyyy", Locale.getDefault()).format(date)).toUpperCase(Locale.getDefault()));
    }

    void bindImage(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
        this.attachmentUtil.bindImage(imageView, stateRequestAttachment);
    }

    void bindStatusLabel(TextView textView, boolean z7, boolean z8) {
        int i7;
        int i8;
        int i9 = 0;
        if (z7) {
            i7 = R$color.zs_request_cell_label_color_error;
            i8 = R$string.request_messages_status_error;
        } else if (z8) {
            i7 = R$color.zs_request_cell_label_color;
            i8 = R$string.request_message_status_delivered;
        } else {
            i7 = -1;
            i9 = 4;
            i8 = -1;
        }
        if (i7 > 0) {
            textView.setTextColor(ContextCompat.getColor(this.context, i7));
        }
        if (i8 > 0) {
            textView.setText(i8);
        }
        textView.clearAnimation();
        if (i9 == 0 && i9 != textView.getVisibility()) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(250L);
            alphaAnimation.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
            textView.startAnimation(alphaAnimation);
        }
        textView.setVisibility(i9);
    }

    int colorForError(boolean z7) {
        return ContextCompat.getColor(this.context, z7 ? R$color.zs_request_user_background_color_error : R$color.zs_request_user_background_color);
    }

    int colorForErrorImage(boolean z7) {
        if (z7) {
            return ContextCompat.getColor(this.context, R$color.zs_request_user_background_image_color_error);
        }
        return 0;
    }

    View.OnClickListener errorClickListener(boolean z7, final List<StateMessage> list) {
        if (z7) {
            return new View.OnClickListener() { // from class: zendesk.support.request.CellBindHelper.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CellBindHelper.this.dispatcher.dispatch(CellBindHelper.this.af.showRetryDialog(list));
                }
            };
        }
        return null;
    }

    ResolveInfo getAppInfo(String str) {
        return UtilsAttachment.getAppInfoForFile(this.context, str);
    }

    Rect getInsets(int i7, int i8, int i9, int i10) {
        return new Rect(getPixelForDp(i7), getPixelForDp(i8), getPixelForDp(i9), getPixelForDp(i10));
    }
}
