package zendesk.support;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class AttachmentSettings {
    private static AttachmentSettings DEFAULT = new AttachmentSettings(false, 0);
    private boolean enabled;
    private long maxAttachmentSize;

    @VisibleForTesting
    AttachmentSettings(boolean z7, long j7) {
        this.enabled = z7;
        this.maxAttachmentSize = j7;
    }

    static AttachmentSettings defaultSettings() {
        return DEFAULT;
    }

    long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    boolean isEnabled() {
        return this.enabled;
    }

    @VisibleForTesting
    AttachmentSettings() {
    }
}
