package zendesk.support;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportModule_ProvidesRequestProviderFactory implements b {
    private final SupportModule module;

    public SupportModule_ProvidesRequestProviderFactory(SupportModule supportModule) {
        this.module = supportModule;
    }

    public static SupportModule_ProvidesRequestProviderFactory create(SupportModule supportModule) {
        return new SupportModule_ProvidesRequestProviderFactory(supportModule);
    }

    public static RequestProvider providesRequestProvider(SupportModule supportModule) {
        return (RequestProvider) d.f(supportModule.providesRequestProvider());
    }

    @Override // f6.a
    public RequestProvider get() {
        return providesRequestProvider(this.module);
    }
}
