package zendesk.support;

import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TicketForm {
    private long id;
    private String name;
    private List<TicketField> ticketFields;

    public TicketForm(long j7, String str, List<TicketField> list) {
        this.id = j7;
        this.name = str;
        this.ticketFields = a.c(list);
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public List<TicketField> getTicketFields() {
        return a.c(this.ticketFields);
    }
}
