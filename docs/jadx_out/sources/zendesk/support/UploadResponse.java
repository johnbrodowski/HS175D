package zendesk.support;

import androidx.annotation.Nullable;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class UploadResponse {
    private Attachment attachment;
    private Date expiresAt;
    private String token;

    @Nullable
    public Attachment getAttachment() {
        return this.attachment;
    }

    @Nullable
    public Date getExpiresAt() {
        if (this.expiresAt == null) {
            return null;
        }
        return new Date(this.expiresAt.getTime());
    }

    @Nullable
    public String getToken() {
        return this.token;
    }
}
