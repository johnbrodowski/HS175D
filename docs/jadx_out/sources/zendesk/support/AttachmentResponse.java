package zendesk.support;

import androidx.annotation.NonNull;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class AttachmentResponse {
    private List<HelpCenterAttachment> articleAttachments;

    AttachmentResponse() {
    }

    @NonNull
    List<HelpCenterAttachment> getArticleAttachments() {
        return a.c(this.articleAttachments);
    }
}
