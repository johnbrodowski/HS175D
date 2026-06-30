package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CategoryItem implements HelpItem {
    private boolean expanded = true;

    @SerializedName("id")
    private Long id;

    @SerializedName("name")
    private String name;

    @SerializedName("section_count")
    private int sectionCount;
    private List<SectionItem> sections;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Long l7 = this.id;
        Long l8 = ((CategoryItem) obj).id;
        return l7 != null ? l7.equals(l8) : l8 == null;
    }

    @Override // zendesk.support.HelpItem
    @Nullable
    public Long getId() {
        return this.id;
    }

    @Override // zendesk.support.HelpItem
    @NonNull
    public String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    @Override // zendesk.support.HelpItem
    @Nullable
    public Long getParentId() {
        return null;
    }

    public List<SectionItem> getSections() {
        return a.c(this.sections);
    }

    @Override // zendesk.support.HelpItem
    public int getViewType() {
        return 1;
    }

    public int hashCode() {
        Long l7 = this.id;
        if (l7 != null) {
            return l7.hashCode();
        }
        return 0;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public boolean setExpanded(boolean z7) {
        this.expanded = z7;
        return z7;
    }

    public void setSections(List<SectionItem> list) {
        this.sections = a.c(list);
    }
}
