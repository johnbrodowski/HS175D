package zendesk.support;

import com.squareup.picasso.q;
import f6.a;
import h5.d;
import h5.e;
import java.util.List;
import zendesk.core.CoreModule;
import zendesk.core.CoreModule_ActionHandlerRegistryFactory;
import zendesk.core.CoreModule_GetApplicationContextFactory;
import zendesk.core.CoreModule_GetAuthenticationProviderFactory;
import zendesk.core.CoreModule_GetExecutorServiceFactory;
import zendesk.core.CoreModule_GetMemoryCacheFactory;
import zendesk.core.CoreModule_GetSessionStorageFactory;
import zendesk.support.request.RequestActivity;
import zendesk.support.request.RequestActivity_MembersInjector;
import zendesk.support.request.RequestComponent;
import zendesk.support.request.RequestModule;
import zendesk.support.request.RequestModule_ProvidesActionFactoryFactory;
import zendesk.support.request.RequestModule_ProvidesAsyncMiddlewareFactory;
import zendesk.support.request.RequestModule_ProvidesAttachmentDownloaderComponentFactory;
import zendesk.support.request.RequestModule_ProvidesAttachmentDownloaderFactory;
import zendesk.support.request.RequestModule_ProvidesAttachmentToDiskServiceFactory;
import zendesk.support.request.RequestModule_ProvidesBelvedereFactory;
import zendesk.support.request.RequestModule_ProvidesComponentListenerFactory;
import zendesk.support.request.RequestModule_ProvidesConUpdatesComponentFactory;
import zendesk.support.request.RequestModule_ProvidesDiskQueueFactory;
import zendesk.support.request.RequestModule_ProvidesDispatcherFactory;
import zendesk.support.request.RequestModule_ProvidesMessageFactoryFactory;
import zendesk.support.request.RequestModule_ProvidesPersistenceComponentFactory;
import zendesk.support.request.RequestModule_ProvidesReducerFactory;
import zendesk.support.request.RequestModule_ProvidesStoreFactory;
import zendesk.support.request.RequestViewConversationsDisabled;
import zendesk.support.request.RequestViewConversationsDisabled_MembersInjector;
import zendesk.support.request.RequestViewConversationsEnabled;
import zendesk.support.request.RequestViewConversationsEnabled_MembersInjector;
import zendesk.support.requestlist.RequestListActivity;
import zendesk.support.requestlist.RequestListActivity_MembersInjector;
import zendesk.support.requestlist.RequestListComponent;
import zendesk.support.requestlist.RequestListModule;
import zendesk.support.requestlist.RequestListModule_ModelFactory;
import zendesk.support.requestlist.RequestListModule_PresenterFactory;
import zendesk.support.requestlist.RequestListModule_RefreshHandlerFactory;
import zendesk.support.requestlist.RequestListModule_RepositoryFactory;
import zendesk.support.requestlist.RequestListViewModule;
import zendesk.support.requestlist.RequestListViewModule_ViewFactory;
import zendesk.support.suas.Store;

/* JADX INFO: loaded from: classes2.dex */
public final class DaggerSupportSdkComponent {

    public static final class Builder {
        private CoreModule coreModule;
        private SupportModule supportModule;
        private SupportSdkModule supportSdkModule;

        public SupportSdkComponent build() {
            d.a(this.coreModule, CoreModule.class);
            d.a(this.supportModule, SupportModule.class);
            if (this.supportSdkModule == null) {
                this.supportSdkModule = new SupportSdkModule();
            }
            return new SupportSdkComponentImpl(this.coreModule, this.supportModule, this.supportSdkModule);
        }

        public Builder coreModule(CoreModule coreModule) {
            this.coreModule = (CoreModule) d.b(coreModule);
            return this;
        }

        public Builder supportModule(SupportModule supportModule) {
            this.supportModule = (SupportModule) d.b(supportModule);
            return this;
        }

        public Builder supportSdkModule(SupportSdkModule supportSdkModule) {
            this.supportSdkModule = (SupportSdkModule) d.b(supportSdkModule);
            return this;
        }

        private Builder() {
        }
    }

