package zendesk.support.guide;

import f5.a;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideSdkDependencyProvider_MembersInjector implements a {
    private final f6.a actionHandlerProvider;
    private final f6.a registryProvider;

    public GuideSdkDependencyProvider_MembersInjector(f6.a aVar, f6.a aVar2) {
        this.registryProvider = aVar;
        this.actionHandlerProvider = aVar2;
    }

    public static a create(f6.a aVar, f6.a aVar2) {
        return new GuideSdkDependencyProvider_MembersInjector(aVar, aVar2);
    }

    public static void injectActionHandler(Object obj, ActionHandler actionHandler) {
        ((GuideSdkDependencyProvider) obj).actionHandler = actionHandler;
    }

    public static void injectRegistry(Object obj, ActionHandlerRegistry actionHandlerRegistry) {
        ((GuideSdkDependencyProvider) obj).registry = actionHandlerRegistry;
    }

    public void injectMembers(GuideSdkDependencyProvider guideSdkDependencyProvider) {
        injectRegistry(guideSdkDependencyProvider, (ActionHandlerRegistry) this.registryProvider.get());
        injectActionHandler(guideSdkDependencyProvider, (ActionHandler) this.actionHandlerProvider.get());
    }
}
