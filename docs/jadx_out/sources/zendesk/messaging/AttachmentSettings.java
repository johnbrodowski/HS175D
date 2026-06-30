package zendesk.messaging;

/* JADX INFO: loaded from: classes2.dex */
public class AttachmentSettings {
    private final long maxFileSize;
    private final boolean sendingEnabled;

    public AttachmentSettings(long j7, boolean z7) {
        this.maxFileSize = j7;
        this.sendingEnabled = z7;
    }

    public long getMaxFileSize() {
        return this.maxFileSize;
    }

    public boolean isSendingEnabled() {
        return this.sendingEnabled;
    }
}
