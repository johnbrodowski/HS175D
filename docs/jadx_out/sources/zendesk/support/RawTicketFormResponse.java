package zendesk.support;

import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class RawTicketFormResponse {
    private List<RawTicketField> ticketFields;
    private List<RawTicketForm> ticketForms;

    RawTicketFormResponse() {
    }

    List<RawTicketField> getTicketFields() {
        return a.c(this.ticketFields);
    }

    List<RawTicketForm> getTicketForms() {
        return a.c(this.ticketForms);
    }
}
