package zendesk.support;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class TicketFormSettings {
    private static TicketFormSettings DEFAULT = new TicketFormSettings(false);
    private boolean available;

    @VisibleForTesting
    TicketFormSettings(boolean z7) {
        this.available = z7;
    }

    static TicketFormSettings defaultSettings() {
        return DEFAULT;
    }

    public boolean isAvailable() {
        return this.available;
    }
}
