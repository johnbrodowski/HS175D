package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.SupportSdkSettings;

/* JADX INFO: loaded from: classes2.dex */
class StateSettings implements Serializable {
    private final boolean attachmentsEnabled;
    private final boolean conversationsEnabled;
    private final boolean hasIdentityEmailAddress;
    private final boolean hasIdentityName;
    private final long maxAttachmentSize;
    private final boolean neverRequestEmail;
    private final String referrerUrl;
    private final boolean settingsLoaded;
    private final boolean showZendeskLogo;
    private final String systemMessage;

    StateSettings(boolean z7, boolean z8, long j7, boolean z9, boolean z10, boolean z11, boolean z12, String str, String str2) {
        this.settingsLoaded = true;
        this.conversationsEnabled = z7;
        this.attachmentsEnabled = z8;
        this.maxAttachmentSize = j7;
        this.neverRequestEmail = z9;
        this.hasIdentityEmailAddress = z10;
        this.hasIdentityName = z11;
        this.showZendeskLogo = z12;
        this.referrerUrl = str;
        this.systemMessage = str2;
    }

    static StateSettings fromSupportSettings(SupportSdkSettings supportSdkSettings, boolean z7, boolean z8) {
        return new StateSettings(supportSdkSettings.isConversationsEnabled(), supportSdkSettings.isAttachmentsEnabled(), supportSdkSettings.getMaxAttachmentSize(), supportSdkSettings.isNeverAskForEmailEnabled(), z7, z8, supportSdkSettings.isShowReferrerLogoEnabled(), supportSdkSettings.getReferrerUrl(), supportSdkSettings.getRequestSystemMessage());
    }

    long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    String getReferrerUrl() {
        return this.referrerUrl;
    }

    String getSystemMessage() {
        return this.systemMessage;
    }

    boolean hasIdentityEmailAddress() {
        return this.hasIdentityEmailAddress;
    }

    boolean hasIdentityName() {
        return this.hasIdentityName;
    }

    boolean hasSettings() {
        return this.settingsLoaded;
    }

    boolean isAttachmentsEnabled() {
        return this.attachmentsEnabled;
    }

    boolean isConversationsEnabled() {
        return this.conversationsEnabled;
    }

    boolean isNeverRequestEmailOn() {
        return this.neverRequestEmail;
    }

    boolean isShowZendeskLogo() {
        return this.showZendeskLogo;
    }

    public String toString() {
        return "Settings{settingsLoaded=" + this.settingsLoaded + ", conversationsEnabled=" + this.conversationsEnabled + ", attachmentsEnabled=" + this.attachmentsEnabled + ", maxAttachmentSize=" + this.maxAttachmentSize + ", neverRequestEmail=" + this.neverRequestEmail + ", hasIdentityEmailAddress=" + this.hasIdentityEmailAddress + ", hasIdentityName=" + this.hasIdentityName + ", referrerUrl=" + this.referrerUrl + ", systemMessage=" + this.systemMessage + '}';
    }

    StateSettings() {
        this.settingsLoaded = false;
        this.conversationsEnabled = false;
        this.attachmentsEnabled = false;
        this.maxAttachmentSize = -1L;
        this.neverRequestEmail = true;
        this.hasIdentityEmailAddress = false;
        this.hasIdentityName = false;
        this.showZendeskLogo = true;
        this.referrerUrl = "";
        this.systemMessage = "";
    }
}
