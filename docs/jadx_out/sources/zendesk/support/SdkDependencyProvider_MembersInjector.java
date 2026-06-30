package zendesk.support;

import f5.a;
import java.util.List;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;

/* JADX INFO: loaded from: classes2.dex */
public final class SdkDependencyProvider_MembersInjector implements a {
    private final f6.a actionHandlersProvider;
    private final f6.a registryProvider;

    public SdkDependencyProvider_MembersInjector(f6.a aVar, f6.a aVar2) {
        this.registryProvider = aVar;
        this.actionHandlersProvider = aVar2;
    }

    public static a create(f6.a aVar, f6.a aVar2) {
        return new SdkDependencyProvider_MembersInjector(aVar, aVar2);
    }

    public static void injectActionHandlers(SdkDependencyProvider sdkDependencyProvider, List<ActionHandler> list) {
        sdkDependencyProvider.actionHandlers = list;
    }

    public static void injectRegistry(SdkDependencyProvider sdkDependencyProvider, ActionHandlerRegistry actionHandlerRegistry) {
        sdkDependencyProvider.registry = actionHandlerRegistry;
    }

    public void injectMembers(SdkDependencyProvider sdkDependencyProvider) {
        injectRegistry(sdkDependencyProvider, (ActionHandlerRegistry) this.registryProvider.get());
        injectActionHandlers(sdkDependencyProvider, (List) this.actionHandlersProvider.get());
    }
}
