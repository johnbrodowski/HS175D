package zendesk.support;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ServiceModule_ProvideZendeskRequestServiceFactory implements b {
    private final a requestServiceProvider;

    public ServiceModule_ProvideZendeskRequestServiceFactory(a aVar) {
        this.requestServiceProvider = aVar;
    }

    public static ServiceModule_ProvideZendeskRequestServiceFactory create(a aVar) {
        return new ServiceModule_ProvideZendeskRequestServiceFactory(aVar);
    }

    public static ZendeskRequestService provideZendeskRequestService(Object obj) {
        return (ZendeskRequestService) d.f(ServiceModule.provideZendeskRequestService((RequestService) obj));
    }

    @Override // f6.a
    public ZendeskRequestService get() {
        return provideZendeskRequestService(this.requestServiceProvider.get());
    }
}
