package zendesk.support.request;

import f6.a;
import h5.b;
import h5.d;
import java.util.List;
import zendesk.support.suas.Reducer;
import zendesk.support.suas.Store;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesStoreFactory implements b {
    private final a asyncMiddlewareProvider;
    private final a reducersProvider;

    public RequestModule_ProvidesStoreFactory(a aVar, a aVar2) {
        this.reducersProvider = aVar;
        this.asyncMiddlewareProvider = aVar2;
    }

    public static RequestModule_ProvidesStoreFactory create(a aVar, a aVar2) {
        return new RequestModule_ProvidesStoreFactory(aVar, aVar2);
    }

    public static Store providesStore(List<Reducer> list, Object obj) {
        return (Store) d.f(RequestModule.providesStore(list, (AsyncMiddleware) obj));
    }

    @Override // f6.a
    public Store get() {
        return providesStore((List) this.reducersProvider.get(), this.asyncMiddlewareProvider.get());
    }
}