    private static final class RequestComponentImpl implements RequestComponent {
        private a providesActionFactoryProvider;
        private a providesAsyncMiddlewareProvider;
        private a providesAttachmentDownloaderComponentProvider;
        private a providesAttachmentDownloaderProvider;
        private a providesAttachmentToDiskServiceProvider;
        private a providesBelvedereProvider;
        private a providesComponentListenerProvider;
        private a providesConUpdatesComponentProvider;
        private a providesDiskQueueProvider;
        private a providesDispatcherProvider;
        private a providesMessageFactoryProvider;
        private a providesPersistenceComponentProvider;
        private a providesReducerProvider;
        private a providesStoreProvider;
        private final RequestComponentImpl requestComponentImpl;
        private final SupportSdkComponentImpl supportSdkComponentImpl;

        private void initialize(RequestModule requestModule) {
            this.providesReducerProvider = h5.a.a(RequestModule_ProvidesReducerFactory.create());
            a aVarA = h5.a.a(RequestModule_ProvidesAsyncMiddlewareFactory.create());
            this.providesAsyncMiddlewareProvider = aVarA;
            this.providesStoreProvider = h5.a.a(RequestModule_ProvidesStoreFactory.create(this.providesReducerProvider, aVarA));
            this.providesBelvedereProvider = h5.a.a(RequestModule_ProvidesBelvedereFactory.create(this.supportSdkComponentImpl.getApplicationContextProvider));
            this.providesActionFactoryProvider = h5.a.a(RequestModule_ProvidesActionFactoryFactory.create(this.supportSdkComponentImpl.providesRequestProvider, this.supportSdkComponentImpl.providesSettingsProvider, this.supportSdkComponentImpl.providesUploadProvider, this.providesBelvedereProvider, this.supportSdkComponentImpl.supportUiStorageProvider, this.supportSdkComponentImpl.getExecutorServiceProvider, this.supportSdkComponentImpl.mainThreadExecutorProvider, this.supportSdkComponentImpl.getAuthenticationProvider, this.supportSdkComponentImpl.providesBlipsProvider));
            this.providesDiskQueueProvider = h5.a.a(RequestModule_ProvidesDiskQueueFactory.create(this.supportSdkComponentImpl.getExecutorServiceProvider));
            this.providesPersistenceComponentProvider = h5.a.a(RequestModule_ProvidesPersistenceComponentFactory.create(this.supportSdkComponentImpl.supportUiStorageProvider, this.providesDiskQueueProvider, this.supportSdkComponentImpl.getExecutorServiceProvider));
            this.providesDispatcherProvider = h5.a.a(RequestModule_ProvidesDispatcherFactory.create(this.providesStoreProvider));
            a aVarA2 = h5.a.a(RequestModule_ProvidesAttachmentToDiskServiceFactory.create(this.supportSdkComponentImpl.providesOkHttpClientProvider, this.supportSdkComponentImpl.getExecutorServiceProvider));
            this.providesAttachmentToDiskServiceProvider = aVarA2;
            a aVarA3 = h5.a.a(RequestModule_ProvidesAttachmentDownloaderFactory.create(this.providesBelvedereProvider, aVarA2));
            this.providesAttachmentDownloaderProvider = aVarA3;
            this.providesAttachmentDownloaderComponentProvider = h5.a.a(RequestModule_ProvidesAttachmentDownloaderComponentFactory.create(this.providesDispatcherProvider, this.providesActionFactoryProvider, aVarA3));
            a aVarA4 = e.a(RequestModule_ProvidesConUpdatesComponentFactory.create(this.supportSdkComponentImpl.getApplicationContextProvider, this.supportSdkComponentImpl.actionHandlerRegistryProvider, this.supportSdkComponentImpl.requestInfoDataSourceProvider));
            this.providesConUpdatesComponentProvider = aVarA4;
            this.providesComponentListenerProvider = h5.a.a(RequestModule_ProvidesComponentListenerFactory.create(this.providesPersistenceComponentProvider, this.providesAttachmentDownloaderComponentProvider, aVarA4));
            this.providesMessageFactoryProvider = h5.a.a(RequestModule_ProvidesMessageFactoryFactory.create(requestModule, this.supportSdkComponentImpl.getApplicationContextProvider, this.supportSdkComponentImpl.providesPicassoProvider, this.providesActionFactoryProvider, this.providesDispatcherProvider, this.supportSdkComponentImpl.actionHandlerRegistryProvider, this.supportSdkComponentImpl.configurationHelperProvider));
        }

