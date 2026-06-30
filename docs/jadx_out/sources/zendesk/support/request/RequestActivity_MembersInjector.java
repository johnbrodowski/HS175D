package zendesk.support.request;

import com.squareup.picasso.q;
import f5.a;
import zendesk.core.ActionHandlerRegistry;
import zendesk.support.suas.Store;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestActivity_MembersInjector implements a {
    private final f6.a actionHandlerRegistryProvider;
    private final f6.a afProvider;
    private final f6.a headlessComponentListenerProvider;
    private final f6.a picassoProvider;
    private final f6.a storeProvider;

    public RequestActivity_MembersInjector(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4, f6.a aVar5) {
        this.storeProvider = aVar;
        this.afProvider = aVar2;
        this.headlessComponentListenerProvider = aVar3;
        this.picassoProvider = aVar4;
        this.actionHandlerRegistryProvider = aVar5;
    }

    public static a create(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4, f6.a aVar5) {
        return new RequestActivity_MembersInjector(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static void injectActionHandlerRegistry(RequestActivity requestActivity, ActionHandlerRegistry actionHandlerRegistry) {
        requestActivity.actionHandlerRegistry = actionHandlerRegistry;
    }

    public static void injectAf(RequestActivity requestActivity, Object obj) {
        requestActivity.af = (ActionFactory) obj;
    }

    public static void injectHeadlessComponentListener(RequestActivity requestActivity, Object obj) {
        requestActivity.headlessComponentListener = (HeadlessComponentListener) obj;
    }

    public static void injectPicasso(RequestActivity requestActivity, q qVar) {
        requestActivity.picasso = qVar;
    }

    public static void injectStore(RequestActivity requestActivity, Store store) {
        requestActivity.store = store;
    }

    public void injectMembers(RequestActivity requestActivity) {
        injectStore(requestActivity, (Store) this.storeProvider.get());
        injectAf(requestActivity, this.afProvider.get());
        injectHeadlessComponentListener(requestActivity, this.headlessComponentListenerProvider.get());
        injectPicasso(requestActivity, (q) this.picassoProvider.get());
        injectActionHandlerRegistry(requestActivity, (ActionHandlerRegistry) this.actionHandlerRegistryProvider.get());
    }
}
