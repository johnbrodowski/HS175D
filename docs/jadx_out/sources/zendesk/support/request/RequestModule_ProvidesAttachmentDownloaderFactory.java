package zendesk.support.request;

import f6.a;
import h5.b;
import h5.d;
import zendesk.support.request.AttachmentDownloaderComponent;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesAttachmentDownloaderFactory implements b {
    private final a attachmentToDiskServiceProvider;
    private final a belvedereProvider;

    public RequestModule_ProvidesAttachmentDownloaderFactory(a aVar, a aVar2) {
        this.belvedereProvider = aVar;
        this.attachmentToDiskServiceProvider = aVar2;
    }

    public static RequestModule_ProvidesAttachmentDownloaderFactory create(a aVar, a aVar2) {
        return new RequestModule_ProvidesAttachmentDownloaderFactory(aVar, aVar2);
    }

    public static AttachmentDownloaderComponent.AttachmentDownloader providesAttachmentDownloader(zendesk.belvedere.a aVar, Object obj) {
        return (AttachmentDownloaderComponent.AttachmentDownloader) d.f(RequestModule.providesAttachmentDownloader(aVar, (AttachmentDownloadService) obj));
    }

    @Override // f6.a
    public AttachmentDownloaderComponent.AttachmentDownloader get() {
        return providesAttachmentDownloader((zendesk.belvedere.a) this.belvedereProvider.get(), this.attachmentToDiskServiceProvider.get());
    }
}
