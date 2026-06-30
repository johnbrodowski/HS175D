package zendesk.support.requestlist;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.MemoryCache;
import zendesk.support.SupportBlipsProvider;
import zendesk.support.SupportSettingsProvider;
import zendesk.support.requestlist.RequestInfoDataSource;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestListModule_ModelFactory implements b {
    private final a blipsProvider;
    private final a memoryCacheProvider;
    private final RequestListModule module;
    private final a requestInfoDataSourceProvider;
    private final a settingsProvider;

    public RequestListModule_ModelFactory(RequestListModule requestListModule, a aVar, a aVar2, a aVar3, a aVar4) {
        this.module = requestListModule;
        this.requestInfoDataSourceProvider = aVar;
        this.memoryCacheProvider = aVar2;
        this.blipsProvider = aVar3;
        this.settingsProvider = aVar4;
    }

    public static RequestListModule_ModelFactory create(RequestListModule requestListModule, a aVar, a aVar2, a aVar3, a aVar4) {
        return new RequestListModule_ModelFactory(requestListModule, aVar, aVar2, aVar3, aVar4);
    }

    public static RequestListModel model(RequestListModule requestListModule, RequestInfoDataSource.Repository repository, MemoryCache memoryCache, SupportBlipsProvider supportBlipsProvider, SupportSettingsProvider supportSettingsProvider) {
        return (RequestListModel) d.f(requestListModule.model(repository, memoryCache, supportBlipsProvider, supportSettingsProvider));
    }

    @Override // f6.a
    public RequestListModel get() {
        return model(this.module, (RequestInfoDataSource.Repository) this.requestInfoDataSourceProvider.get(), (MemoryCache) this.memoryCacheProvider.get(), (SupportBlipsProvider) this.blipsProvider.get(), (SupportSettingsProvider) this.settingsProvider.get());
    }
}