        private RequestActivity injectRequestActivity(RequestActivity requestActivity) {
            RequestActivity_MembersInjector.injectStore(requestActivity, (Store) this.providesStoreProvider.get());
            RequestActivity_MembersInjector.injectAf(requestActivity, this.providesActionFactoryProvider.get());
            RequestActivity_MembersInjector.injectHeadlessComponentListener(requestActivity, this.providesComponentListenerProvider.get());
            RequestActivity_MembersInjector.injectPicasso(requestActivity, (q) this.supportSdkComponentImpl.providesPicassoProvider.get());
            RequestActivity_MembersInjector.injectActionHandlerRegistry(requestActivity, CoreModule_ActionHandlerRegistryFactory.actionHandlerRegistry(this.supportSdkComponentImpl.coreModule));
            return requestActivity;
        }

        private RequestViewConversationsDisabled injectRequestViewConversationsDisabled(RequestViewConversationsDisabled requestViewConversationsDisabled) {
            RequestViewConversationsDisabled_MembersInjector.injectStore(requestViewConversationsDisabled, (Store) this.providesStoreProvider.get());
            RequestViewConversationsDisabled_MembersInjector.injectAf(requestViewConversationsDisabled, this.providesActionFactoryProvider.get());
            RequestViewConversationsDisabled_MembersInjector.injectPicasso(requestViewConversationsDisabled, (q) this.supportSdkComponentImpl.providesPicassoProvider.get());
            return requestViewConversationsDisabled;
        }

        private RequestViewConversationsEnabled injectRequestViewConversationsEnabled(RequestViewConversationsEnabled requestViewConversationsEnabled) {
            RequestViewConversationsEnabled_MembersInjector.injectStore(requestViewConversationsEnabled, (Store) this.providesStoreProvider.get());
            RequestViewConversationsEnabled_MembersInjector.injectAf(requestViewConversationsEnabled, this.providesActionFactoryProvider.get());
            RequestViewConversationsEnabled_MembersInjector.injectCellFactory(requestViewConversationsEnabled, this.providesMessageFactoryProvider.get());
            RequestViewConversationsEnabled_MembersInjector.injectPicasso(requestViewConversationsEnabled, (q) this.supportSdkComponentImpl.providesPicassoProvider.get());
            return requestViewConversationsEnabled;
        }

        @Override // zendesk.support.request.RequestComponent
        public void inject(RequestActivity requestActivity) {
            injectRequestActivity(requestActivity);
        }

        private RequestComponentImpl(SupportSdkComponentImpl supportSdkComponentImpl, RequestModule requestModule) {
            this.requestComponentImpl = this;
            this.supportSdkComponentImpl = supportSdkComponentImpl;
            initialize(requestModule);
        }

        @Override // zendesk.support.request.RequestComponent
        public void inject(RequestViewConversationsEnabled requestViewConversationsEnabled) {
            injectRequestViewConversationsEnabled(requestViewConversationsEnabled);
        }

        @Override // zendesk.support.request.RequestComponent
        public void inject(RequestViewConversationsDisabled requestViewConversationsDisabled) {
            injectRequestViewConversationsDisabled(requestViewConversationsDisabled);
        }
    }

    private static final class RequestListComponentImpl implements RequestListComponent {
        private a modelProvider;
        private a presenterProvider;
        private a refreshHandlerProvider;
        private a repositoryProvider;
        private final RequestListComponentImpl requestListComponentImpl;
        private final SupportSdkComponentImpl supportSdkComponentImpl;
        private a viewProvider;

