package zendesk.support;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
class RawTicketFieldOption {
    private long id;

    @SerializedName("default")
    private boolean isDefault;
    private String name;
    private String rawName;
    private String value;

    RawTicketFieldOption() {
    }

    public static TicketFieldOption create(RawTicketFieldOption rawTicketFieldOption) {
        return new TicketFieldOption(rawTicketFieldOption.getId(), rawTicketFieldOption.getName(), rawTicketFieldOption.getValue(), rawTicketFieldOption.isDefault());
    }

    long getId() {
        return this.id;
    }

    String getName() {
        return this.name;
    }

    String getValue() {
        return this.value;
    }

    boolean isDefault() {
        return this.isDefault;
    }
}
