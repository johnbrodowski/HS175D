package zendesk.support.request;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import e5.a;
import e5.c;
import e5.e;
import e5.f;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zendesk.belvedere.MediaResult;
import zendesk.support.Attachment;
import zendesk.support.AttachmentFile;
import zendesk.support.CommentResponse;
import zendesk.support.IdUtil;

/* JADX INFO: loaded from: classes2.dex */
class StateRequestAttachment implements Serializable, Comparable<StateRequestAttachment> {
    private static final String DEFAULT_MIME_TYPE = "application/octet-stream";
    private final int height;
    private final long id;
    private final transient File localFile;
    private final String localUri;
    private final String mimeType;
    private final String name;
    private final long size;
    private final String thumbnailUrl;
    private final String token;
    private final String url;
    private final int width;

    static class Builder {
        private int height;
        private long id;
        private File localFile;
        private String localUri;
        private String mimeType;
        private String name;
        private long size;
        private String thumbnailUrl;
        private String token;
        private String url;
        private int width;

        StateRequestAttachment build() {
            return new StateRequestAttachment(this);
        }

        Builder setHeight(int i7) {
            this.height = i7;
            return this;
        }

        Builder setId(long j7) {
            this.id = j7;
            return this;
        }

        Builder setLocalFile(File file) {
            this.localFile = file;
            return this;
        }

        Builder setLocalUri(String str) {
            this.localUri = str;
            return this;
        }

        Builder setMimeType(String str) {
            this.mimeType = str;
            return this;
        }

        Builder setName(String str) {
            this.name = str;
            return this;
        }

        Builder setSize(long j7) {
            this.size = j7;
            return this;
        }

        void setThumbnailUrl(String str) {
            this.thumbnailUrl = str;
        }

        Builder setToken(String str) {
            this.token = str;
            return this;
        }

        Builder setUrl(String str) {
            this.url = str;
            return this;
        }

        Builder setWidth(int i7) {
            this.width = i7;
            return this;
        }

        private Builder(StateRequestAttachment stateRequestAttachment) {
            this.id = stateRequestAttachment.getId();
            this.localFile = stateRequestAttachment.getLocalFile();
            this.localUri = stateRequestAttachment.getLocalUri();
            this.url = stateRequestAttachment.getUrl();
            this.token = stateRequestAttachment.getToken();
            this.mimeType = stateRequestAttachment.getMimeType();
            this.name = stateRequestAttachment.getName();
            this.size = stateRequestAttachment.getSize();
            this.width = stateRequestAttachment.getWidth();
            this.height = stateRequestAttachment.getHeight();
            this.thumbnailUrl = stateRequestAttachment.getThumbnailUrl();
        }
    }

