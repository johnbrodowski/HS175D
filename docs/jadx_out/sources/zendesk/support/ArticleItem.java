package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class ArticleItem implements HelpItem {
    private Long id;
    private String name;

    @SerializedName("section_id")
    private Long sectionId;

    public ArticleItem(Long l7, Long l8, String str) {
        this.id = l7;
        this.sectionId = l8;
        this.name = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ArticleItem articleItem = (ArticleItem) obj;
        Long l7 = this.id;
        if (l7 == null ? articleItem.id != null : !l7.equals(articleItem.id)) {
            return false;
        }
        Long l8 = this.sectionId;
        Long l9 = articleItem.sectionId;
        return l8 != null ? l8.equals(l9) : l9 == null;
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
        return this.sectionId;
    }

    @Override // zendesk.support.HelpItem
    public int getViewType() {
        return 3;
    }

    public int hashCode() {
        Long l7 = this.id;
        int iHashCode = (l7 != null ? l7.hashCode() : 0) * 31;
        Long l8 = this.sectionId;
        return iHashCode + (l8 != null ? l8.hashCode() : 0);
    }
}
