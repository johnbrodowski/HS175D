package zendesk.messaging.ui;

import androidx.annotation.NonNull;
import e5.f;
import zendesk.messaging.AgentDetails;

/* JADX INFO: loaded from: classes2.dex */
class AvatarStateFactory {
    AvatarStateFactory() {
    }

    AvatarState createAvatarState(@NonNull AgentDetails agentDetails) {
        return new AvatarState(agentDetails.getAgentId(), f.b(agentDetails.getAgentName()) ? agentDetails.getAgentName().substring(0, 1) : "", agentDetails.getAvatarPath(), agentDetails.getAvatarDrawableRes());
    }
}
