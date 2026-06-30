package zendesk.support;

import java.util.HashMap;
import java.util.Map;
import zendesk.core.BaseStorage;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskArticleVoteStorage implements ArticleVoteStorage {
    private static final String ARTICLE_VOTE_KEY = "help_center_stored_article_votes";
    private final BaseStorage baseStorage;

    static class ArticleVoteMapWrapper {
        Map<Long, ArticleVote> map;

        ArticleVoteMapWrapper() {
        }
    }

    ZendeskArticleVoteStorage(BaseStorage baseStorage) {
        this.baseStorage = baseStorage;
    }

    private Map<Long, ArticleVote> getStoredArticleVotes() {
        ArticleVoteMapWrapper articleVoteMapWrapper = (ArticleVoteMapWrapper) this.baseStorage.get(ARTICLE_VOTE_KEY, ArticleVoteMapWrapper.class);
        if (articleVoteMapWrapper != null) {
            return articleVoteMapWrapper.map;
        }
        return null;
    }

    private void storeArticleVoteHolder(Map<Long, ArticleVote> map) {
        ArticleVoteMapWrapper articleVoteMapWrapper = new ArticleVoteMapWrapper();
        articleVoteMapWrapper.map = map;
        this.baseStorage.put(ARTICLE_VOTE_KEY, articleVoteMapWrapper);
    }

    @Override // zendesk.support.ArticleVoteStorage
    public ArticleVote getStoredArticleVote(Long l7) {
        Map<Long, ArticleVote> storedArticleVotes = getStoredArticleVotes();
        if (storedArticleVotes == null || !storedArticleVotes.containsKey(l7)) {
            return null;
        }
        return storedArticleVotes.get(l7);
    }

    @Override // zendesk.support.ArticleVoteStorage
    public void removeStoredArticleVote(Long l7) {
        Map<Long, ArticleVote> storedArticleVotes;
        if (l7 == null || (storedArticleVotes = getStoredArticleVotes()) == null || !storedArticleVotes.containsKey(l7)) {
            return;
        }
        storedArticleVotes.remove(l7);
        storeArticleVoteHolder(storedArticleVotes);
    }

    @Override // zendesk.support.ArticleVoteStorage
    public void storeArticleVote(Long l7, ArticleVote articleVote) {
        Map<Long, ArticleVote> storedArticleVotes = getStoredArticleVotes();
        if (storedArticleVotes == null) {
            storedArticleVotes = new HashMap<>();
        }
        if (articleVote != null) {
            storedArticleVotes.put(l7, articleVote);
            storeArticleVoteHolder(storedArticleVotes);
        }
    }
}
