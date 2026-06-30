package zendesk.support.request;

import android.annotation.SuppressLint;
import e5.a;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class StateIdMapper implements Serializable {
    private final Map<Long, Long> localToRemote;
    private final Map<Long, Long> remoteToLocal;

    private StateIdMapper(Map<Long, Long> map, Map<Long, Long> map2) {
        this.remoteToLocal = map;
        this.localToRemote = map2;
    }

    StateIdMapper addIdMapping(Long l7, Long l8) {
        this.remoteToLocal.put(l7, l8);
        this.localToRemote.put(l8, l7);
        return copy();
    }

    StateIdMapper copy() {
        return new StateIdMapper(a.d(this.remoteToLocal), a.d(this.localToRemote));
    }

    Long getLocalId(Long l7) {
        return this.remoteToLocal.get(l7);
    }

    Long getRemoteId(Long l7) {
        return this.localToRemote.get(l7);
    }

    Set<Long> getRemoteIds() {
        return this.remoteToLocal.keySet();
    }

    boolean hasLocalId(Long l7) {
        return this.remoteToLocal.containsKey(l7) && this.localToRemote.containsValue(l7);
    }

    boolean hasRemoteId(Long l7) {
        return this.localToRemote.containsKey(l7) && this.remoteToLocal.containsValue(l7);
    }

    public String toString() {
        return "IdMapper{ remoteToLocal=" + this.remoteToLocal + " localToRemote=" + this.localToRemote + '}';
    }

    @SuppressLint({"UseSparseArrays"})
    StateIdMapper() {
        this.localToRemote = new HashMap();
        this.remoteToLocal = new HashMap();
    }
}
