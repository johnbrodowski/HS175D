package zendesk.support;

import f5.a;

/* JADX INFO: loaded from: classes2.dex */
public final class Guide_MembersInjector implements a {
    private final f6.a blipsProvider;
    private final f6.a guideModuleProvider;

    public Guide_MembersInjector(f6.a aVar, f6.a aVar2) {
        this.guideModuleProvider = aVar;
        this.blipsProvider = aVar2;
    }

    public static a create(f6.a aVar, f6.a aVar2) {
        return new Guide_MembersInjector(aVar, aVar2);
    }

    public static void injectBlipsProvider(Guide guide, HelpCenterBlipsProvider helpCenterBlipsProvider) {
        guide.blipsProvider = helpCenterBlipsProvider;
    }

    public static void injectGuideModule(Guide guide, GuideModule guideModule) {
        guide.guideModule = guideModule;
    }

    public void injectMembers(Guide guide) {
        injectGuideModule(guide, (GuideModule) this.guideModuleProvider.get());
        injectBlipsProvider(guide, (HelpCenterBlipsProvider) this.blipsProvider.get());
    }
}
