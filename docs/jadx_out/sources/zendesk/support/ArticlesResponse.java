package zendesk.support;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface ArticlesResponse {
    @NonNull
    List<Article> getArticles();

    @NonNull
    List<Category> getCategories();

    @NonNull
    List<Section> getSections();

    @NonNull
    List<zendesk.core.User> getUsers();
}
