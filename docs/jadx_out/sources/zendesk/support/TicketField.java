package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TicketField {
    private String description;
    private long id;
    private String regexpForValidation;
    private List<TicketFieldOption> ticketFieldOptions;
    private List<TicketFieldSystemOption> ticketFieldSystemOptions;
    private String title;
    private String titleInPortal;
    private TicketFieldType type;

    TicketField(long j7, @NonNull TicketFieldType ticketFieldType, @NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4, @NonNull List<TicketFieldOption> list, @NonNull List<TicketFieldSystemOption> list2) {
        this.id = j7;
        this.type = ticketFieldType;
        this.title = str;
        this.titleInPortal = str2;
        this.description = str3;
        this.regexpForValidation = str4;
        this.ticketFieldOptions = list;
        this.ticketFieldSystemOptions = list2;
    }

    static TicketField create(RawTicketField rawTicketField) {
        ArrayList arrayList = new ArrayList();
        Iterator<RawTicketFieldOption> it = rawTicketField.getCustomFieldOptions().iterator();
        while (it.hasNext()) {
            arrayList.add(TicketFieldOption.create(it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<RawTicketFieldSystemOption> it2 = rawTicketField.getSystemFieldOptions().iterator();
        while (it2.hasNext()) {
            arrayList2.add(TicketFieldSystemOption.create(it2.next()));
        }
        return new TicketField(rawTicketField.getId(), rawTicketField.getType() != null ? rawTicketField.getType() : TicketFieldType.Unknown, rawTicketField.getTitle(), rawTicketField.getTitleInPortal(), rawTicketField.getDescription(), rawTicketField.getRegexpForValidation(), arrayList, arrayList2);
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    public long getId() {
        return this.id;
    }

    @Nullable
    public String getRegexpForValidation() {
        return this.regexpForValidation;
    }

    @NonNull
    public List<TicketFieldOption> getTicketFieldOptions() {
        return a.c(this.ticketFieldOptions);
    }

    @NonNull
    public List<TicketFieldSystemOption> getTicketFieldSystemOptions() {
        return a.c(this.ticketFieldSystemOptions);
    }

    @NonNull
    public String getTitle() {
        return this.title;
    }

    @NonNull
    public String getTitleInPortal() {
        return this.titleInPortal;
    }

    @NonNull
    public TicketFieldType getType() {
        return this.type;
    }
}
