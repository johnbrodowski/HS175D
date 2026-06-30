package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.RestServiceProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideProviderModule_ProvideGuideModuleFactory implements b {
    private final a articleVoteStorageProvider;
    private final a blipsProvider;
    private final a helpCenterProvider;
    private final GuideProviderModule module;
    private final a restServiceProvider;
    private final a settingsProvider;

    public GuideProviderModule_ProvideGuideModuleFactory(GuideProviderModule guideProviderModule, a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.module = guideProviderModule;
        this.helpCenterProvider = aVar;
        this.settingsProvider = aVar2;
        this.blipsProvider = aVar3;
        this.articleVoteStorageProvider = aVar4;
        this.restServiceProvider = aVar5;
    }

    public static GuideProviderModule_ProvideGuideModuleFactory create(GuideProviderModule guideProviderModule, a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new GuideProviderModule_ProvideGuideModuleFactory(guideProviderModule, aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static GuideModule provideGuideModule(GuideProviderModule guideProviderModule, HelpCenterProvider helpCenterProvider, HelpCenterSettingsProvider helpCenterSettingsProvider, HelpCenterBlipsProvider helpCenterBlipsProvider, ArticleVoteStorage articleVoteStorage, RestServiceProvider restServiceProvider) {
        return (GuideModule) d.f(guideProviderModule.provideGuideModule(helpCenterProvider, helpCenterSettingsProvider, helpCenterBlipsProvider, articleVoteStorage, restServiceProvider));
    }

    @Override // f6.a
    public GuideModule get() {
        return provideGuideModule(this.module, (HelpCenterProvider) this.helpCenterProvider.get(), (HelpCenterSettingsProvider) this.settingsProvider.get(), (HelpCenterBlipsProvider) this.blipsProvider.get(), (ArticleVoteStorage) this.articleVoteStorageProvider.get(), (RestServiceProvider) this.restServiceProvider.get());
    }
}
