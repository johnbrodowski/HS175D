package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.RestServiceProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class ServiceModule_ProvidesUploadServiceFactory implements b {
    private final a restServiceProvider;

    public ServiceModule_ProvidesUploadServiceFactory(a aVar) {
        this.restServiceProvider = aVar;
    }

    public static ServiceModule_ProvidesUploadServiceFactory create(a aVar) {
        return new ServiceModule_ProvidesUploadServiceFactory(aVar);
    }

    public static UploadService providesUploadService(RestServiceProvider restServiceProvider) {
        return (UploadService) d.f(ServiceModule.providesUploadService(restServiceProvider));
    }

    @Override // f6.a
    public UploadService get() {
        return providesUploadService((RestServiceProvider) this.restServiceProvider.get());
    }
}
