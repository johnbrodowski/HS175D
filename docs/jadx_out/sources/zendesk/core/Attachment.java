package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class Attachment {
    private String contentType;
    private String contentUrl;
    private String fileName;
    private Long id;
    private String mappedContentUrl;
    private Long size;
    private List<Attachment> thumbnails;
    private String url;

    Attachment() {
    }

    @Nullable
    public String getContentType() {
        return this.contentType;
    }

    @Nullable
    public String getContentUrl() {
        return this.contentUrl;
    }

    @Nullable
    public String getFileName() {
        return this.fileName;
    }

    @Nullable
    public Long getId() {
        return this.id;
    }

    public Long getSize() {
        return this.size;
    }

    @NonNull
    public List<Attachment> getThumbnails() {
        return a.c(this.thumbnails);
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }
}
