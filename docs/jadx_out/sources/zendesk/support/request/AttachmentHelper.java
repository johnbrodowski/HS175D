package zendesk.support.request;

import androidx.appcompat.app.AppCompatActivity;
import com.zendesk.sdk.R$bool;
import e5.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import zendesk.belvedere.BelvedereUi;
import zendesk.belvedere.MediaResult;

/* JADX INFO: loaded from: classes2.dex */
class AttachmentHelper {
    private final int[] touchableItems;
    private long maxFileSize = -1;
    private List<StateRequestAttachment> selectedAttachments = new ArrayList();
    private List<StateRequestAttachment> additionalAttachments = new ArrayList();

    AttachmentHelper(int... iArr) {
        this.touchableItems = iArr;
    }

    private List<MediaResult> requestAttachmentsToMediaResult(List<StateRequestAttachment> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<StateRequestAttachment> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StateRequestAttachment.convert(it.next()));
        }
        return arrayList;
    }

    List<StateRequestAttachment> getSelectedAttachments() {
        return a.c(this.selectedAttachments);
    }

    void showImagePicker(AppCompatActivity appCompatActivity) {
        BelvedereUi.b bVarI = BelvedereUi.a(appCompatActivity).g().h("*/*", true).l(requestAttachmentsToMediaResult(this.selectedAttachments)).j(appCompatActivity.getResources().getBoolean(R$bool.zs_request_image_picker_full_screen)).i(requestAttachmentsToMediaResult(this.additionalAttachments));
        int[] iArr = this.touchableItems;
        if (iArr != null && iArr.length > 0) {
            bVarI = bVarI.m(iArr);
        }
        long j7 = this.maxFileSize;
        if (j7 > 0) {
            bVarI = bVarI.k(j7);
        }
        bVarI.f(appCompatActivity);
    }

    void updateAttachments(Collection<StateRequestAttachment> collection, Collection<StateRequestAttachment> collection2) {
        this.selectedAttachments = a.c(new ArrayList(collection));
        this.additionalAttachments = a.c(new ArrayList(collection2));
    }

    void updateMaxFileSize(long j7) {
        this.maxFileSize = j7;
    }
}
