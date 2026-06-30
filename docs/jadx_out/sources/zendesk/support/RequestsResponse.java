package zendesk.support;

import androidx.annotation.NonNull;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class RequestsResponse extends ResponseWrapper {
    private List<User> lastCommentingAgents;
    private List<Request> requests;

    RequestsResponse() {
    }

    @NonNull
    List<User> getLastCommentingAgents() {
        return a.c(this.lastCommentingAgents);
    }

    @NonNull
    List<Request> getRequests() {
        return a.c(this.requests);
    }
}
