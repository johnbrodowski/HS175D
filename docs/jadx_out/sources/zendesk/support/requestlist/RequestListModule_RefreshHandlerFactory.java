package zendesk.support.requestlist;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestListModule_RefreshHandlerFactory implements b {
    private final a presenterProvider;

    public RequestListModule_RefreshHandlerFactory(a aVar) {
        this.presenterProvider = aVar;
    }

    public static RequestListModule_RefreshHandlerFactory create(a aVar) {
        return new RequestListModule_RefreshHandlerFactory(aVar);
    }

    public static RequestListSyncHandler refreshHandler(Object obj) {
        return (RequestListSyncHandler) d.f(RequestListModule.refreshHandler((RequestListPresenter) obj));
    }

    @Override // f6.a
    public RequestListSyncHandler get() {
        return refreshHandler(this.presenterProvider.get());
    }
}
