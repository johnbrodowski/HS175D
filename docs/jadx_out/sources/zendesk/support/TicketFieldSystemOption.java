package zendesk.support;

/* JADX INFO: loaded from: classes2.dex */
public class TicketFieldSystemOption {
    private String name;
    private String value;

    TicketFieldSystemOption(String str, String str2) {
        this.name = str;
        this.value = str2;
    }

    static TicketFieldSystemOption create(RawTicketFieldSystemOption rawTicketFieldSystemOption) {
        return new TicketFieldSystemOption(rawTicketFieldSystemOption.getName(), rawTicketFieldSystemOption.getValue());
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }
}
