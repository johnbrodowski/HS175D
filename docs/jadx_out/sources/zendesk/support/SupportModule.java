package zendesk.support;

import java.util.UUID;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public class SupportModule {
    private final ArticleVoteStorage articleVoteStorage;
    private final SupportBlipsProvider blipsProvider;
    private final HelpCenterProvider helpCenterProvider;
    private final UUID id = UUID.randomUUID();
    private final OkHttpClient okHttpClient;
    private final RequestProvider requestProvider;
    private final SupportSettingsProvider settingsProvider;
    private final UploadProvider uploadProvider;
    private final ZendeskTracker zendeskTracker;

    public SupportModule(RequestProvider requestProvider, UploadProvider uploadProvider, HelpCenterProvider helpCenterProvider, SupportSettingsProvider supportSettingsProvider, SupportBlipsProvider supportBlipsProvider, OkHttpClient okHttpClient, ZendeskTracker zendeskTracker, ArticleVoteStorage articleVoteStorage) {
        this.requestProvider = requestProvider;
        this.uploadProvider = uploadProvider;
        this.helpCenterProvider = helpCenterProvider;
        this.settingsProvider = supportSettingsProvider;
        this.blipsProvider = supportBlipsProvider;
        this.okHttpClient = okHttpClient;
        this.zendeskTracker = zendeskTracker;
        this.articleVoteStorage = articleVoteStorage;
    }

    public UUID getId() {
        return this.id;
    }

    ArticleVoteStorage providesArticleVoteStorage() {
        return this.articleVoteStorage;
    }

    SupportBlipsProvider providesBlipsProvider() {
        return this.blipsProvider;
    }

    HelpCenterProvider providesHelpCenterProvider() {
        return this.helpCenterProvider;
    }

    OkHttpClient providesOkHttpClient() {
        return this.okHttpClient;
    }

    RequestProvider providesRequestProvider() {
        return this.requestProvider;
    }

    SupportSettingsProvider providesSettingsProvider() {
        return this.settingsProvider;
    }

    UploadProvider providesUploadProvider() {
        return this.uploadProvider;
    }

    ZendeskTracker providesZendeskTracker() {
        return this.zendeskTracker;
    }
}
