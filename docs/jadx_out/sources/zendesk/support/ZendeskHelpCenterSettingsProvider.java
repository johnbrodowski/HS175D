package zendesk.support;

import androidx.annotation.Nullable;
import c5.a;
import d5.f;
import java.util.Locale;
import zendesk.core.SettingsPack;
import zendesk.core.SettingsProvider;
import zendesk.core.ZendeskLocaleConverter;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskHelpCenterSettingsProvider implements HelpCenterSettingsProvider {
    private static final String HELP_CENTER_KEY = "help_center";
    private static final String LOG_TAG = "HelpCenterSettingsProvider";
    private final Locale deviceLocale;
    private final ZendeskLocaleConverter localeConverter;
    private final SettingsProvider sdkSettingsProvider;

    ZendeskHelpCenterSettingsProvider(SettingsProvider settingsProvider, ZendeskLocaleConverter zendeskLocaleConverter, Locale locale) {
        this.sdkSettingsProvider = settingsProvider;
        this.localeConverter = zendeskLocaleConverter;
        this.deviceLocale = locale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logIfLocaleNotAvailable(HelpCenterSettings helpCenterSettings) {
        if (helpCenterSettings == null || helpCenterSettings.getLocale() == null) {
            return;
        }
        String locale = helpCenterSettings.getLocale();
        String helpCenterLocaleString = this.localeConverter.toHelpCenterLocaleString(this.deviceLocale);
        if (!helpCenterLocaleString.equals(locale)) {
            a.k(LOG_TAG, "No support for %s, Help Center is %s in your application settings", helpCenterLocaleString, Boolean.valueOf(helpCenterSettings.isEnabled()));
        }
    }

    @Override // zendesk.support.HelpCenterSettingsProvider
    public void getSettings(@Nullable final f fVar) {
        this.sdkSettingsProvider.getSettingsForSdk(HELP_CENTER_KEY, HelpCenterSettings.class, new f() { // from class: zendesk.support.ZendeskHelpCenterSettingsProvider.1
            @Override // d5.f
            public void onError(d5.a aVar) {
                if (fVar != null) {
                    a.b(ZendeskHelpCenterSettingsProvider.LOG_TAG, "Returning default Help Center Settings.", new Object[0]);
                    fVar.onSuccess(HelpCenterSettings.defaultSettings());
                }
            }

            @Override // d5.f
            public void onSuccess(SettingsPack<HelpCenterSettings> settingsPack) {
                ZendeskHelpCenterSettingsProvider.this.logIfLocaleNotAvailable((HelpCenterSettings) settingsPack.getSettings());
                a.b(ZendeskHelpCenterSettingsProvider.LOG_TAG, "Successfully retrieved Help Center Settings", new Object[0]);
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.onSuccess((HelpCenterSettings) settingsPack.getSettings());
                }
            }
        });
    }
}
