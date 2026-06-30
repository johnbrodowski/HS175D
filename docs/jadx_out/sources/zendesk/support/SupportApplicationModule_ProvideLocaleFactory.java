package zendesk.support;

import h5.b;
import h5.d;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportApplicationModule_ProvideLocaleFactory implements b {
    private final SupportApplicationModule module;

    public SupportApplicationModule_ProvideLocaleFactory(SupportApplicationModule supportApplicationModule) {
        this.module = supportApplicationModule;
    }

    public static SupportApplicationModule_ProvideLocaleFactory create(SupportApplicationModule supportApplicationModule) {
        return new SupportApplicationModule_ProvideLocaleFactory(supportApplicationModule);
    }

    public static Locale provideLocale(SupportApplicationModule supportApplicationModule) {
        return (Locale) d.f(supportApplicationModule.provideLocale());
    }

    @Override // f6.a
    public Locale get() {
        return provideLocale(this.module);
    }
}
