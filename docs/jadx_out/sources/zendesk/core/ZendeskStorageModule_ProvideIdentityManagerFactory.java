package zendesk.core;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskStorageModule_ProvideIdentityManagerFactory implements b {
    private final a identityStorageProvider;

    public ZendeskStorageModule_ProvideIdentityManagerFactory(a aVar) {
        this.identityStorageProvider = aVar;
    }

    public static ZendeskStorageModule_ProvideIdentityManagerFactory create(a aVar) {
        return new ZendeskStorageModule_ProvideIdentityManagerFactory(aVar);
    }

    public static IdentityManager provideIdentityManager(Object obj) {
        return (IdentityManager) d.f(ZendeskStorageModule.provideIdentityManager((IdentityStorage) obj));
    }

    @Override // f6.a
    public IdentityManager get() {
        return provideIdentityManager(this.identityStorageProvider.get());
    }
}
