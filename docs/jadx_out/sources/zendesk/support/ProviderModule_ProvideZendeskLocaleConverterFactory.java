package zendesk.support;

import h5.b;
import h5.d;
import zendesk.core.ZendeskLocaleConverter;

/* JADX INFO: loaded from: classes2.dex */
public final class ProviderModule_ProvideZendeskLocaleConverterFactory implements b {
    private final ProviderModule module;

    public ProviderModule_ProvideZendeskLocaleConverterFactory(ProviderModule providerModule) {
        this.module = providerModule;
    }

    public static ProviderModule_ProvideZendeskLocaleConverterFactory create(ProviderModule providerModule) {
        return new ProviderModule_ProvideZendeskLocaleConverterFactory(providerModule);
    }

    public static ZendeskLocaleConverter provideZendeskLocaleConverter(ProviderModule providerModule) {
        return (ZendeskLocaleConverter) d.f(providerModule.provideZendeskLocaleConverter());
    }

    @Override // f6.a
    public ZendeskLocaleConverter get() {
        return provideZendeskLocaleConverter(this.module);
    }
}
