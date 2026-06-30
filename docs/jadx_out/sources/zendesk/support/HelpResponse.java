package zendesk.support;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class HelpResponse {
    private List<CategoryItem> categories;

    @SerializedName("category_count")
    private int categoryCount;

    HelpResponse() {
    }

    @NonNull
    public List<CategoryItem> getCategories() {
        return a.c(this.categories);
    }

    public int getCategoryCount() {
        return this.categoryCount;
    }
}
