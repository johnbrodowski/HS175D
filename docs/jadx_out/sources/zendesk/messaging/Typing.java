package zendesk.messaging;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class Typing {

    @Nullable
    private final AgentDetails agentDetails;
    private final boolean isTyping;

    public Typing(boolean z7) {
        this(z7, null);
    }

    @Nullable
    public AgentDetails getAgentDetails() {
        return this.agentDetails;
    }

    public boolean isTyping() {
        return this.isTyping;
    }

    public Typing(boolean z7, @Nullable AgentDetails agentDetails) {
        this.isTyping = z7;
        this.agentDetails = agentDetails;
    }
}
