package zendesk.support;

import f6.a;
import h5.b;
import h5.d;
import zendesk.core.BlipsProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class ProviderModule_ProvideSupportBlipsProviderFactory implements b {
    private final a blipsProvider;
    private final ProviderModule module;

    public ProviderModule_ProvideSupportBlipsProviderFactory(ProviderModule providerModule, a aVar) {
        this.module = providerModule;
        this.blipsProvider = aVar;
    }

    public static ProviderModule_ProvideSupportBlipsProviderFactory create(ProviderModule providerModule, a aVar) {
        return new ProviderModule_ProvideSupportBlipsProviderFactory(providerModule, aVar);
    }

    public static SupportBlipsProvider provideSupportBlipsProvider(ProviderModule providerModule, BlipsProvider blipsProvider) {
        return (SupportBlipsProvider) d.f(providerModule.provideSupportBlipsProvider(blipsProvider));
    }

    @Override // f6.a
    public SupportBlipsProvider get() {
        return provideSupportBlipsProvider(this.module, (BlipsProvider) this.blipsProvider.get());
    }
}
