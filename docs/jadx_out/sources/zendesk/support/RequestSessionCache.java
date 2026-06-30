package zendesk.support;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface RequestSessionCache {
    boolean containsAllTicketForms(@NonNull List<Long> list);

    @NonNull
    List<TicketForm> getTicketFormsById(@NonNull List<Long> list);

    void updateTicketFormCache(@NonNull List<TicketForm> list);
}