        private void initialize(RequestListModule requestListModule, RequestListViewModule requestListViewModule) {
            a aVarA = h5.a.a(RequestListModule_RepositoryFactory.create(this.supportSdkComponentImpl.requestInfoDataSourceProvider, this.supportSdkComponentImpl.supportUiStorageProvider, this.supportSdkComponentImpl.providesRequestProvider, this.supportSdkComponentImpl.mainThreadExecutorProvider, this.supportSdkComponentImpl.getExecutorServiceProvider));
            this.repositoryProvider = aVarA;
            a aVarA2 = h5.a.a(RequestListModule_ModelFactory.create(requestListModule, aVarA, this.supportSdkComponentImpl.getMemoryCacheProvider, this.supportSdkComponentImpl.providesBlipsProvider, this.supportSdkComponentImpl.providesSettingsProvider));
            this.modelProvider = aVarA2;
            this.presenterProvider = h5.a.a(RequestListModule_PresenterFactory.create(requestListModule, aVarA2));
            this.viewProvider = h5.a.a(RequestListViewModule_ViewFactory.create(requestListViewModule, this.supportSdkComponentImpl.providesPicassoProvider));
            this.refreshHandlerProvider = h5.a.a(RequestListModule_RefreshHandlerFactory.create(this.presenterProvider));
        }

        private RequestListActivity injectRequestListActivity(RequestListActivity requestListActivity) {
            RequestListActivity_MembersInjector.injectPresenter(requestListActivity, this.presenterProvider.get());
            RequestListActivity_MembersInjector.injectView(requestListActivity, this.viewProvider.get());
            RequestListActivity_MembersInjector.injectModel(requestListActivity, this.modelProvider.get());
            RequestListActivity_MembersInjector.injectActionHandlerRegistry(requestListActivity, CoreModule_ActionHandlerRegistryFactory.actionHandlerRegistry(this.supportSdkComponentImpl.coreModule));
            RequestListActivity_MembersInjector.injectSyncHandler(requestListActivity, this.refreshHandlerProvider.get());
            return requestListActivity;
        }

        @Override // zendesk.support.requestlist.RequestListComponent
        public void inject(RequestListActivity requestListActivity) {
            injectRequestListActivity(requestListActivity);
        }

        private RequestListComponentImpl(SupportSdkComponentImpl supportSdkComponentImpl, RequestListModule requestListModule, RequestListViewModule requestListViewModule) {
            this.requestListComponentImpl = this;
            this.supportSdkComponentImpl = supportSdkComponentImpl;
            initialize(requestListModule, requestListViewModule);
        }
    }

    private static final class SupportSdkComponentImpl implements SupportSdkComponent {
        private a actionHandlerRegistryProvider;
        private a configurationHelperProvider;
        private final CoreModule coreModule;
        private a getApplicationContextProvider;
        private a getAuthenticationProvider;
        private a getExecutorServiceProvider;
        private a getMemoryCacheProvider;
        private a getSessionStorageProvider;
        private a mainThreadExecutorProvider;
        private a okHttp3DownloaderProvider;
        private a providesActionHandlersProvider;
        private a providesBlipsProvider;
        private a providesOkHttpClientProvider;
        private a providesPicassoProvider;
        private a providesProvider;
        private a providesRequestDiskLruCacheProvider;
        private a providesRequestProvider;
        private a providesSettingsProvider;
        private a providesUploadProvider;
        private a requestInfoDataSourceProvider;
        private final SupportSdkComponentImpl supportSdkComponentImpl;
        private a supportUiStorageProvider;

