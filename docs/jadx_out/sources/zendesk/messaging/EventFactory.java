package zendesk.messaging;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import zendesk.messaging.Event;
import zendesk.messaging.components.DateProvider;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class EventFactory {
    private final DateProvider dateProvider;

    public EventFactory(DateProvider dateProvider) {
        this.dateProvider = dateProvider;
    }

    Event menuItemClicked(int i7) {
        return new Event.MenuItemClicked(this.dateProvider.now(), i7);
    }

    Event onActivityResult(int i7, int i8, Intent intent) {
        return new Event.ActivityResult(i7, i8, intent, this.dateProvider.now());
    }

    @NonNull
    public Event reconnectButtonClick() {
        return new Event.ReconnectButtonClicked(this.dateProvider.now());
    }

    @NonNull
    public Event sendAttachment(@NonNull List<File> list) {
        return new Event.FileSelected(new ArrayList(list), this.dateProvider.now());
    }

    @NonNull
    public Event textInput(String str) {
        return new Event.MessageSubmitted(str, this.dateProvider.now());
    }

    @NonNull
    public Event typingStart() {
        return new Event.TypingStarted(this.dateProvider.now());
    }

    @NonNull
    public Event typingStop() {
        return new Event.TypingStopped(this.dateProvider.now());
    }
}
