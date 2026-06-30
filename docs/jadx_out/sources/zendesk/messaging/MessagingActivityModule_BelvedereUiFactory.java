package zendesk.messaging;

import androidx.appcompat.app.AppCompatActivity;
import f6.a;
import h5.b;
import zendesk.belvedere.d;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingActivityModule_BelvedereUiFactory implements b {
    private final a activityProvider;

    public MessagingActivityModule_BelvedereUiFactory(a aVar) {
        this.activityProvider = aVar;
    }

    public static d belvedereUi(AppCompatActivity appCompatActivity) {
        return (d) h5.d.f(MessagingActivityModule.belvedereUi(appCompatActivity));
    }

    public static MessagingActivityModule_BelvedereUiFactory create(a aVar) {
        return new MessagingActivityModule_BelvedereUiFactory(aVar);
    }

    @Override // f6.a
    public d get() {
        return belvedereUi((AppCompatActivity) this.activityProvider.get());
    }
}
