package zendesk.support.requestlist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import e5.f;
import java.util.Date;
import java.util.List;
import zendesk.support.request.RequestConfiguration;
import zendesk.support.requestlist.RequestInfo;

/* JADX INFO: loaded from: classes2.dex */
class RequestListItem {
    private final RequestInfo requestInfo;

    RequestListItem(@NonNull RequestInfo requestInfo) {
        this.requestInfo = requestInfo;
    }

    RequestConfiguration.Builder configure(RequestConfiguration.Builder builder) {
        return builder.withRequestInfo(this.requestInfo);
    }

    @Nullable
    String getAvatar() {
        return hasAgentReplied() ? this.requestInfo.getAgentInfos().get(0).getAvatar() : "";
    }

    @NonNull
    String getFirstMessage() {
        return this.requestInfo.getFirstMessageInfo().getBody();
    }

    long getItemId() {
        return f.b(this.requestInfo.getLocalId()) ? r0.hashCode() : this.requestInfo.getRemoteId().hashCode();
    }

    @NonNull
    List<String> getLastCommentingAgentNames() {
        return a.k(this.requestInfo.getAgentInfos(), new b5.a() { // from class: zendesk.support.requestlist.RequestListItem.1
            @Override // b5.a
            public String apply(RequestInfo.AgentInfo agentInfo) {
                return agentInfo.getName();
            }
        });
    }

    @NonNull
    String getLastMessage() {
        return this.requestInfo.getLastMessageInfo().getBody();
    }

    @Nullable
    Date getLastUpdated() {
        return this.requestInfo.getLastUpdated();
    }

    boolean hasAgentReplied() {
        return a.i(this.requestInfo.getAgentInfos());
    }

    boolean isClosed() {
        return this.requestInfo.isClosed();
    }

    boolean isFailed() {
        return a.i(this.requestInfo.getFailedMessageIds());
    }

    boolean isUnread() {
        return this.requestInfo.isUnread();
    }
}
