package zendesk.support;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class StorageModule_ProvideRequestSessionCacheFactory implements b {
    private final StorageModule module;

    public StorageModule_ProvideRequestSessionCacheFactory(StorageModule storageModule) {
        this.module = storageModule;
    }

    public static StorageModule_ProvideRequestSessionCacheFactory create(StorageModule storageModule) {
        return new StorageModule_ProvideRequestSessionCacheFactory(storageModule);
    }

    public static RequestSessionCache provideRequestSessionCache(StorageModule storageModule) {
        return (RequestSessionCache) d.f(storageModule.provideRequestSessionCache());
    }

    @Override // f6.a
    public RequestSessionCache get() {
        return provideRequestSessionCache(this.module);
    }
}
