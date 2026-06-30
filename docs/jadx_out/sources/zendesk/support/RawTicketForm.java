package zendesk.support;

import com.google.gson.annotations.SerializedName;
import e5.a;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class RawTicketForm {
    private Date createdAt;
    private boolean endUserVisible;
    private long id;
    private boolean inAllBrands;
    private boolean inAllOrganizations;

    @SerializedName("active")
    private boolean isActive;

    @SerializedName("default")
    private boolean isDefault;
    private String name;
    private int position;
    private String rawDisplayName;
    private String rawName;
    private List<Long> restrictedBrandIds;
    private List<Long> restrictedOrganizationIds;
    private List<Long> ticketFieldIds;
    private Date updatedAt;
    private String url;

    RawTicketForm() {
    }

    public static TicketForm create(RawTicketForm rawTicketForm, List<TicketField> list) {
        return new TicketForm(rawTicketForm.getId(), rawTicketForm.getName(), list);
    }

    long getId() {
        return this.id;
    }

    String getName() {
        return this.name;
    }

    List<Long> getTicketFieldIds() {
        return a.c(this.ticketFieldIds);
    }
}
