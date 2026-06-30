package zendesk.support;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class FlatArticle implements Comparable<FlatArticle> {
    private Article article;
    private Category category;
    private Section section;

    public FlatArticle(Category category, Section section, Article article) {
        this.category = category == null ? new Category() : category;
        this.section = section == null ? new Section() : section;
        this.article = article == null ? new Article() : article;
    }

    @NonNull
    public Article getArticle() {
        return this.article;
    }

    @NonNull
    public Category getCategory() {
        return this.category;
    }

    @NonNull
    public Section getSection() {
        return this.section;
    }

    public String toString() {
        return this.category.getName() + ", " + this.section.getName() + ", " + this.article.getTitle();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull FlatArticle flatArticle) {
        if (flatArticle == null) {
            return -1;
        }
        return toString().compareTo(flatArticle.toString());
    }
}
