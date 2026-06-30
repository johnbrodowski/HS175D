package zendesk.support;

import androidx.annotation.Nullable;
import c5.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CustomField implements Serializable {
    private static final String LOG_TAG = "CustomField";
    private Long id;
    private Object value;

    public CustomField(Long l7, Object obj) {
        this.id = l7;
        this.value = obj;
    }

    public Long getId() {
        return this.id;
    }

    @Nullable
    @Deprecated
    public String getValue() {
        Object obj = this.value;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        a.k(LOG_TAG, "Custom Field Value is of a type other than String or Boolean. Is this a multi-select field?", new Object[0]);
        return null;
    }

    @Nullable
    public Boolean getValueBoolean() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        a.k(LOG_TAG, "Custom field value is not a boolean", new Object[0]);
        return null;
    }

    @Nullable
    public List<String> getValueList() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (e5.a.i(list)) {
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(it.next()));
                }
                return arrayList;
            }
        }
        a.k(LOG_TAG, "Custom field value is not a list.", new Object[0]);
        return null;
    }

    @Nullable
    public Object getValueObject() {
        return this.value;
    }

    @Nullable
    public String getValueString() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        a.k(LOG_TAG, "Custom field value is not a string", new Object[0]);
        return null;
    }
}
