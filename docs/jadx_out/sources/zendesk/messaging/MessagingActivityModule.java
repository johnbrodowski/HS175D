package zendesk.messaging;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import zendesk.belvedere.BelvedereUi;
import zendesk.belvedere.d;
import zendesk.messaging.components.DateProvider;

/* JADX INFO: loaded from: classes2.dex */
abstract class MessagingActivityModule {
    static d belvedereUi(AppCompatActivity appCompatActivity) {
        return BelvedereUi.b(appCompatActivity);
    }

    static DateProvider dateProvider() {
        return new DateProvider();
    }

    static Handler handler() {
        return new Handler(Looper.getMainLooper());
    }

    static boolean multilineResponseOptionsEnabled(MessagingComponent messagingComponent) {
        return messagingComponent.messagingConfiguration().isMultilineResponseOptionsEnabled();
    }
}