        private void initialize(CoreModule coreModule, SupportModule supportModule, SupportSdkModule supportSdkModule) {
            this.providesActionHandlersProvider = h5.a.a(SupportSdkModule_ProvidesActionHandlersFactory.create(supportSdkModule));
            this.providesRequestProvider = SupportModule_ProvidesRequestProviderFactory.create(supportModule);
            this.providesSettingsProvider = SupportModule_ProvidesSettingsProviderFactory.create(supportModule);
            this.providesUploadProvider = SupportModule_ProvidesUploadProviderFactory.create(supportModule);
            this.getApplicationContextProvider = CoreModule_GetApplicationContextFactory.create(coreModule);
            CoreModule_GetSessionStorageFactory coreModule_GetSessionStorageFactoryCreate = CoreModule_GetSessionStorageFactory.create(coreModule);
            this.getSessionStorageProvider = coreModule_GetSessionStorageFactoryCreate;
            this.providesRequestDiskLruCacheProvider = h5.a.a(SupportSdkModule_ProvidesRequestDiskLruCacheFactory.create(supportSdkModule, coreModule_GetSessionStorageFactoryCreate));
            a aVarA = h5.a.a(SupportSdkModule_ProvidesFactory.create(supportSdkModule));
            this.providesProvider = aVarA;
            this.supportUiStorageProvider = h5.a.a(SupportSdkModule_SupportUiStorageFactory.create(supportSdkModule, this.providesRequestDiskLruCacheProvider, aVarA));
            this.getExecutorServiceProvider = CoreModule_GetExecutorServiceFactory.create(coreModule);
            this.mainThreadExecutorProvider = h5.a.a(SupportSdkModule_MainThreadExecutorFactory.create(supportSdkModule));
            this.getAuthenticationProvider = CoreModule_GetAuthenticationProviderFactory.create(coreModule);
            this.providesBlipsProvider = SupportModule_ProvidesBlipsProviderFactory.create(supportModule);
            this.providesOkHttpClientProvider = SupportModule_ProvidesOkHttpClientFactory.create(supportModule);
            this.actionHandlerRegistryProvider = CoreModule_ActionHandlerRegistryFactory.create(coreModule);
            this.requestInfoDataSourceProvider = SupportSdkModule_RequestInfoDataSourceFactory.create(supportSdkModule, this.supportUiStorageProvider, this.mainThreadExecutorProvider, this.getExecutorServiceProvider);
            a aVarA2 = h5.a.a(SupportSdkModule_OkHttp3DownloaderFactory.create(supportSdkModule, this.providesOkHttpClientProvider));
            this.okHttp3DownloaderProvider = aVarA2;
            this.providesPicassoProvider = h5.a.a(SupportSdkModule_ProvidesPicassoFactory.create(supportSdkModule, this.getApplicationContextProvider, aVarA2, this.getExecutorServiceProvider));
            this.configurationHelperProvider = SupportSdkModule_ConfigurationHelperFactory.create(supportSdkModule);
            this.getMemoryCacheProvider = CoreModule_GetMemoryCacheFactory.create(coreModule);
        }

        private DeepLinkingBroadcastReceiver injectDeepLinkingBroadcastReceiver(DeepLinkingBroadcastReceiver deepLinkingBroadcastReceiver) {
            DeepLinkingBroadcastReceiver_MembersInjector.injectRegistry(deepLinkingBroadcastReceiver, CoreModule_ActionHandlerRegistryFactory.actionHandlerRegistry(this.coreModule));
            return deepLinkingBroadcastReceiver;
        }

        private SdkDependencyProvider injectSdkDependencyProvider(SdkDependencyProvider sdkDependencyProvider) {
            SdkDependencyProvider_MembersInjector.injectRegistry(sdkDependencyProvider, CoreModule_ActionHandlerRegistryFactory.actionHandlerRegistry(this.coreModule));
            SdkDependencyProvider_MembersInjector.injectActionHandlers(sdkDependencyProvider, (List) this.providesActionHandlersProvider.get());
            return sdkDependencyProvider;
        }

        @Override // zendesk.support.SupportSdkComponent
        public void inject(SdkDependencyProvider sdkDependencyProvider) {
            injectSdkDependencyProvider(sdkDependencyProvider);
        }

        @Override // zendesk.support.SupportSdkComponent
        public RequestComponent plus(RequestModule requestModule) {
            d.b(requestModule);
            return new RequestComponentImpl(this.supportSdkComponentImpl, requestModule);
        }

        private SupportSdkComponentImpl(CoreModule coreModule, SupportModule supportModule, SupportSdkModule supportSdkModule) {
            this.supportSdkComponentImpl = this;
            this.coreModule = coreModule;
            initialize(coreModule, supportModule, supportSdkModule);
        }

        @Override // zendesk.support.SupportSdkComponent
        public void inject(DeepLinkingBroadcastReceiver deepLinkingBroadcastReceiver) {
            injectDeepLinkingBroadcastReceiver(deepLinkingBroadcastReceiver);
        }

        @Override // zendesk.support.SupportSdkComponent
        public RequestListComponent plus(RequestListModule requestListModule, RequestListViewModule requestListViewModule) {
            d.b(requestListModule);
            d.b(requestListViewModule);
            return new RequestListComponentImpl(this.supportSdkComponentImpl, requestListModule, requestListViewModule);
        }
    }

    private DaggerSupportSdkComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
