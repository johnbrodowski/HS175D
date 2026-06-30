package zendesk.messaging;

import androidx.annotation.RestrictTo;
import java.util.Date;
import java.util.List;
import zendesk.messaging.Engine;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class MessagingItem implements MessagingEvent {
    private final String id;
    private final Date timestamp;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class Option {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static abstract class Response extends MessagingItem {
        private final AgentDetails agentDetails;

        public Response(Date date, String str, AgentDetails agentDetails) {
            super(date, str);
            this.agentDetails = agentDetails;
        }

        public AgentDetails getAgentDetails() {
            return this.agentDetails;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class TransferResponse extends Response {
        public abstract List<Engine.TransferOptionDescription> getEngineOptions();

        public abstract String getMessage();

        public abstract boolean isEnabled();
    }

    MessagingItem(Date date, String str) {
        this.timestamp = date;
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    @Override // zendesk.messaging.MessagingEvent
    public Date getTimestamp() {
        return this.timestamp;
    }
}
