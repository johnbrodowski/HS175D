package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ArticleResponse {
    private Article article;
    private List<zendesk.core.User> users;

    ArticleResponse() {
    }

    @Nullable
    Article getArticle() {
        return this.article;
    }

    @NonNull
    List<zendesk.core.User> getUsers() {
        return a.c(this.users);
    }
}
