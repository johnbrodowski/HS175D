package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.RestServiceProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideProviderModule_ProvidesHelpCenterServiceFactory implements b {
    private final a helpCenterCachingNetworkConfigProvider;
    private final a restServiceProvider;

    public GuideProviderModule_ProvidesHelpCenterServiceFactory(a aVar, a aVar2) {
        this.restServiceProvider = aVar;
        this.helpCenterCachingNetworkConfigProvider = aVar2;
    }

    public static GuideProviderModule_ProvidesHelpCenterServiceFactory create(a aVar, a aVar2) {
        return new GuideProviderModule_ProvidesHelpCenterServiceFactory(aVar, aVar2);
    }

    public static HelpCenterService providesHelpCenterService(RestServiceProvider restServiceProvider, Object obj) {
        return (HelpCenterService) d.f(GuideProviderModule.providesHelpCenterService(restServiceProvider, (HelpCenterCachingNetworkConfig) obj));
    }

    @Override // f6.a
    public HelpCenterService get() {
        return providesHelpCenterService((RestServiceProvider) this.restServiceProvider.get(), this.helpCenterCachingNetworkConfigProvider.get());
    }
}
