package zendesk.support.request;

import f6.a;
import h5.b;
import h5.d;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Store;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesDispatcherFactory implements b {
    private final a storeProvider;

    public RequestModule_ProvidesDispatcherFactory(a aVar) {
        this.storeProvider = aVar;
    }

    public static RequestModule_ProvidesDispatcherFactory create(a aVar) {
        return new RequestModule_ProvidesDispatcherFactory(aVar);
    }

    public static Dispatcher providesDispatcher(Store store) {
        return (Dispatcher) d.f(RequestModule.providesDispatcher(store));
    }

    @Override // f6.a
    public Dispatcher get() {
        return providesDispatcher((Store) this.storeProvider.get());
    }
}
