package zendesk.core;

import f6.a;
import h5.b;
import h5.d;
import java.io.File;
import okhttp3.Cache;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskStorageModule_ProvideCacheFactory implements b {
    private final a fileProvider;

    public ZendeskStorageModule_ProvideCacheFactory(a aVar) {
        this.fileProvider = aVar;
    }

    public static ZendeskStorageModule_ProvideCacheFactory create(a aVar) {
        return new ZendeskStorageModule_ProvideCacheFactory(aVar);
    }

    public static Cache provideCache(File file) {
        return (Cache) d.f(ZendeskStorageModule.provideCache(file));
    }

    @Override // f6.a
    public Cache get() {
        return provideCache((File) this.fileProvider.get());
    }
}
