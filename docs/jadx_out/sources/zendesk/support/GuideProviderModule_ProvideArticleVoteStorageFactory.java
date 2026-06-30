package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.SessionStorage;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideProviderModule_ProvideArticleVoteStorageFactory implements b {
    private final a baseStorageProvider;

    public GuideProviderModule_ProvideArticleVoteStorageFactory(a aVar) {
        this.baseStorageProvider = aVar;
    }

    public static GuideProviderModule_ProvideArticleVoteStorageFactory create(a aVar) {
        return new GuideProviderModule_ProvideArticleVoteStorageFactory(aVar);
    }

    public static ArticleVoteStorage provideArticleVoteStorage(SessionStorage sessionStorage) {
        return (ArticleVoteStorage) d.f(GuideProviderModule.provideArticleVoteStorage(sessionStorage));
    }

    @Override // f6.a
    public ArticleVoteStorage get() {
        return provideArticleVoteStorage((SessionStorage) this.baseStorageProvider.get());
    }
}
