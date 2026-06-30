package zendesk.support.request;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesComponentListenerFactory implements b {
    private final a attachmentDownloaderProvider;
    private final a persistenceProvider;
    private final a updatesComponentProvider;

    public RequestModule_ProvidesComponentListenerFactory(a aVar, a aVar2, a aVar3) {
        this.persistenceProvider = aVar;
        this.attachmentDownloaderProvider = aVar2;
        this.updatesComponentProvider = aVar3;
    }

    public static RequestModule_ProvidesComponentListenerFactory create(a aVar, a aVar2, a aVar3) {
        return new RequestModule_ProvidesComponentListenerFactory(aVar, aVar2, aVar3);
    }

    public static HeadlessComponentListener providesComponentListener(Object obj, Object obj2, Object obj3) {
        return (HeadlessComponentListener) d.f(RequestModule.providesComponentListener((ComponentPersistence) obj, (AttachmentDownloaderComponent) obj2, (ComponentUpdateActionHandlers) obj3));
    }

    @Override // f6.a
    public HeadlessComponentListener get() {
        return providesComponentListener(this.persistenceProvider.get(), this.attachmentDownloaderProvider.get(), this.updatesComponentProvider.get());
    }
}
