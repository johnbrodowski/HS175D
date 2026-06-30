package zendesk.support;

import androidx.annotation.NonNull;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class CategoriesResponse {
    private List<Category> categories;

    CategoriesResponse() {
    }

    @NonNull
    List<Category> getCategories() {
        return a.c(this.categories);
    }
}
