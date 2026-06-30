package zendesk.core;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule_GetRestServiceProviderFactory implements b {
    private final CoreModule module;

    public CoreModule_GetRestServiceProviderFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetRestServiceProviderFactory create(CoreModule coreModule) {
        return new CoreModule_GetRestServiceProviderFactory(coreModule);
    }

    public static RestServiceProvider getRestServiceProvider(CoreModule coreModule) {
        return (RestServiceProvider) d.f(coreModule.getRestServiceProvider());
    }

    @Override // f6.a
    public RestServiceProvider get() {
        return getRestServiceProvider(this.module);
    }
}
