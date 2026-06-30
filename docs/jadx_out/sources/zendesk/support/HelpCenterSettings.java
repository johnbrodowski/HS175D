package zendesk.support;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.gson.annotations.SerializedName;
import zendesk.core.Settings;

/* JADX INFO: loaded from: classes2.dex */
public class HelpCenterSettings implements Settings {
    private static HelpCenterSettings DEFAULT = new HelpCenterSettings();

    @SerializedName("help_center_article_voting_enabled")
    private boolean articleVotingEnabled;
    private boolean enabled;
    private String locale;

    @VisibleForTesting
    HelpCenterSettings(boolean z7, boolean z8, String str) {
        this.enabled = z7;
        this.articleVotingEnabled = z8;
        this.locale = str;
    }

    static HelpCenterSettings defaultSettings() {
        return DEFAULT;
    }

    @Nullable
    public String getLocale() {
        return this.locale;
    }

    public boolean isArticleVotingEnabled() {
        return this.articleVotingEnabled;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @VisibleForTesting
    HelpCenterSettings() {
    }
}
