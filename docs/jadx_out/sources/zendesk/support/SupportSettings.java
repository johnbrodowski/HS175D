package zendesk.support;

import androidx.annotation.VisibleForTesting;
import zendesk.core.Settings;

/* JADX INFO: loaded from: classes2.dex */
class SupportSettings implements Settings {
    private static SupportSettings DEFAULT = new SupportSettings(ConversationsSettings.defaultSettings(), ContactUsSettings.defaultSettings(), AttachmentSettings.defaultSettings(), TicketFormSettings.defaultSettings(), true, true, false, "", "");
    private final AttachmentSettings attachments;
    private final ContactUsSettings contactUs;
    private final ConversationsSettings conversations;
    private final boolean neverRequestEmail;
    private final String referrerUrl;
    private final boolean showClosedRequests;
    private final boolean showReferrerLogo;
    private final String systemMessage;
    private final TicketFormSettings ticketForms;

    @VisibleForTesting
    SupportSettings(ConversationsSettings conversationsSettings, ContactUsSettings contactUsSettings, AttachmentSettings attachmentSettings, TicketFormSettings ticketFormSettings, boolean z7, boolean z8, boolean z9, String str, String str2) {
        this.conversations = conversationsSettings;
        this.contactUs = contactUsSettings;
        this.attachments = attachmentSettings;
        this.ticketForms = ticketFormSettings;
        this.neverRequestEmail = z7;
        this.showClosedRequests = z8;
        this.showReferrerLogo = z9;
        this.referrerUrl = str;
        this.systemMessage = str2;
    }

    static SupportSettings defaultSettings() {
        return DEFAULT;
    }

    AttachmentSettings getAttachments() {
        return this.attachments;
    }

    ContactUsSettings getContactUs() {
        return this.contactUs;
    }

    ConversationsSettings getConversations() {
        return this.conversations;
    }

    String getReferrerUrl() {
        return this.referrerUrl;
    }

    String getSystemMessage() {
        return this.systemMessage;
    }

    TicketFormSettings getTicketForms() {
        return this.ticketForms;
    }

    boolean isNeverRequestEmailOn() {
        return this.neverRequestEmail;
    }

    boolean isShowClosedRequests() {
        return this.showClosedRequests;
    }

    boolean isShowReferrerLogo() {
        return this.showReferrerLogo;
    }
}
