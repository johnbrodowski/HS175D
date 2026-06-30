package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import e5.a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ContactUsSettings {
    private static ContactUsSettings DEFAULT = new ContactUsSettings(Collections.emptyList());
    private List<String> tags;

    @VisibleForTesting
    ContactUsSettings(List<String> list) {
        this.tags = list;
    }

    static ContactUsSettings defaultSettings() {
        return DEFAULT;
    }

    @NonNull
    public List<String> getTags() {
        return a.c(this.tags);
    }

    @VisibleForTesting
    ContactUsSettings() {
    }
}
