package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ArticlesListResponse implements ArticlesResponse {
    private List<Article> articles;
    private List<Category> categories;
    private String nextPage;
    private String previousPage;
    private List<Section> sections;
    private List<zendesk.core.User> users;

    ArticlesListResponse() {
    }

    @Override // zendesk.support.ArticlesResponse
    @NonNull
    public List<Article> getArticles() {
        return a.c(this.articles);
    }

    @Override // zendesk.support.ArticlesResponse
    @NonNull
    public List<Category> getCategories() {
        return a.c(this.categories);
    }

    @Nullable
    public String getNextPage() {
        return this.nextPage;
    }

    @Nullable
    public String getPreviousPage() {
        return this.previousPage;
    }

    @Override // zendesk.support.ArticlesResponse
    @NonNull
    public List<Section> getSections() {
        return a.c(this.sections);
    }

    @Override // zendesk.support.ArticlesResponse
    @NonNull
    public List<zendesk.core.User> getUsers() {
        return a.c(this.users);
    }
}
