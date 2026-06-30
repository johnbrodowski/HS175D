package zendesk.support.requestlist;

import f5.a;
import zendesk.core.ActionHandlerRegistry;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestListActivity_MembersInjector implements a {
    private final f6.a actionHandlerRegistryProvider;
    private final f6.a modelProvider;
    private final f6.a presenterProvider;
    private final f6.a syncHandlerProvider;
    private final f6.a viewProvider;

    public RequestListActivity_MembersInjector(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4, f6.a aVar5) {
        this.presenterProvider = aVar;
        this.viewProvider = aVar2;
        this.modelProvider = aVar3;
        this.actionHandlerRegistryProvider = aVar4;
        this.syncHandlerProvider = aVar5;
    }

    public static a create(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4, f6.a aVar5) {
        return new RequestListActivity_MembersInjector(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static void injectActionHandlerRegistry(RequestListActivity requestListActivity, ActionHandlerRegistry actionHandlerRegistry) {
        requestListActivity.actionHandlerRegistry = actionHandlerRegistry;
    }

    public static void injectModel(RequestListActivity requestListActivity, Object obj) {
        requestListActivity.model = (RequestListModel) obj;
    }

    public static void injectPresenter(RequestListActivity requestListActivity, Object obj) {
        requestListActivity.presenter = (RequestListPresenter) obj;
    }

    public static void injectSyncHandler(RequestListActivity requestListActivity, Object obj) {
        requestListActivity.syncHandler = (RequestListSyncHandler) obj;
    }

    public static void injectView(RequestListActivity requestListActivity, Object obj) {
        requestListActivity.view = (RequestListView) obj;
    }

    public void injectMembers(RequestListActivity requestListActivity) {
        injectPresenter(requestListActivity, this.presenterProvider.get());
        injectView(requestListActivity, this.viewProvider.get());
        injectModel(requestListActivity, this.modelProvider.get());
        injectActionHandlerRegistry(requestListActivity, (ActionHandlerRegistry) this.actionHandlerRegistryProvider.get());
        injectSyncHandler(requestListActivity, this.syncHandlerProvider.get());
    }
}
