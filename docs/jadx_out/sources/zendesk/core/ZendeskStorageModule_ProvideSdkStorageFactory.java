package zendesk.core;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskStorageModule_ProvideSdkStorageFactory implements b {
    private final a memoryCacheProvider;
    private final a sdkBaseStorageProvider;
    private final a sessionStorageProvider;
    private final a settingsStorageProvider;

    public ZendeskStorageModule_ProvideSdkStorageFactory(a aVar, a aVar2, a aVar3, a aVar4) {
        this.settingsStorageProvider = aVar;
        this.sessionStorageProvider = aVar2;
        this.sdkBaseStorageProvider = aVar3;
        this.memoryCacheProvider = aVar4;
    }

    public static ZendeskStorageModule_ProvideSdkStorageFactory create(a aVar, a aVar2, a aVar3, a aVar4) {
        return new ZendeskStorageModule_ProvideSdkStorageFactory(aVar, aVar2, aVar3, aVar4);
    }

    public static Storage provideSdkStorage(Object obj, SessionStorage sessionStorage, BaseStorage baseStorage, MemoryCache memoryCache) {
        return (Storage) d.f(ZendeskStorageModule.provideSdkStorage((SettingsStorage) obj, sessionStorage, baseStorage, memoryCache));
    }

    @Override // f6.a
    public Storage get() {
        return provideSdkStorage(this.settingsStorageProvider.get(), (SessionStorage) this.sessionStorageProvider.get(), (BaseStorage) this.sdkBaseStorageProvider.get(), (MemoryCache) this.memoryCacheProvider.get());
    }
}
