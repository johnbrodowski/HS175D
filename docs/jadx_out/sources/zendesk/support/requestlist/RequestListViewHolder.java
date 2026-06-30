package zendesk.support.requestlist;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.q;
import com.zendesk.sdk.R$attr;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$dimen;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$layout;
import com.zendesk.sdk.R$string;
import e5.f;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import zendesk.support.UiUtils;
import zendesk.support.ZendeskAvatarView;
import zendesk.support.requestlist.RequestListView;

/* JADX INFO: loaded from: classes2.dex */
class RequestListViewHolder extends RecyclerView.ViewHolder {
    private final int avatarRadius;
    private final ZendeskAvatarView avatarView;
    private final TextView commentText;
    private final Context context;
    private final RequestListView.OnItemClick listener;
    private final q picasso;
    private final TextView subjectText;
    private final TextView timeText;
    private final TextView userText;

    private RequestListViewHolder(View view, RequestListView.OnItemClick onItemClick, q qVar) {
        super(view);
        this.listener = onItemClick;
        this.picasso = qVar;
        Context context = view.getContext();
        this.context = context;
        this.avatarView = (ZendeskAvatarView) view.findViewById(R$id.request_list_item_avatar);
        this.timeText = (TextView) view.findViewById(R$id.request_list_item_time);
        this.userText = (TextView) view.findViewById(R$id.request_list_item_user);
        this.subjectText = (TextView) view.findViewById(R$id.request_list_item_subject);
        this.commentText = (TextView) view.findViewById(R$id.request_list_item_body);
        this.avatarRadius = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_list_avatar_radius);
    }

    private void bindAvatar(boolean z7, List<String> list, String str) {
        if (!z7) {
            this.avatarView.showUserWithIdentifier(Integer.valueOf(R$string.request_list_me));
        } else if (f.b(str)) {
            this.avatarView.showUserWithAvatarImage(this.picasso, str, list.get(0), this.avatarRadius);
        } else {
            this.avatarView.showUserWithName(list.get(0));
        }
    }

    static RequestListViewHolder create(Context context, ViewGroup viewGroup, RequestListView.OnItemClick onItemClick, q qVar) {
        return new RequestListViewHolder(LayoutInflater.from(context).inflate(R$layout.zs_request_list_ticket_item, viewGroup, false), onItemClick, qVar);
    }

    @NonNull
    private String generateUserText(String str, List<String> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(str);
        return TextUtils.join(", ", arrayList);
    }

    private CharSequence getDateTimeString(@NonNull Date date) {
        return DateUtils.getRelativeTimeSpanString(this.context, date.getTime(), false);
    }

    private void style(boolean z7, boolean z8, boolean z9) {
        if (z7) {
            this.subjectText.setTypeface(Typeface.defaultFromStyle(1));
            this.userText.setTypeface(Typeface.defaultFromStyle(1));
            this.commentText.setTextColor(ContextCompat.getColor(this.context, R$color.zs_request_list_dark_text_color));
            this.timeText.setTextColor(UiUtils.themeAttributeToColor(R$attr.colorPrimary, this.context, R$color.zs_request_list_light_text_color));
        } else {
            this.subjectText.setTypeface(Typeface.defaultFromStyle(0));
            this.userText.setTypeface(Typeface.defaultFromStyle(0));
            TextView textView = this.commentText;
            Context context = this.context;
            int i7 = R$color.zs_request_list_light_text_color;
            textView.setTextColor(ContextCompat.getColor(context, i7));
            this.timeText.setTextColor(ContextCompat.getColor(this.context, i7));
        }
        if (z8) {
            this.commentText.setTextColor(ContextCompat.getColor(this.context, R$color.zs_request_cell_label_color_error));
        }
        this.itemView.setBackgroundColor(ContextCompat.getColor(this.context, R$color.zs_request_list_white));
    }

    void bind(@NonNull final RequestListItem requestListItem) {
        this.userText.setText(generateUserText(this.context.getString(R$string.request_list_me), requestListItem.getLastCommentingAgentNames()));
        this.subjectText.setText(requestListItem.hasAgentReplied() ? this.context.getString(R$string.request_list_re, requestListItem.getFirstMessage()) : requestListItem.getFirstMessage());
        if (requestListItem.isClosed()) {
            this.commentText.setText(R$string.request_list_ticket_closed);
        } else if (requestListItem.isFailed()) {
            this.commentText.setText(R$string.ask_request_list_failed_request_message);
        } else {
            this.commentText.setText(requestListItem.getLastMessage());
        }
        Date lastUpdated = requestListItem.getLastUpdated();
        this.timeText.setText(lastUpdated != null ? getDateTimeString(lastUpdated) : "");
        bindAvatar(requestListItem.hasAgentReplied(), requestListItem.getLastCommentingAgentNames(), requestListItem.getAvatar());
        style(requestListItem.isUnread(), requestListItem.isFailed(), requestListItem.isClosed());
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.requestlist.RequestListViewHolder.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RequestListViewHolder.this.listener.onClick(requestListItem);
            }
        });
    }
}
