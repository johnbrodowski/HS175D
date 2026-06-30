package zendesk.support;

import f6.a;
import h5.d;
import h5.e;
import zendesk.core.CoreModule;
import zendesk.core.CoreModule_GetBlipsProviderFactory;
import zendesk.core.CoreModule_GetRestServiceProviderFactory;
import zendesk.core.CoreModule_GetSessionStorageFactory;
import zendesk.core.CoreModule_GetSettingsProviderFactory;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerGuideSdkProvidersComponent {

    static final class Builder {
        private CoreModule coreModule;
        private GuideProviderModule guideProviderModule;

        public GuideSdkProvidersComponent build() {
            d.a(this.coreModule, CoreModule.class);
            d.a(this.guideProviderModule, GuideProviderModule.class);
            return new GuideSdkProvidersComponentImpl(this.coreModule, this.guideProviderModule);
        }

        public Builder coreModule(CoreModule coreModule) {
            this.coreModule = (CoreModule) d.b(coreModule);
            return this;
        }

        public Builder guideProviderModule(GuideProviderModule guideProviderModule) {
            this.guideProviderModule = (GuideProviderModule) d.b(guideProviderModule);
            return this;
        }

        private Builder() {
        }
    }

    private static final class GuideSdkProvidersComponentImpl implements GuideSdkProvidersComponent {
        private a getBlipsProvider;
        private a getRestServiceProvider;
        private a getSessionStorageProvider;
        private a getSettingsProvider;
        private final GuideSdkProvidersComponentImpl guideSdkProvidersComponentImpl;
        private a provideArticleVoteStorageProvider;
        private a provideCustomNetworkConfigProvider;
        private a provideDeviceLocaleProvider;
        private a provideGuideModuleProvider;
        private a provideHelpCenterCachingInterceptorProvider;
        private a provideHelpCenterProvider;
        private a provideHelpCenterSessionCacheProvider;
        private a provideSettingsProvider;
        private a provideZendeskHelpCenterServiceProvider;
        private a provideZendeskLocaleConverterProvider;
        private a providesHelpCenterBlipsProvider;
        private a providesHelpCenterServiceProvider;

        private void initialize(CoreModule coreModule, GuideProviderModule guideProviderModule) {
            this.getSettingsProvider = CoreModule_GetSettingsProviderFactory.create(coreModule);
            this.provideZendeskLocaleConverterProvider = h5.a.a(GuideProviderModule_ProvideZendeskLocaleConverterFactory.create());
            a aVarA = h5.a.a(GuideProviderModule_ProvideDeviceLocaleFactory.create(guideProviderModule));
            this.provideDeviceLocaleProvider = aVarA;
            this.provideSettingsProvider = h5.a.a(GuideProviderModule_ProvideSettingsProviderFactory.create(guideProviderModule, this.getSettingsProvider, this.provideZendeskLocaleConverterProvider, aVarA));
            CoreModule_GetBlipsProviderFactory coreModule_GetBlipsProviderFactoryCreate = CoreModule_GetBlipsProviderFactory.create(coreModule);
            this.getBlipsProvider = coreModule_GetBlipsProviderFactoryCreate;
            this.providesHelpCenterBlipsProvider = h5.a.a(GuideProviderModule_ProvidesHelpCenterBlipsProviderFactory.create(guideProviderModule, coreModule_GetBlipsProviderFactoryCreate, this.provideDeviceLocaleProvider));
            this.getRestServiceProvider = CoreModule_GetRestServiceProviderFactory.create(coreModule);
            a aVarA2 = e.a(GuideProviderModule_ProvideHelpCenterCachingInterceptorFactory.create());
            this.provideHelpCenterCachingInterceptorProvider = aVarA2;
            a aVarA3 = e.a(GuideProviderModule_ProvideCustomNetworkConfigFactory.create(aVarA2));
            this.provideCustomNetworkConfigProvider = aVarA3;
            a aVarA4 = h5.a.a(GuideProviderModule_ProvidesHelpCenterServiceFactory.create(this.getRestServiceProvider, aVarA3));
            this.providesHelpCenterServiceProvider = aVarA4;
            this.provideZendeskHelpCenterServiceProvider = h5.a.a(GuideProviderModule_ProvideZendeskHelpCenterServiceFactory.create(aVarA4, this.provideZendeskLocaleConverterProvider));
            a aVarA5 = h5.a.a(GuideProviderModule_ProvideHelpCenterSessionCacheFactory.create());
            this.provideHelpCenterSessionCacheProvider = aVarA5;
            this.provideHelpCenterProvider = h5.a.a(GuideProviderModule_ProvideHelpCenterProviderFactory.create(guideProviderModule, this.provideSettingsProvider, this.providesHelpCenterBlipsProvider, this.provideZendeskHelpCenterServiceProvider, aVarA5));
            CoreModule_GetSessionStorageFactory coreModule_GetSessionStorageFactoryCreate = CoreModule_GetSessionStorageFactory.create(coreModule);
            this.getSessionStorageProvider = coreModule_GetSessionStorageFactoryCreate;
            a aVarA6 = h5.a.a(GuideProviderModule_ProvideArticleVoteStorageFactory.create(coreModule_GetSessionStorageFactoryCreate));
            this.provideArticleVoteStorageProvider = aVarA6;
            this.provideGuideModuleProvider = h5.a.a(GuideProviderModule_ProvideGuideModuleFactory.create(guideProviderModule, this.provideHelpCenterProvider, this.provideSettingsProvider, this.providesHelpCenterBlipsProvider, aVarA6, this.getRestServiceProvider));
        }

        private Guide injectGuide(Guide guide) {
            Guide_MembersInjector.injectGuideModule(guide, (GuideModule) this.provideGuideModuleProvider.get());
            Guide_MembersInjector.injectBlipsProvider(guide, (HelpCenterBlipsProvider) this.providesHelpCenterBlipsProvider.get());
            return guide;
        }

        @Override // zendesk.support.GuideSdkProvidersComponent
        public Guide inject(Guide guide) {
            return injectGuide(guide);
        }

        private GuideSdkProvidersComponentImpl(CoreModule coreModule, GuideProviderModule guideProviderModule) {
            this.guideSdkProvidersComponentImpl = this;
            initialize(coreModule, guideProviderModule);
        }
    }

    private DaggerGuideSdkProvidersComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
