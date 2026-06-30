package zendesk.support;

import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ServiceModule_ProvideZendeskUploadServiceFactory implements b {
    private final a uploadServiceProvider;

    public ServiceModule_ProvideZendeskUploadServiceFactory(a aVar) {
        this.uploadServiceProvider = aVar;
    }

    public static ServiceModule_ProvideZendeskUploadServiceFactory create(a aVar) {
        return new ServiceModule_ProvideZendeskUploadServiceFactory(aVar);
    }

    public static ZendeskUploadService provideZendeskUploadService(Object obj) {
        return (ZendeskUploadService) d.f(ServiceModule.provideZendeskUploadService((UploadService) obj));
    }

    @Override // f6.a
    public ZendeskUploadService get() {
        return provideZendeskUploadService(this.uploadServiceProvider.get());
    }
}
