package zendesk.support.request;

import androidx.annotation.NonNull;
import e5.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import zendesk.belvedere.MediaResult;
import zendesk.support.suas.Action;
import zendesk.support.suas.Reducer;

/* JADX INFO: loaded from: classes2.dex */
class ReducerAttachments extends Reducer<StateAttachments> {
    private static final String LOG_FORMAT_ATTACHMENT_DROPPED = "Cannot add attachment %s. Size is %d, max attachment size is %d.";
    private static final String LOG_MESSAGE_ATTACHMENTS_DISABLED = "Cannot add attachments, they are disabled in your Zendesk settings.";

    ReducerAttachments() {
    }

    @Override // zendesk.support.suas.Reducer
    public /* bridge */ /* synthetic */ StateAttachments reduce(@NonNull StateAttachments stateAttachments, @NonNull Action action) {
        return reduce2(stateAttachments, (Action<?>) action);
    }

    @Override // zendesk.support.suas.Reducer
    @NonNull
    public StateAttachments getInitialState() {
        return new StateAttachments();
    }

    /* JADX INFO: renamed from: reduce, reason: avoid collision after fix types in other method */
    public StateAttachments reduce2(@NonNull StateAttachments stateAttachments, @NonNull Action<?> action) {
        String actionType = action.getActionType();
        actionType.hashCode();
        switch (actionType) {
            case "ATTACHMENTS_SELECTED":
                List list = (List) action.getData();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(StateRequestAttachment.convert((MediaResult) it.next()));
                }
                return stateAttachments.newBuilder().addAllSelectedAttachments(arrayList).setSelectedAttachments(a.b(arrayList, stateAttachments.getSelectedAttachments())).build();
            case "ATTACHMENTS_DESELECTED":
                List list2 = (List) action.getData();
                HashSet hashSet = new HashSet();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((MediaResult) it2.next()).F());
                }
                ArrayList arrayList2 = new ArrayList();
                for (StateRequestAttachment stateRequestAttachment : stateAttachments.getSelectedAttachments()) {
                    if (!hashSet.contains(stateRequestAttachment.getParsedLocalUri())) {
                        arrayList2.add(stateRequestAttachment);
                    }
                }
                return stateAttachments.newBuilder().setSelectedAttachments(arrayList2).build();
            case "LOAD_SETTINGS_SUCCESS":
                StateSettings stateSettings = (StateSettings) action.getData();
                ArrayList arrayList3 = new ArrayList();
                if (!stateSettings.isAttachmentsEnabled()) {
                    c5.a.k("RequestActivity", LOG_MESSAGE_ATTACHMENTS_DISABLED, new Object[0]);
                    return new StateAttachments();
                }
                long maxAttachmentSize = stateSettings.getMaxAttachmentSize();
                for (StateRequestAttachment stateRequestAttachment2 : stateAttachments.getSelectedAttachments()) {
                    if (stateRequestAttachment2.getSize() > maxAttachmentSize) {
                        c5.a.b("RequestActivity", LOG_FORMAT_ATTACHMENT_DROPPED, stateRequestAttachment2.getName(), Long.valueOf(stateRequestAttachment2.getSize()), Long.valueOf(maxAttachmentSize));
                    } else {
                        arrayList3.add(stateRequestAttachment2);
                    }
                }
                return stateAttachments.newBuilder().setSelectedAttachments(arrayList3).build();
            case "START_CONFIG":
                List<StateRequestAttachment> files = ((RequestConfiguration) action.getData()).getFiles();
                return stateAttachments.newBuilder().addAllSelectedAttachments(files).setSelectedAttachments(files).build();
            case "CLEAR_ATTACHMENTS":
                return new StateAttachments();
            default:
                return null;
        }
    }
}
