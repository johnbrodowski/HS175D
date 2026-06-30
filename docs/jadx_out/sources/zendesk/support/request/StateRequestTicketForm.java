package zendesk.support.request;

import android.annotation.SuppressLint;
import e5.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.support.CustomField;

/* JADX INFO: loaded from: classes2.dex */
class StateRequestTicketForm implements Serializable {
    static final long NO_ID = -1;
    private final long id;
    private final Map<Long, String> ticketFields;

    public StateRequestTicketForm(long j7, List<CustomField> list) {
        this.id = j7;
        this.ticketFields = fieldsToMap(list);
    }

    @SuppressLint({"UseSparseArrays"})
    private static Map<Long, String> fieldsToMap(List<CustomField> list) {
        HashMap map = new HashMap(list.size());
        for (CustomField customField : list) {
            if (customField != null && f.b(customField.getValueString())) {
                map.put(customField.getId(), customField.getValueString());
            }
        }
        return map;
    }

    private static List<CustomField> mapToFields(Map<Long, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Long, String> entry : map.entrySet()) {
            arrayList.add(new CustomField(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    long getId() {
        return this.id;
    }

    Map<Long, String> getTicketFields() {
        return this.ticketFields;
    }

    List<CustomField> getTicketFieldsForApi() {
        return mapToFields(this.ticketFields);
    }

    StateRequestTicketForm(List<CustomField> list) {
        this(-1L, list);
    }
}