    static Pair<Map<Long, StateRequestAttachment>, StateIdMapper> convert(List<CommentResponse> list, Map<Long, MediaResult> map, StateIdMapper stateIdMapper) {
        ArrayList arrayList = new ArrayList();
        Iterator<CommentResponse> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getAttachments());
        }
        return convert(arrayList, stateIdMapper, map);
    }

    private static String getMimeTypeForFile(File file) {
        return e.b(c.a(file.getName()));
    }

    int getHeight() {
        return this.height;
    }

    long getId() {
        return this.id;
    }

    File getLocalFile() {
        return this.localFile;
    }

    String getLocalUri() {
        return this.localUri;
    }

    String getMimeType() {
        return f.b(this.mimeType) ? this.mimeType : DEFAULT_MIME_TYPE;
    }

    String getName() {
        return this.name;
    }

    Uri getParsedLocalUri() {
        return Uri.parse(this.localUri);
    }

    long getSize() {
        return this.size;
    }

    String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    String getToken() {
        return this.token;
    }

    String getUrl() {
        return this.url;
    }

    int getWidth() {
        return this.width;
    }

    boolean isAvailableLocally() {
        return (this.localUri == null || getParsedLocalUri() == null || this.localFile == null) ? false : true;
    }

    Builder newBuilder() {
        return new Builder();
    }

    public String toString() {
        return "RequestAttachment{id=" + this.id + ", localUri='" + this.localUri + "', localFile=" + this.localFile + ", url='" + this.url + "', token='" + this.token + "', mimeType='" + this.mimeType + "', name='" + this.name + "', size='" + this.size + "', width='" + this.width + "', height='" + this.height + "'}";
    }

    StateRequestAttachment(long j7, String str, File file, String str2, String str3, String str4, String str5, long j8, int i7, int i8, String str6) {
        this.id = j7;
        this.localUri = str;
        this.localFile = file;
        this.url = str2;
        this.token = str3;
        this.mimeType = str4;
        this.name = str5;
        this.size = j8;
        this.width = i7;
        this.height = i8;
        this.thumbnailUrl = str6;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull StateRequestAttachment stateRequestAttachment) {
        return (int) (this.id - stateRequestAttachment.id);
    }

    static Pair<Map<Long, StateRequestAttachment>, StateIdMapper> convert(List<Attachment> list, StateIdMapper stateIdMapper, Map<Long, MediaResult> map) {
        long jNewLongId;
        String string;
        File file;
        String contentUrl;
        HashMap map2 = new HashMap(list.size());
        for (Attachment attachment : list) {
            if (attachment.getId() != null) {
                if (stateIdMapper.hasLocalId(attachment.getId())) {
                    jNewLongId = stateIdMapper.getLocalId(attachment.getId()).longValue();
                } else {
                    jNewLongId = IdUtil.newLongId();
                    stateIdMapper.addIdMapping(attachment.getId(), Long.valueOf(jNewLongId));
                }
                long j7 = jNewLongId;
                if (map.containsKey(attachment.getId())) {
                    MediaResult mediaResult = map.get(attachment.getId());
                    File fileB = mediaResult.B();
                    string = mediaResult.H().toString();
                    file = fileB;
                } else {
                    string = null;
                    file = null;
                }
                long jLongValue = attachment.getSize() != null ? attachment.getSize().longValue() : -1L;
                long jLongValue2 = attachment.getWidth() != null ? attachment.getWidth().longValue() : -1L;
                long jLongValue3 = attachment.getHeight() != null ? attachment.getHeight().longValue() : -1L;
                if (a.i(attachment.getThumbnails())) {
                    contentUrl = attachment.getThumbnails().get(0).getContentUrl();
                } else {
                    contentUrl = "";
                }
                map2.put(attachment.getId(), new StateRequestAttachment(j7, string, file, attachment.getContentUrl(), "", attachment.getContentType(), attachment.getFileName(), jLongValue, (int) jLongValue2, (int) jLongValue3, contentUrl));
            }
        }
        return Pair.create(map2, stateIdMapper);
    }

    private StateRequestAttachment(Builder builder) {
        this.localFile = builder.localFile;
        this.localUri = builder.localUri;
        this.mimeType = builder.mimeType;
        this.name = builder.name;
        this.id = builder.id;
        this.url = builder.url;
        this.token = builder.token;
        this.size = builder.size;
        this.width = builder.width;
        this.height = builder.height;
        this.thumbnailUrl = builder.thumbnailUrl;
    }

    static StateRequestAttachment convert(MediaResult mediaResult) {
        return new StateRequestAttachment(IdUtil.newLongId(), mediaResult.H().toString(), mediaResult.B(), "", "", mediaResult.D(), mediaResult.E(), mediaResult.G(), (int) mediaResult.I(), (int) mediaResult.C(), "");
    }

    static StateRequestAttachment convert(File file) {
        return new StateRequestAttachment(IdUtil.newLongId(), Uri.fromFile(file).toString(), file, "", "", getMimeTypeForFile(file), file.getName(), file.length(), -1, -1, "");
    }

    static StateRequestAttachment convert(AttachmentFile attachmentFile) {
        return new StateRequestAttachment(IdUtil.newLongId(), Uri.fromFile(attachmentFile.getFile()).toString(), attachmentFile.getFile(), "", "", getMimeTypeForFile(attachmentFile.getFile()), attachmentFile.getFileName(), attachmentFile.getFile().length(), -1, -1, "");
    }

    static MediaResult convert(StateRequestAttachment stateRequestAttachment) {
        return new MediaResult(stateRequestAttachment.getLocalFile(), stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getName(), stateRequestAttachment.getMimeType(), stateRequestAttachment.getSize(), stateRequestAttachment.getWidth(), stateRequestAttachment.getHeight());
    }
}
