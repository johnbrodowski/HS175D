package zendesk.messaging;

import f6.a;
import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingConversationLog_Factory implements b {
    private final a messagingEventSerializerProvider;

    public MessagingConversationLog_Factory(a aVar) {
        this.messagingEventSerializerProvider = aVar;
    }

    public static MessagingConversationLog_Factory create(a aVar) {
        return new MessagingConversationLog_Factory(aVar);
    }

    public static MessagingConversationLog newInstance(Object obj) {
        return new MessagingConversationLog((MessagingEventSerializer) obj);
    }

    @Override // f6.a
    public MessagingConversationLog get() {
        return newInstance(this.messagingEventSerializerProvider.get());
    }
}
