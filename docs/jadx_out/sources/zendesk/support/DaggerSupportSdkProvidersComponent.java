package zendesk.support;

import f6.a;
import h5.d;
import zendesk.core.CoreModule;
import zendesk.core.CoreModule_ActionHandlerRegistryFactory;
import zendesk.core.CoreModule_GetApplicationContextFactory;
import zendesk.core.CoreModule_GetAuthenticationProviderFactory;
import zendesk.core.CoreModule_GetBlipsProviderFactory;
import zendesk.core.CoreModule_GetMemoryCacheFactory;
import zendesk.core.CoreModule_GetRestServiceProviderFactory;
import zendesk.core.CoreModule_GetSessionStorageFactory;
import zendesk.core.CoreModule_GetSettingsProviderFactory;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerSupportSdkProvidersComponent {

    static final class Builder {
        private CoreModule coreModule;
        private GuideModule guideModule;
        private ProviderModule providerModule;
        private StorageModule storageModule;
        private SupportApplicationModule supportApplicationModule;

        public SupportSdkProvidersComponent build() {
            d.a(this.supportApplicationModule, SupportApplicationModule.class);
            d.a(this.coreModule, CoreModule.class);
            if (this.providerModule == null) {
                this.providerModule = new ProviderModule();
            }
            d.a(this.guideModule, GuideModule.class);
            if (this.storageModule == null) {
                this.storageModule = new StorageModule();
            }
            return new SupportSdkProvidersComponentImpl(this.supportApplicationModule, this.coreModule, this.providerModule, this.guideModule, this.storageModule);
        }

        public Builder coreModule(CoreModule coreModule) {
            this.coreModule = (CoreModule) d.b(coreModule);
            return this;
        }

        public Builder guideModule(GuideModule guideModule) {
            this.guideModule = (GuideModule) d.b(guideModule);
            return this;
        }

        public Builder providerModule(ProviderModule providerModule) {
            this.providerModule = (ProviderModule) d.b(providerModule);
            return this;
        }

        @Deprecated
        public Builder serviceModule(ServiceModule serviceModule) {
            d.b(serviceModule);
            return this;
        }

        public Builder storageModule(StorageModule storageModule) {
            this.storageModule = (StorageModule) d.b(storageModule);
            return this;
        }

        public Builder supportApplicationModule(SupportApplicationModule supportApplicationModule) {
            this.supportApplicationModule = (SupportApplicationModule) d.b(supportApplicationModule);
            return this;
        }

        private Builder() {
        }
    }

    private static final class SupportSdkProvidersComponentImpl implements SupportSdkProvidersComponent {
        private final CoreModule coreModule;
        private a getApplicationContextProvider;
        private a getAuthenticationProvider;
        private a getBlipsProvider;
        private a getMemoryCacheProvider;
        private a getRestServiceProvider;
        private a getSessionStorageProvider;
        private a getSettingsProvider;
        private a provideLocaleProvider;
        private a provideMetadataProvider;
        private a provideProviderStoreProvider;
        private a provideRequestMigratorProvider;
        private a provideRequestProvider;
        private a provideRequestSessionCacheProvider;
        private a provideRequestStorageProvider;
        private a provideSdkSettingsProvider;
        private a provideSupportBlipsProvider;
        private a provideSupportModuleProvider;
        private a provideUploadProvider;
        private a provideZendeskLocaleConverterProvider;
        private a provideZendeskRequestServiceProvider;
        private a provideZendeskUploadServiceProvider;
        private a providesArticleVoteStorageProvider;
        private a providesHelpCenterProvider;
        private a providesRequestServiceProvider;
        private a providesUploadServiceProvider;
        private a providesZendeskTrackerProvider;
        private final SupportSdkProvidersComponentImpl supportSdkProvidersComponentImpl;

        private void initialize(SupportApplicationModule supportApplicationModule, CoreModule coreModule, ProviderModule providerModule, GuideModule guideModule, StorageModule storageModule) {
            this.providesHelpCenterProvider = GuideModule_ProvidesHelpCenterProviderFactory.create(guideModule);
            this.getSettingsProvider = CoreModule_GetSettingsProviderFactory.create(coreModule);
            this.provideLocaleProvider = h5.a.a(SupportApplicationModule_ProvideLocaleFactory.create(supportApplicationModule));
            a aVarA = h5.a.a(ProviderModule_ProvideZendeskLocaleConverterFactory.create(providerModule));
            this.provideZendeskLocaleConverterProvider = aVarA;
            this.provideSdkSettingsProvider = h5.a.a(ProviderModule_ProvideSdkSettingsProviderFactory.create(providerModule, this.getSettingsProvider, this.provideLocaleProvider, aVarA));
            this.getAuthenticationProvider = CoreModule_GetAuthenticationProviderFactory.create(coreModule);
            CoreModule_GetRestServiceProviderFactory coreModule_GetRestServiceProviderFactoryCreate = CoreModule_GetRestServiceProviderFactory.create(coreModule);
            this.getRestServiceProvider = coreModule_GetRestServiceProviderFactoryCreate;
            a aVarA2 = h5.a.a(ServiceModule_ProvidesRequestServiceFactory.create(coreModule_GetRestServiceProviderFactoryCreate));
            this.providesRequestServiceProvider = aVarA2;
            this.provideZendeskRequestServiceProvider = h5.a.a(ServiceModule_ProvideZendeskRequestServiceFactory.create(aVarA2));
            this.getSessionStorageProvider = CoreModule_GetSessionStorageFactory.create(coreModule);
            CoreModule_GetApplicationContextFactory coreModule_GetApplicationContextFactoryCreate = CoreModule_GetApplicationContextFactory.create(coreModule);
            this.getApplicationContextProvider = coreModule_GetApplicationContextFactoryCreate;
            this.provideRequestMigratorProvider = h5.a.a(StorageModule_ProvideRequestMigratorFactory.create(storageModule, coreModule_GetApplicationContextFactoryCreate));
            CoreModule_GetMemoryCacheFactory coreModule_GetMemoryCacheFactoryCreate = CoreModule_GetMemoryCacheFactory.create(coreModule);
            this.getMemoryCacheProvider = coreModule_GetMemoryCacheFactoryCreate;
            this.provideRequestStorageProvider = h5.a.a(StorageModule_ProvideRequestStorageFactory.create(storageModule, this.getSessionStorageProvider, this.provideRequestMigratorProvider, coreModule_GetMemoryCacheFactoryCreate));
            this.provideRequestSessionCacheProvider = h5.a.a(StorageModule_ProvideRequestSessionCacheFactory.create(storageModule));
            this.providesZendeskTrackerProvider = h5.a.a(SupportApplicationModule_ProvidesZendeskTrackerFactory.create(supportApplicationModule));
            this.provideMetadataProvider = h5.a.a(SupportApplicationModule_ProvideMetadataFactory.create(supportApplicationModule, this.getApplicationContextProvider));
            CoreModule_GetBlipsProviderFactory coreModule_GetBlipsProviderFactoryCreate = CoreModule_GetBlipsProviderFactory.create(coreModule);
            this.getBlipsProvider = coreModule_GetBlipsProviderFactoryCreate;
            a aVarA3 = h5.a.a(ProviderModule_ProvideSupportBlipsProviderFactory.create(providerModule, coreModule_GetBlipsProviderFactoryCreate));
            this.provideSupportBlipsProvider = aVarA3;
            this.provideRequestProvider = h5.a.a(ProviderModule_ProvideRequestProviderFactory.create(providerModule, this.provideSdkSettingsProvider, this.getAuthenticationProvider, this.provideZendeskRequestServiceProvider, this.provideRequestStorageProvider, this.provideRequestSessionCacheProvider, this.providesZendeskTrackerProvider, this.provideMetadataProvider, aVarA3));
            a aVarA4 = h5.a.a(ServiceModule_ProvidesUploadServiceFactory.create(this.getRestServiceProvider));
            this.providesUploadServiceProvider = aVarA4;
            a aVarA5 = h5.a.a(ServiceModule_ProvideZendeskUploadServiceFactory.create(aVarA4));
            this.provideZendeskUploadServiceProvider = aVarA5;
            a aVarA6 = h5.a.a(ProviderModule_ProvideUploadProviderFactory.create(providerModule, aVarA5));
            this.provideUploadProvider = aVarA6;
            this.provideProviderStoreProvider = h5.a.a(ProviderModule_ProvideProviderStoreFactory.create(providerModule, this.providesHelpCenterProvider, this.provideRequestProvider, aVarA6));
            GuideModule_ProvidesArticleVoteStorageFactory guideModule_ProvidesArticleVoteStorageFactoryCreate = GuideModule_ProvidesArticleVoteStorageFactory.create(guideModule);
            this.providesArticleVoteStorageProvider = guideModule_ProvidesArticleVoteStorageFactoryCreate;
            this.provideSupportModuleProvider = h5.a.a(ProviderModule_ProvideSupportModuleFactory.create(providerModule, this.provideRequestProvider, this.provideUploadProvider, this.providesHelpCenterProvider, this.provideSdkSettingsProvider, this.getRestServiceProvider, this.provideSupportBlipsProvider, this.providesZendeskTrackerProvider, guideModule_ProvidesArticleVoteStorageFactoryCreate));
        }

        private Support injectSupport(Support support) {
            Support_MembersInjector.injectProviderStore(support, (ProviderStore) this.provideProviderStoreProvider.get());
            Support_MembersInjector.injectSupportModule(support, (SupportModule) this.provideSupportModuleProvider.get());
            Support_MembersInjector.injectRequestMigrator(support, this.provideRequestMigratorProvider.get());
            Support_MembersInjector.injectBlipsProvider(support, (SupportBlipsProvider) this.provideSupportBlipsProvider.get());
            Support_MembersInjector.injectActionHandlerRegistry(support, CoreModule_ActionHandlerRegistryFactory.actionHandlerRegistry(this.coreModule));
            Support_MembersInjector.injectRequestProvider(support, (RequestProvider) this.provideRequestProvider.get());
            Support_MembersInjector.injectAuthenticationProvider(support, CoreModule_GetAuthenticationProviderFactory.getAuthenticationProvider(this.coreModule));
            return support;
        }

        @Override // zendesk.support.SupportSdkProvidersComponent
        public Support inject(Support support) {
            return injectSupport(support);
        }

        private SupportSdkProvidersComponentImpl(SupportApplicationModule supportApplicationModule, CoreModule coreModule, ProviderModule providerModule, GuideModule guideModule, StorageModule storageModule) {
            this.supportSdkProvidersComponentImpl = this;
            this.coreModule = coreModule;
            initialize(supportApplicationModule, coreModule, providerModule, guideModule, storageModule);
        }
    }

    private DaggerSupportSdkProvidersComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
