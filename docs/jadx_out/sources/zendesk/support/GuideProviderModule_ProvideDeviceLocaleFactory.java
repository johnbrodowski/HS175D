package zendesk.support;

import h5.b;
import h5.d;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideProviderModule_ProvideDeviceLocaleFactory implements b {
    private final GuideProviderModule module;

    public GuideProviderModule_ProvideDeviceLocaleFactory(GuideProviderModule guideProviderModule) {
        this.module = guideProviderModule;
    }

    public static GuideProviderModule_ProvideDeviceLocaleFactory create(GuideProviderModule guideProviderModule) {
        return new GuideProviderModule_ProvideDeviceLocaleFactory(guideProviderModule);
    }

    public static Locale provideDeviceLocale(GuideProviderModule guideProviderModule) {
        return (Locale) d.f(guideProviderModule.provideDeviceLocale());
    }

    @Override // f6.a
    public Locale get() {
        return provideDeviceLocale(this.module);
    }
}
