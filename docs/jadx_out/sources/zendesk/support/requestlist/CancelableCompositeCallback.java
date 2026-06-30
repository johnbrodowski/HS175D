package zendesk.support.requestlist;

import d5.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class CancelableCompositeCallback {
    private Set<e> zendeskCallbacks = new HashSet();

    CancelableCompositeCallback() {
    }

    public void add(e... eVarArr) {
        for (e eVar : eVarArr) {
            add(eVar);
        }
    }

    public void cancel() {
        Iterator<e> it = this.zendeskCallbacks.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.zendeskCallbacks.clear();
    }

    public void add(e eVar) {
        this.zendeskCallbacks.add(eVar);
    }
}
