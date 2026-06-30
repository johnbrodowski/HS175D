package zendesk.core;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule_GetAuthenticationProviderFactory implements b {
    private final CoreModule module;

    public CoreModule_GetAuthenticationProviderFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetAuthenticationProviderFactory create(CoreModule coreModule) {
        return new CoreModule_GetAuthenticationProviderFactory(coreModule);
    }

    public static AuthenticationProvider getAuthenticationProvider(CoreModule coreModule) {
        return (AuthenticationProvider) d.f(coreModule.getAuthenticationProvider());
    }

    @Override // f6.a
    public AuthenticationProvider get() {
        return getAuthenticationProvider(this.module);
    }
}
