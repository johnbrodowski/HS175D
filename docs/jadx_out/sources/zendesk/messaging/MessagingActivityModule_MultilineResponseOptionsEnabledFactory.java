package zendesk.messaging;

import f6.a;
import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingActivityModule_MultilineResponseOptionsEnabledFactory implements b {
    private final a messagingComponentProvider;

    public MessagingActivityModule_MultilineResponseOptionsEnabledFactory(a aVar) {
        this.messagingComponentProvider = aVar;
    }

    public static MessagingActivityModule_MultilineResponseOptionsEnabledFactory create(a aVar) {
        return new MessagingActivityModule_MultilineResponseOptionsEnabledFactory(aVar);
    }

    public static boolean multilineResponseOptionsEnabled(Object obj) {
        return MessagingActivityModule.multilineResponseOptionsEnabled((MessagingComponent) obj);
    }

    @Override // f6.a
    public Boolean get() {
        return Boolean.valueOf(multilineResponseOptionsEnabled(this.messagingComponentProvider.get()));
    }
}
