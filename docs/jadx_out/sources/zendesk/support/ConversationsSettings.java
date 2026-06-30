package zendesk.support;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class ConversationsSettings {
    private static ConversationsSettings DEFAULT = new ConversationsSettings(false);
    private boolean enabled;

    @VisibleForTesting
    ConversationsSettings(boolean z7) {
        this.enabled = z7;
    }

    static ConversationsSettings defaultSettings() {
        return DEFAULT;
    }

    boolean isEnabled() {
        return this.enabled;
    }

    @VisibleForTesting
    ConversationsSettings() {
    }
}
