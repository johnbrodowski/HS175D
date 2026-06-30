package zendesk.messaging;

import h5.b;
import h5.d;
import zendesk.messaging.components.DateProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingActivityModule_DateProviderFactory implements b {

    private static final class InstanceHolder {
        private static final MessagingActivityModule_DateProviderFactory INSTANCE = new MessagingActivityModule_DateProviderFactory();
    }

    public static MessagingActivityModule_DateProviderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DateProvider dateProvider() {
        return (DateProvider) d.f(MessagingActivityModule.dateProvider());
    }

    @Override // f6.a
    public DateProvider get() {
        return dateProvider();
    }
}
