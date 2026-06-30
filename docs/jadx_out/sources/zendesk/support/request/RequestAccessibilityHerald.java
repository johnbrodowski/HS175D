package zendesk.support.request;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.util.Pair;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$string;
import e5.a;
import zendesk.support.CommentsResponse;
import zendesk.support.request.ActionCreateComment;
import zendesk.support.suas.Action;
import zendesk.support.suas.Listener;

/* JADX INFO: loaded from: classes2.dex */
class RequestAccessibilityHerald implements Listener<Action<?>> {
    private final View view;

    RequestAccessibilityHerald(View view) {
        this.view = view;
    }

    private void announce(@StringRes int i7, Object... objArr) {
        this.view.announceForAccessibility(this.view.getContext().getString(i7, objArr));
    }

    static RequestAccessibilityHerald create(RequestActivity requestActivity) {
        return new RequestAccessibilityHerald(requestActivity.findViewById(R$id.activity_request_root));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zendesk.support.suas.Listener
    public void update(@NonNull Action<?> action) {
        F f7;
        String actionType = action.getActionType();
        actionType.hashCode();
        switch (actionType) {
            case "CREATE_COMMENT_SUCCESS":
                announce(R$string.zs_request_announce_comment_created_accessibility, ((ActionCreateComment.CreateCommentResult) action.getData()).getMessage().getPlainBody());
                break;
            case "CREATE_COMMENT_ERROR":
                announce(R$string.zs_request_announce_comment_failed_accessibility, ((StateMessage) action.getData()).getPlainBody());
                break;
            case "LOAD_COMMENT_INITIAL":
                Pair pair = (Pair) action.getData();
                if (pair != null && (f7 = pair.first) != 0 && a.i(((CommentsResponse) f7).getComments())) {
                    announce(R$string.zs_request_announce_comments_loaded_accessibility, new Object[0]);
                    break;
                }
                break;
        }
    }
}
