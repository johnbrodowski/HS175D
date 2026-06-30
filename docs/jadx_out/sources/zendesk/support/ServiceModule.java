package zendesk.support;

import zendesk.core.RestServiceProvider;

/* JADX INFO: loaded from: classes2.dex */
class ServiceModule {
    ServiceModule() {
    }

    static ZendeskRequestService provideZendeskRequestService(RequestService requestService) {
        return new ZendeskRequestService(requestService);
    }

    static ZendeskUploadService provideZendeskUploadService(UploadService uploadService) {
        return new ZendeskUploadService(uploadService);
    }

    static RequestService providesRequestService(RestServiceProvider restServiceProvider) {
        return (RequestService) restServiceProvider.createRestService(RequestService.class, "5.1.1", "Support");
    }

    static UploadService providesUploadService(RestServiceProvider restServiceProvider) {
        return (UploadService) restServiceProvider.createRestService(UploadService.class, "5.1.1", "Support");
    }
}
