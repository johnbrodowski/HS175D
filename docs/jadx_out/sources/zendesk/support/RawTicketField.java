package zendesk.support;

import com.google.gson.annotations.SerializedName;
import e5.a;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class RawTicketField {
    private long accountId;

    @SerializedName("isActive")
    private boolean active;

    @SerializedName("isCollapsedForAgents")
    private boolean collapsedForAgents;
    private Date createdAt;
    private List<RawTicketFieldOption> customFieldOptions;
    private String defaultContentKey;
    private String description;

    @SerializedName("isEditableInPortal")
    private boolean editableInPortal;

    @SerializedName("isExportable")
    private boolean exportable;
    private long id;
    private int position;
    private String regexpForValidation;

    @SerializedName("isRequired")
    private boolean required;

    @SerializedName("isRequiredInPortal")
    private boolean requiredInPortal;
    private long subTypeId;
    private List<RawTicketFieldSystemOption> systemFieldOptions;
    private String tag;
    private String title;
    private String titleInPortal;
    private TicketFieldType type;
    private Date updatedAt;

    @SerializedName("isVisibleInPortal")
    private boolean visibleInPortal;

    RawTicketField() {
    }

    List<RawTicketFieldOption> getCustomFieldOptions() {
        return a.c(this.customFieldOptions);
    }

    String getDescription() {
        return this.description;
    }

    long getId() {
        return this.id;
    }

    String getRegexpForValidation() {
        return this.regexpForValidation;
    }

    List<RawTicketFieldSystemOption> getSystemFieldOptions() {
        return a.c(this.systemFieldOptions);
    }

    String getTitle() {
        return this.title;
    }

    String getTitleInPortal() {
        return this.titleInPortal;
    }

    TicketFieldType getType() {
        return this.type;
    }
}
