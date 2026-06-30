package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class RequestResponse {
    private List<User> lastCommentingAgents;
    private Request request;

    RequestResponse() {
    }

    @NonNull
    List<User> getLastCommentingAgents() {
        return a.c(this.lastCommentingAgents);
    }

    @Nullable
    Request getRequest() {
        return this.request;
    }
}
