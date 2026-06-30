package zendesk.support;

import d5.d;
import d5.f;
import java.io.File;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskUploadService {
    private static final String LOG_TAG = "ZendeskUploadService";
    private final UploadService uploadService;

    public ZendeskUploadService(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    void deleteAttachment(String str, f fVar) {
        this.uploadService.deleteAttachment(str).enqueue(new d(fVar));
    }

    void uploadAttachment(String str, File file, String str2, f fVar) {
        this.uploadService.uploadAttachment(str, RequestBody.create(MediaType.parse(str2), file)).enqueue(new d(fVar));
    }
}
