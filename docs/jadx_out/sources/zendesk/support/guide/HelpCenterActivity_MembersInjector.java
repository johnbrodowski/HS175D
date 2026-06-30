package zendesk.support.guide;

import e7.b;
import f5.a;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.NetworkInfoProvider;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpCenterSettingsProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class HelpCenterActivity_MembersInjector implements a {
    private final f6.a actionHandlerRegistryProvider;
    private final f6.a configurationHelperProvider;
    private final f6.a helpCenterProvider;
    private final f6.a networkInfoProvider;
    private final f6.a settingsProvider;

    public HelpCenterActivity_MembersInjector(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4, f6.a aVar5) {
        this.helpCenterProvider = aVar;
        this.settingsProvider = aVar2;
        this.networkInfoProvider = aVar3;
        this.actionHandlerRegistryProvider = aVar4;
        this.configurationHelperProvider = aVar5;
    }

    public static a create(f6.a aVar, f6.a aVar2, f6.a aVar3, f6.a aVar4, f6.a aVar5) {
        return new HelpCenterActivity_MembersInjector(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static void injectActionHandlerRegistry(HelpCenterActivity helpCenterActivity, ActionHandlerRegistry actionHandlerRegistry) {
        helpCenterActivity.actionHandlerRegistry = actionHandlerRegistry;
    }

    public static void injectConfigurationHelper(HelpCenterActivity helpCenterActivity, b bVar) {
        helpCenterActivity.configurationHelper = bVar;
    }

    public static void injectHelpCenterProvider(HelpCenterActivity helpCenterActivity, HelpCenterProvider helpCenterProvider) {
        helpCenterActivity.helpCenterProvider = helpCenterProvider;
    }

    public static void injectNetworkInfoProvider(HelpCenterActivity helpCenterActivity, NetworkInfoProvider networkInfoProvider) {
        helpCenterActivity.networkInfoProvider = networkInfoProvider;
    }

    public static void injectSettingsProvider(HelpCenterActivity helpCenterActivity, HelpCenterSettingsProvider helpCenterSettingsProvider) {
        helpCenterActivity.settingsProvider = helpCenterSettingsProvider;
    }

    public void injectMembers(HelpCenterActivity helpCenterActivity) {
        injectHelpCenterProvider(helpCenterActivity, (HelpCenterProvider) this.helpCenterProvider.get());
        injectSettingsProvider(helpCenterActivity, (HelpCenterSettingsProvider) this.settingsProvider.get());
        injectNetworkInfoProvider(helpCenterActivity, (NetworkInfoProvider) this.networkInfoProvider.get());
        injectActionHandlerRegistry(helpCenterActivity, (ActionHandlerRegistry) this.actionHandlerRegistryProvider.get());
        injectConfigurationHelper(helpCenterActivity, (b) this.configurationHelperProvider.get());
    }
}
