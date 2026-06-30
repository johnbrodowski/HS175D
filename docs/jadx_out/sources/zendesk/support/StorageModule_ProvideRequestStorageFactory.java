package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.MemoryCache;
import zendesk.core.SessionStorage;

/* JADX INFO: loaded from: classes2.dex */
public final class StorageModule_ProvideRequestStorageFactory implements b {
    private final a baseStorageProvider;
    private final a memoryCacheProvider;
    private final StorageModule module;
    private final a requestMigratorProvider;

    public StorageModule_ProvideRequestStorageFactory(StorageModule storageModule, a aVar, a aVar2, a aVar3) {
        this.module = storageModule;
        this.baseStorageProvider = aVar;
        this.requestMigratorProvider = aVar2;
        this.memoryCacheProvider = aVar3;
    }

    public static StorageModule_ProvideRequestStorageFactory create(StorageModule storageModule, a aVar, a aVar2, a aVar3) {
        return new StorageModule_ProvideRequestStorageFactory(storageModule, aVar, aVar2, aVar3);
    }

    public static RequestStorage provideRequestStorage(StorageModule storageModule, SessionStorage sessionStorage, Object obj, MemoryCache memoryCache) {
        return (RequestStorage) d.f(storageModule.provideRequestStorage(sessionStorage, (RequestMigrator) obj, memoryCache));
    }

    @Override // f6.a
    public RequestStorage get() {
        return provideRequestStorage(this.module, (SessionStorage) this.baseStorageProvider.get(), this.requestMigratorProvider.get(), (MemoryCache) this.memoryCacheProvider.get());
    }
}
