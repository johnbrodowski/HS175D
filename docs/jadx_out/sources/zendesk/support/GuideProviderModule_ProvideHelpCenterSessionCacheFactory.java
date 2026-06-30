package zendesk.support;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideProviderModule_ProvideHelpCenterSessionCacheFactory implements b {

    private static final class InstanceHolder {
        private static final GuideProviderModule_ProvideHelpCenterSessionCacheFactory INSTANCE = new GuideProviderModule_ProvideHelpCenterSessionCacheFactory();

        private InstanceHolder() {
        }
    }

    public static GuideProviderModule_ProvideHelpCenterSessionCacheFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HelpCenterSessionCache provideHelpCenterSessionCache() {
        return (HelpCenterSessionCache) d.f(GuideProviderModule.provideHelpCenterSessionCache());
    }

    @Override // f6.a
    public HelpCenterSessionCache get() {
        return provideHelpCenterSessionCache();
    }
}
