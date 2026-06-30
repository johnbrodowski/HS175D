package zendesk.support;

/* JADX INFO: loaded from: classes2.dex */
public interface ArticleVoteStorage {
    ArticleVote getStoredArticleVote(Long l7);

    void removeStoredArticleVote(Long l7);

    void storeArticleVote(Long l7, ArticleVote articleVote);
}
