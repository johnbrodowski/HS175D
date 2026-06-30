package zendesk.support.request;

import com.squareup.picasso.q;
import f5.a;
import zendesk.support.suas.Store;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestViewConversationsDisabled_MembersInjector implements a {
    private final f6.a afProvider;
    private final f6.a picassoProvider;
    private final f6.a storeProvider;

    public RequestViewConversationsDisabled_MembersInjector(f6.a aVar, f6.a aVar2, f6.a aVar3) {
        this.storeProvider = aVar;
        this.afProvider = aVar2;
        this.picassoProvider = aVar3;
    }

    public static a create(f6.a aVar, f6.a aVar2, f6.a aVar3) {
        return new RequestViewConversationsDisabled_MembersInjector(aVar, aVar2, aVar3);
    }

    public static void injectAf(RequestViewConversationsDisabled requestViewConversationsDisabled, Object obj) {
        requestViewConversationsDisabled.af = (ActionFactory) obj;
    }

    public static void injectPicasso(RequestViewConversationsDisabled requestViewConversationsDisabled, q qVar) {
        requestViewConversationsDisabled.picasso = qVar;
    }

    public static void injectStore(RequestViewConversationsDisabled requestViewConversationsDisabled, Store store) {
        requestViewConversationsDisabled.store = store;
    }

    public void injectMembers(RequestViewConversationsDisabled requestViewConversationsDisabled) {
        injectStore(requestViewConversationsDisabled, (Store) this.storeProvider.get());
        injectAf(requestViewConversationsDisabled, this.afProvider.get());
        injectPicasso(requestViewConversationsDisabled, (q) this.picassoProvider.get());
    }
}
