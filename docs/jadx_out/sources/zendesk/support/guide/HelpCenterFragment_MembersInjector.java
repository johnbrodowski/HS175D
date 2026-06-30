package zendesk.support.guide;

import f5.a;
import zendesk.core.NetworkInfoProvider;
import zendesk.support.HelpCenterProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class HelpCenterFragment_MembersInjector implements a {
    private final f6.a helpCenterProvider;
    private final f6.a networkInfoProvider;

    public HelpCenterFragment_MembersInjector(f6.a aVar, f6.a aVar2) {
        this.helpCenterProvider = aVar;
        this.networkInfoProvider = aVar2;
    }

    public static a create(f6.a aVar, f6.a aVar2) {
        return new HelpCenterFragment_MembersInjector(aVar, aVar2);
    }

    public static void injectHelpCenterProvider(HelpCenterFragment helpCenterFragment, HelpCenterProvider helpCenterProvider) {
        helpCenterFragment.helpCenterProvider = helpCenterProvider;
    }

    public static void injectNetworkInfoProvider(HelpCenterFragment helpCenterFragment, NetworkInfoProvider networkInfoProvider) {
        helpCenterFragment.networkInfoProvider = networkInfoProvider;
    }

    public void injectMembers(HelpCenterFragment helpCenterFragment) {
        injectHelpCenterProvider(helpCenterFragment, (HelpCenterProvider) this.helpCenterProvider.get());
        injectNetworkInfoProvider(helpCenterFragment, (NetworkInfoProvider) this.networkInfoProvider.get());
    }
}
