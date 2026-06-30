package zendesk.support.request;

import android.annotation.SuppressLint;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pair;
import e5.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
class StateMessageMergeUtil {
    private StateMessageMergeUtil() {
    }

    static List<StateMessage> mergeMessages(List<StateMessage> list, List<StateMessage> list2) {
        Pair<List<StateMessage>, List<StateMessage>> pairMergeRemoteMessagesById = mergeRemoteMessagesById(list, list2);
        return a.g(pairMergeRemoteMessagesById.second) ? pairMergeRemoteMessagesById.first : mergeRemoteMessagesBySortOrder(pairMergeRemoteMessagesById.first, pairMergeRemoteMessagesById.second);
    }

    @SuppressLint({"UseSparseArrays"})
    private static Pair<List<StateMessage>, List<StateMessage>> mergeRemoteMessagesById(List<StateMessage> list, List<StateMessage> list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (StateMessage stateMessage : list2) {
            linkedHashMap.put(Long.valueOf(stateMessage.getId()), stateMessage);
        }
        ArrayList arrayList = new ArrayList();
        for (StateMessage stateMessage2 : list) {
            if (linkedHashMap.containsKey(Long.valueOf(stateMessage2.getId()))) {
                arrayList.add(synchronizeAttachmentOrder(stateMessage2, (StateMessage) linkedHashMap.remove(Long.valueOf(stateMessage2.getId()))));
            } else {
                arrayList.add(stateMessage2);
            }
        }
        return Pair.create(arrayList, new ArrayList(linkedHashMap.values()));
    }

    private static List<StateMessage> mergeRemoteMessagesBySortOrder(List<StateMessage> list, List<StateMessage> list2) {
        int size = list.size();
        int size2 = list2.size();
        ArrayList arrayList = new ArrayList(size + size2);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= size && i8 >= size2) {
                break;
            }
            if (i7 >= size || i8 >= size2) {
                break;
            }
            StateMessage stateMessage = list.get(i7);
            StateMessage stateMessage2 = list2.get(i8);
            if (stateMessage.getId() == stateMessage2.getId()) {
                arrayList.add(synchronizeAttachmentOrder(stateMessage, stateMessage2));
                i7++;
            } else if (stateMessage.getDate().before(stateMessage2.getDate())) {
                arrayList.add(stateMessage);
                i7++;
            } else {
                arrayList.add(stateMessage2);
            }
            i8++;
        }
        if (i7 < size) {
            arrayList.addAll(list.subList(i7, size));
        } else {
            arrayList.addAll(list2.subList(i8, size2));
        }
        return arrayList;
    }

    static List<StateRequestUser> mergeUsers(List<StateRequestUser> list, List<StateRequestUser> list2) {
        TreeSet treeSet = new TreeSet(new Comparator<StateRequestUser>() { // from class: zendesk.support.request.StateMessageMergeUtil.2
            @Override // java.util.Comparator
            public int compare(StateRequestUser stateRequestUser, StateRequestUser stateRequestUser2) {
                return (int) (stateRequestUser.getId() - stateRequestUser2.getId());
            }
        });
        treeSet.addAll(list2);
        treeSet.addAll(list);
        return new ArrayList(treeSet);
    }

    static List<StateMessage> removeMessageById(long j7, List<StateMessage> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (StateMessage stateMessage : list) {
            if (stateMessage.getId() != j7) {
                arrayList.add(stateMessage);
            }
        }
        return arrayList;
    }

    @SuppressLint({"UseSparseArrays"})
    @VisibleForTesting
    static StateMessage synchronizeAttachmentOrder(StateMessage stateMessage, StateMessage stateMessage2) {
        if (a.g(stateMessage2.getAttachments())) {
            return stateMessage2;
        }
        final HashMap map = new HashMap();
        int size = stateMessage.getAttachments().size();
        for (int i7 = 0; i7 < size; i7++) {
            map.put(Long.valueOf(stateMessage.getAttachments().get(i7).getId()), Integer.valueOf(i7));
        }
        ArrayList arrayList = new ArrayList(stateMessage2.getAttachments());
        Collections.sort(arrayList, new Comparator<StateRequestAttachment>() { // from class: zendesk.support.request.StateMessageMergeUtil.1
            @Override // java.util.Comparator
            public int compare(StateRequestAttachment stateRequestAttachment, StateRequestAttachment stateRequestAttachment2) {
                Integer num = (Integer) map.get(Long.valueOf(stateRequestAttachment.getId()));
                Integer num2 = (Integer) map.get(Long.valueOf(stateRequestAttachment2.getId()));
                if (num == null && num2 == null) {
                    return 0;
                }
                if (num2 == null) {
                    return 1;
                }
                if (num == null) {
                    return -1;
                }
                return num.intValue() - num2.intValue();
            }
        });
        return stateMessage2.withAttachments(arrayList);
    }
}
