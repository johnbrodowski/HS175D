package zendesk.support;

import androidx.annotation.NonNull;
import e5.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskRequestSessionCache implements RequestSessionCache {
    private final Map<Long, TicketForm> cachedTicketForms = new HashMap();

    ZendeskRequestSessionCache() {
    }

    @Override // zendesk.support.RequestSessionCache
    public boolean containsAllTicketForms(@NonNull List<Long> list) {
        boolean z7;
        List listE = a.e(list);
        synchronized (this.cachedTicketForms) {
            try {
                Iterator it = listE.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z7 = true;
                        break;
                    }
                    if (!this.cachedTicketForms.containsKey((Long) it.next())) {
                        z7 = false;
                        break;
                    }
                }
            } finally {
            }
        }
        return z7;
    }

    @Override // zendesk.support.RequestSessionCache
    @NonNull
    public synchronized List<TicketForm> getTicketFormsById(@NonNull List<Long> list) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        List listE = a.e(list);
        synchronized (this.cachedTicketForms) {
            try {
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.cachedTicketForms.get((Long) it.next()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // zendesk.support.RequestSessionCache
    public void updateTicketFormCache(@NonNull List<TicketForm> list) {
        List<TicketForm> listE = a.e(list);
        HashMap map = new HashMap();
        for (TicketForm ticketForm : listE) {
            map.put(Long.valueOf(ticketForm.getId()), ticketForm);
        }
        synchronized (this.cachedTicketForms) {
            this.cachedTicketForms.putAll(map);
        }
    }
}
