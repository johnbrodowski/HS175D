package zendesk.support.requestlist;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestListModule_PresenterFactory implements b {
    private final a modelProvider;
    private final RequestListModule module;

    public RequestListModule_PresenterFactory(RequestListModule requestListModule, a aVar) {
        this.module = requestListModule;
        this.modelProvider = aVar;
    }

    public static RequestListModule_PresenterFactory create(RequestListModule requestListModule, a aVar) {
        return new RequestListModule_PresenterFactory(requestListModule, aVar);
    }

    public static RequestListPresenter presenter(RequestListModule requestListModule, Object obj) {
        return (RequestListPresenter) d.f(requestListModule.presenter((RequestListModel) obj));
    }

    @Override // f6.a
    public RequestListPresenter get() {
        return presenter(this.module, this.modelProvider.get());
    }
}
