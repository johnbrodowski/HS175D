package zendesk.support.guide;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.Date;
import zendesk.support.Article;

/* JADX INFO: loaded from: classes2.dex */
class ArticleViewModel implements Serializable {
    private final String authorName;
    private final String body;
    private final Date createdAt;
    private final long id;
    private final String title;

    ArticleViewModel(@NonNull Article article) {
        this.id = article.getId().longValue();
        this.title = article.getTitle();
        this.body = article.getBody();
        this.createdAt = article.getCreatedAt();
        this.authorName = article.getAuthor() == null ? null : article.getAuthor().getName();
    }

    String getAuthorName() {
        return this.authorName;
    }

    String getBody() {
        return this.body;
    }

    Date getCreatedAt() {
        return this.createdAt;
    }

    long getId() {
        return this.id;
    }

    String getTitle() {
        return this.title;
    }
}
