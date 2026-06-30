package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ArticlesSearchResponse implements ArticlesResponse {
    private List<Category> categories;
    private String nextPage;
    private String previousPage;
    private List<Article> results;
    private List<Section> sections;
    private List<zendesk.core.User> users;

    ArticlesSearchResponse() {
    }

    @Override // zendesk.support.ArticlesResponse
    @NonNull
    public List<Article> getArticles() {
        return a.c(this.results);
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
