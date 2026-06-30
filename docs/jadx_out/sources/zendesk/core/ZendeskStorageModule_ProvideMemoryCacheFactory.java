package zendesk.core;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskStorageModule_ProvideMemoryCacheFactory implements b {

    private static final class InstanceHolder {
        private static final ZendeskStorageModule_ProvideMemoryCacheFactory INSTANCE = new ZendeskStorageModule_ProvideMemoryCacheFactory();

        private InstanceHolder() {
        }
    }

    public static ZendeskStorageModule_ProvideMemoryCacheFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MemoryCache provideMemoryCache() {
        return (MemoryCache) d.f(ZendeskStorageModule.provideMemoryCache());
    }

    @Override // f6.a
    public MemoryCache get() {
        return provideMemoryCache();
    }
}
