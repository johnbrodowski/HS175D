package zendesk.core;

import f6.a;
import h5.b;
import h5.d;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskProvidersModule_ProvideUserServiceFactory implements b {
    private final a retrofitProvider;

    public ZendeskProvidersModule_ProvideUserServiceFactory(a aVar) {
        this.retrofitProvider = aVar;
    }

    public static ZendeskProvidersModule_ProvideUserServiceFactory create(a aVar) {
        return new ZendeskProvidersModule_ProvideUserServiceFactory(aVar);
    }

    public static UserService provideUserService(Retrofit retrofit) {
        return (UserService) d.f(ZendeskProvidersModule.provideUserService(retrofit));
    }

    @Override // f6.a
    public UserService get() {
        return provideUserService((Retrofit) this.retrofitProvider.get());
    }
}
