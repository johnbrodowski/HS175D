package zendesk.support.request;

import android.annotation.SuppressLint;
import android.net.Uri;
import d5.b;
import d5.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zendesk.belvedere.MediaResult;
import zendesk.belvedere.a;
import zendesk.belvedere.c;
import zendesk.support.Attachment;
import zendesk.support.UploadProvider;
import zendesk.support.UploadResponse;

/* JADX INFO: loaded from: classes2.dex */
class AttachmentUploadService {
    private final a belvedere;
    private final List<StateRequestAttachment> errorItems;
    private final List<StateRequestAttachment> itemsForUpload;
    private final List<StateRequestAttachment> processedItems;
    private List<ResolveCallback> resolveCallbacks;
    private f resultListener;
    private final UploadProvider uploadProvider;
    private final Object lock = new Object();
    private String subDirectory = UtilsAttachment.getTemporaryRequestCacheDir();
    private final Map<Long, Long> localToRemoteMap = new HashMap();

    static class AttachmentUploadResult {
        private final Map<Long, Long> localToRemoteIdMap;
        private final List<StateRequestAttachment> requestAttachments;

        AttachmentUploadResult(List<StateRequestAttachment> list, Map<Long, Long> map) {
            this.requestAttachments = list;
            this.localToRemoteIdMap = map;
        }

        Map<Long, Long> getLocalToRemoteIdMap() {
            return this.localToRemoteIdMap;
        }

        List<StateRequestAttachment> getRequestAttachments() {
            return this.requestAttachments;
        }
    }

    private class AttachmentsCallback extends f {
        private final StateRequestAttachment requestAttachment;

        AttachmentsCallback(StateRequestAttachment stateRequestAttachment) {
            this.requestAttachment = stateRequestAttachment;
        }

        @Override // d5.f
        public void onError(d5.a aVar) {
            c5.a.k("RequestActivity", "Error uploading file: %s | Error: %s", this.requestAttachment, aVar.d());
            AttachmentUploadService.this.errorUpload(this.requestAttachment);
        }

        @Override // d5.f
        public void onSuccess(UploadResponse uploadResponse) {
            c5.a.b("RequestActivity", "Successfully uploaded file: %s | Result: %s", this.requestAttachment, uploadResponse);
            AttachmentUploadService.this.localToRemoteMap.put(Long.valueOf(this.requestAttachment.getId()), uploadResponse.getAttachment().getId());
            AttachmentUploadService.this.uploadSuccess(this.requestAttachment, uploadResponse);
        }
    }

    private class ResolveCallback extends c {
        private final StateRequestAttachment requestAttachment;

        private ResolveCallback(StateRequestAttachment stateRequestAttachment) {
            this.requestAttachment = stateRequestAttachment;
        }

        @Override // zendesk.belvedere.c
        public void success(List<MediaResult> list) {
            Uri parsedLocalUri = this.requestAttachment.getParsedLocalUri();
            if (list.size() <= 0 || AttachmentUploadService.this.isUploadFinished()) {
                c5.a.k("RequestActivity", "Unable to resolve attachment: %s", parsedLocalUri);
                AttachmentUploadService.this.errorUpload(this.requestAttachment);
            } else {
                c5.a.k("RequestActivity", "Successfully resolved attachment: %s", parsedLocalUri);
                StateRequestAttachment stateRequestAttachmentUpdateRequestAttachment = AttachmentUploadService.this.updateRequestAttachment(this.requestAttachment, list.get(0));
                AttachmentUploadService.this.uploadProvider.uploadAttachment(stateRequestAttachmentUpdateRequestAttachment.getName(), stateRequestAttachmentUpdateRequestAttachment.getLocalFile(), stateRequestAttachmentUpdateRequestAttachment.getMimeType(), AttachmentUploadService.this.new AttachmentsCallback(stateRequestAttachmentUpdateRequestAttachment));
            }
        }
    }

