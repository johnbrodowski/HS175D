package zendesk.messaging.ui;

import androidx.annotation.Nullable;
import zendesk.messaging.Attachment;
import zendesk.messaging.AttachmentSettings;
import zendesk.messaging.MessagingItem$FileQuery$FailureReason;

/* JADX INFO: loaded from: classes2.dex */
abstract class EndUserCellFileState extends EndUserCellBaseState {
    abstract Attachment getAttachment();

    @Nullable
    abstract AttachmentSettings getAttachmentSettings();

    @Nullable
    abstract MessagingItem$FileQuery$FailureReason getFailureReason();
}
