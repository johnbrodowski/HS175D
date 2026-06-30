package zendesk.messaging.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import e5.a;
import java.util.List;
import zendesk.messaging.AgentDetails;
import zendesk.messaging.AttachmentSettings;
import zendesk.messaging.ConnectionState;
import zendesk.messaging.MessagingItem;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class MessagingState {
    final AttachmentSettings attachmentSettings;
    final ConnectionState connectionState;
    final boolean enabled;
    final String hint;
    final int keyboardInputType;
    final List<MessagingItem> messagingItems;
    final boolean progressBarVisible;
    final TypingState typingState;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class TypingState {

        @Nullable
        private final AgentDetails agentDetails;
        private final boolean isTyping;

        public TypingState(boolean z7) {
            this(z7, null);
        }

        @Nullable
        public AgentDetails getAgentDetails() {
            return this.agentDetails;
        }

        public boolean isTyping() {
            return this.isTyping;
        }

        public TypingState(boolean z7, @Nullable AgentDetails agentDetails) {
            this.isTyping = z7;
            this.agentDetails = agentDetails;
        }
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    private MessagingState(@NonNull List<MessagingItem> list, boolean z7, boolean z8, @NonNull TypingState typingState, ConnectionState connectionState, String str, AttachmentSettings attachmentSettings, int i7) {
        this.messagingItems = list;
        this.progressBarVisible = z7;
        this.enabled = z8;
        this.typingState = typingState;
        this.connectionState = connectionState;
        this.hint = str;
        this.attachmentSettings = attachmentSettings;
        this.keyboardInputType = i7;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class Builder {
        private AttachmentSettings attachmentSettings;
        private ConnectionState connectionState;
        private boolean enabled;
        private String hint;
        private int keyboardInputType;
        private List<MessagingItem> messagingItems;
        private boolean progressBarVisible;
        private TypingState typingState;

        public Builder() {
            this.typingState = new TypingState(false);
            this.connectionState = ConnectionState.DISCONNECTED;
            this.keyboardInputType = 131073;
        }

        @NonNull
        public MessagingState build() {
            return new MessagingState(a.e(this.messagingItems), this.progressBarVisible, this.enabled, this.typingState, this.connectionState, this.hint, this.attachmentSettings, this.keyboardInputType);
        }

        public Builder withAttachmentSettings(AttachmentSettings attachmentSettings) {
            this.attachmentSettings = attachmentSettings;
            return this;
        }

        public Builder withComposerHint(String str) {
            this.hint = str;
            return this;
        }

        public Builder withConnectionState(ConnectionState connectionState) {
            this.connectionState = connectionState;
            return this;
        }

        public Builder withEnabled(boolean z7) {
            this.enabled = z7;
            return this;
        }

        public Builder withKeyboardInputType(int i7) {
            this.keyboardInputType = i7;
            return this;
        }

        public Builder withMessagingItems(@NonNull List<MessagingItem> list) {
            this.messagingItems = list;
            return this;
        }

        public Builder withTypingIndicatorState(@NonNull TypingState typingState) {
            this.typingState = typingState;
            return this;
        }

        public Builder(@NonNull MessagingState messagingState) {
            this.typingState = new TypingState(false);
            this.connectionState = ConnectionState.DISCONNECTED;
            this.keyboardInputType = 131073;
            this.messagingItems = messagingState.messagingItems;
            this.enabled = messagingState.enabled;
            this.typingState = messagingState.typingState;
            this.connectionState = messagingState.connectionState;
            this.hint = messagingState.hint;
            this.attachmentSettings = messagingState.attachmentSettings;
            this.keyboardInputType = messagingState.keyboardInputType;
        }
    }
}