    @SuppressLint({"UseSparseArrays"})
    AttachmentUploadService(UploadProvider uploadProvider, a aVar, List<StateRequestAttachment> list) {
        this.uploadProvider = uploadProvider;
        this.belvedere = aVar;
        this.itemsForUpload = list;
        this.resolveCallbacks = new ArrayList(list.size());
        this.processedItems = new ArrayList(list.size());
        this.errorItems = new ArrayList(list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void errorUpload(StateRequestAttachment stateRequestAttachment) {
        synchronized (this.lock) {
            this.errorItems.add(stateRequestAttachment);
        }
        notifyIfFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUploadFinished() {
        boolean z7;
        synchronized (this.lock) {
            z7 = e5.a.i(this.errorItems) || (this.processedItems.size() == this.itemsForUpload.size());
        }
        return z7;
    }

    private void notifyIfFinished() {
        c5.a.b("RequestActivity", "Notify if finished. Listener: %s, isUploadFinished: %s", this.resultListener, Boolean.valueOf(isUploadFinished()));
        if (!isUploadFinished() || this.resultListener == null) {
            return;
        }
        if (e5.a.g(this.errorItems)) {
            this.resultListener.onSuccess(new AttachmentUploadResult(e5.a.c(this.processedItems), this.localToRemoteMap));
        } else {
            this.resultListener.onError(new b("Error uploading attachments."));
        }
        this.resultListener = null;
    }

    private MediaResult renameFile(File file, long j7) {
        MediaResult mediaResultD = this.belvedere.d(UtilsAttachment.getAttachmentSubDir(this.subDirectory, j7), file.getName());
        c5.a.b("RequestActivity", "Rename local file: %s -> %s", file.getAbsolutePath(), mediaResultD.B().getAbsolutePath());
        if (file.renameTo(mediaResultD.B())) {
            return mediaResultD;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StateRequestAttachment updateRequestAttachment(StateRequestAttachment stateRequestAttachment, MediaResult mediaResult) {
        return stateRequestAttachment.newBuilder().setLocalFile(mediaResult.B()).setName(mediaResult.E()).setMimeType(mediaResult.D()).setLocalUri(mediaResult.H().toString()).build();
    }

    private void uploadAttachment(StateRequestAttachment stateRequestAttachment) {
        Uri parsedLocalUri = stateRequestAttachment.getParsedLocalUri();
        if (parsedLocalUri == null || isUploadFinished()) {
            c5.a.k("RequestActivity", "Unable to parse uri, skipping. | %s", stateRequestAttachment.getLocalUri());
            errorUpload(stateRequestAttachment);
        } else {
            ResolveCallback resolveCallback = new ResolveCallback(stateRequestAttachment);
            this.resolveCallbacks.add(resolveCallback);
            this.belvedere.h(Collections.singletonList(parsedLocalUri), this.subDirectory, resolveCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSuccess(StateRequestAttachment stateRequestAttachment, UploadResponse uploadResponse) {
        String localUri;
        File localFile;
        Attachment attachment = uploadResponse.getAttachment();
        MediaResult mediaResultRenameFile = renameFile(stateRequestAttachment.getLocalFile(), attachment.getId().longValue());
        if (mediaResultRenameFile != null) {
            localUri = mediaResultRenameFile.H().toString();
            localFile = mediaResultRenameFile.B();
        } else {
            localUri = stateRequestAttachment.getLocalUri();
            localFile = stateRequestAttachment.getLocalFile();
        }
        StateRequestAttachment stateRequestAttachmentBuild = stateRequestAttachment.newBuilder().setLocalUri(localUri).setLocalFile(localFile).setToken(uploadResponse.getToken()).setUrl(attachment.getContentUrl()).setMimeType(attachment.getContentType()).setName(attachment.getFileName()).build();
        synchronized (this.lock) {
            this.processedItems.add(stateRequestAttachmentBuild);
        }
        notifyIfFinished();
    }

    void setResultListener(f fVar) {
        this.resultListener = fVar;
        notifyIfFinished();
    }

    void start(String str) {
        if (e5.f.b(str)) {
            this.subDirectory = UtilsAttachment.getCacheDirForRequestId(str);
        }
        c5.a.b("RequestActivity", "Start uploading attachments", new Object[0]);
        Iterator<StateRequestAttachment> it = this.itemsForUpload.iterator();
        while (it.hasNext()) {
            uploadAttachment(it.next());
        }
    }
}
