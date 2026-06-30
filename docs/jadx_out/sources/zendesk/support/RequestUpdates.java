package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestUpdates {

    @NonNull
    private final Map<String, Integer> requestIds;

    public RequestUpdates(@Nullable Map<String, Integer> map) {
        if (map == null) {
            this.requestIds = Collections.emptyMap();
        } else {
            this.requestIds = map;
        }
    }

    @NonNull
    public Map<String, Integer> getRequestUpdates() {
        return a.d(this.requestIds);
    }

    public boolean hasUpdatedRequests() {
        return !this.requestIds.isEmpty();
    }

    public boolean isRequestUnread(String str) {
        return this.requestIds.containsKey(str) && this.requestIds.get(str).intValue() > 0;
    }

    public int totalUpdates() {
        Iterator<Integer> it = this.requestIds.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }
}
