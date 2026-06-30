package zendesk.messaging;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.util.Date;
import java.util.List;
import zendesk.messaging.Engine;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class Event implements MessagingEvent {
    private final Date timestamp;
    private final String type;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class ActivityResult extends Event {
        private final Intent data;
        private final int requestCode;
        private final int resultCode;

        public ActivityResult(int i7, int i8, Intent intent, Date date) {
            super("activity_result_received", date);
            this.requestCode = i7;
            this.resultCode = i8;
            this.data = intent;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class EngineSelection extends Event {
        public abstract Engine.TransferOptionDescription getSelectedEngine();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class FileSelected extends Event {
        private final List<File> attachments;

        public FileSelected(@NonNull List<File> list, Date date) {
            super("file_selected", date);
            this.attachments = list;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class MenuItemClicked extends Event {
        private final int menuItemId;

        public MenuItemClicked(Date date, int i7) {
            super("menu_item_clicked", date);
            this.menuItemId = i7;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class MessageSubmitted extends Event {
        private final String textInput;

        public MessageSubmitted(@NonNull String str, Date date) {
            super("message_submitted", date);
            this.textInput = str;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class ReconnectButtonClicked extends Event {
        public ReconnectButtonClicked(Date date) {
            super("reconnect_button_clicked", date);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class TypingStarted extends Event {
        public TypingStarted(Date date) {
            super("typing_started", date);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class TypingStopped extends Event {
        public TypingStopped(Date date) {
            super("typing_stopped", date);
        }
    }

    public Event(@NonNull String str, Date date) {
        this.type = str;
        this.timestamp = date;
    }

    @Override // zendesk.messaging.MessagingEvent
    public Date getTimestamp() {
        return this.timestamp;
    }

    @NonNull
    public String getType() {
        return this.type;
    }
}
