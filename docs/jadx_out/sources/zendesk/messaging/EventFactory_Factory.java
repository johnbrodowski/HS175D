package zendesk.messaging;

import f6.a;
import h5.b;
import zendesk.messaging.components.DateProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class EventFactory_Factory implements b {
    private final a dateProvider;

    public EventFactory_Factory(a aVar) {
        this.dateProvider = aVar;
    }

    public static EventFactory_Factory create(a aVar) {
        return new EventFactory_Factory(aVar);
    }

    public static EventFactory newInstance(DateProvider dateProvider) {
        return new EventFactory(dateProvider);
    }

    @Override // f6.a
    public EventFactory get() {
        return newInstance((DateProvider) this.dateProvider.get());
    }
}
