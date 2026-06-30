package zendesk.support.request;

import com.squareup.picasso.q;
import f5.a;
import zendesk.support.suas.Store;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestViewConversationsEnabled_MembersInjector implements a {
    private final f6.a afProvider;
    private final f6.a cellFactoryProvider;
    private final f6.a picassoProvider;
    private final f6.a storeProvider;

    public RequestViewConversationsEnabled_MembersInjector(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4) {
        this.storeProvider = aVar;
        this.afProvider = aVar2;
        this.cellFactoryProvider = aVar3;
        this.picassoProvider = aVar4;
    }

    public static a create(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4) {
        return new RequestViewConversationsEnabled_MembersInjector(aVar, aVar2, aVar3, aVar4);
    }

    public static void injectAf(RequestViewConversationsEnabled requestViewConversationsEnabled, Object obj) {
        requestViewConversationsEnabled.af = (ActionFactory) obj;
    }

    public static void injectCellFactory(RequestViewConversationsEnabled requestViewConversationsEnabled, Object obj) {
        requestViewConversationsEnabled.cellFactory = (CellFactory) obj;
    }

    public static void injectPicasso(RequestViewConversationsEnabled requestViewConversationsEnabled, q qVar) {
        requestViewConversationsEnabled.picasso = qVar;
    }

    public static void injectStore(RequestViewConversationsEnabled requestViewConversationsEnabled, Store store) {
        requestViewConversationsEnabled.store = store;
    }

    public void injectMembers(RequestViewConversationsEnabled requestViewConversationsEnabled) {
        injectStore(requestViewConversationsEnabled, (Store) this.storeProvider.get());
        injectAf(requestViewConversationsEnabled, this.afProvider.get());
        injectCellFactory(requestViewConversationsEnabled, this.cellFactoryProvider.get());
        injectPicasso(requestViewConversationsEnabled, (q) this.picassoProvider.get());
    }
}
