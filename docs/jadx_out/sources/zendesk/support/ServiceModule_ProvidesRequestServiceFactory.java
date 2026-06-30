package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.RestServiceProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class ServiceModule_ProvidesRequestServiceFactory implements b {
    private final a restServiceProvider;

    public ServiceModule_ProvidesRequestServiceFactory(a aVar) {
        this.restServiceProvider = aVar;
    }

    public static ServiceModule_ProvidesRequestServiceFactory create(a aVar) {
        return new ServiceModule_ProvidesRequestServiceFactory(aVar);
    }

    public static RequestService providesRequestService(RestServiceProvider restServiceProvider) {
        return (RequestService) d.f(ServiceModule.providesRequestService(restServiceProvider));
    }

    @Override // f6.a
    public RequestService get() {
        return providesRequestService((RestServiceProvider) this.restServiceProvider.get());
    }
}
