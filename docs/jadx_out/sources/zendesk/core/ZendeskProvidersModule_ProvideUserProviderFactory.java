package zendesk.core;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskProvidersModule_ProvideUserProviderFactory implements b {
    private final a userServiceProvider;

    public ZendeskProvidersModule_ProvideUserProviderFactory(a aVar) {
        this.userServiceProvider = aVar;
    }

    public static ZendeskProvidersModule_ProvideUserProviderFactory create(a aVar) {
        return new ZendeskProvidersModule_ProvideUserProviderFactory(aVar);
    }

    public static UserProvider provideUserProvider(Object obj) {
        return (UserProvider) d.f(ZendeskProvidersModule.provideUserProvider((UserService) obj));
    }

    @Override // f6.a
    public UserProvider get() {
        return provideUserProvider(this.userServiceProvider.get());
    }
}
