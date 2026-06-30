package zendesk.support;

import androidx.annotation.NonNull;
import java.util.Locale;
import zendesk.support.ZendeskTracker;

/* JADX INFO: loaded from: classes2.dex */
class ApplicationScope {
    private final Locale locale;
    private final ZendeskTracker zendeskTracker;

    @NonNull
    public Locale getLocale() {
        return this.locale;
    }

    public ZendeskTracker getZendeskTracker() {
        return this.zendeskTracker;
    }

    @NonNull
    public Builder newBuilder() {
        return new Builder(this);
    }

    private ApplicationScope(Builder builder) {
        this.locale = builder.locale;
        this.zendeskTracker = builder.zendeskTracker;
    }

    static class Builder {
        private Locale locale;
        private ZendeskTracker zendeskTracker;

        Builder() {
            this.locale = Locale.getDefault();
            this.zendeskTracker = new ZendeskTracker.DefaultTracker();
        }

        @NonNull
        ApplicationScope build() {
            return new ApplicationScope(this);
        }

        @NonNull
        Builder locale(@NonNull Locale locale) {
            this.locale = locale;
            return this;
        }

        @NonNull
        Builder zendeskTracker(ZendeskTracker zendeskTracker) {
            this.zendeskTracker = zendeskTracker;
            return this;
        }

        Builder(ApplicationScope applicationScope) {
            this.locale = applicationScope.getLocale();
        }
    }
}
