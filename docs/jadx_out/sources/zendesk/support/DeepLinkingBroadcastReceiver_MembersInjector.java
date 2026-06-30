package zendesk.support;

import f5.a;
import zendesk.core.ActionHandlerRegistry;

/* JADX INFO: loaded from: classes2.dex */
public final class DeepLinkingBroadcastReceiver_MembersInjector implements a {
    private final f6.a registryProvider;

    public DeepLinkingBroadcastReceiver_MembersInjector(f6.a aVar) {
        this.registryProvider = aVar;
    }

    public static a create(f6.a aVar) {
        return new DeepLinkingBroadcastReceiver_MembersInjector(aVar);
    }

    public static void injectRegistry(DeepLinkingBroadcastReceiver deepLinkingBroadcastReceiver, ActionHandlerRegistry actionHandlerRegistry) {
        deepLinkingBroadcastReceiver.registry = actionHandlerRegistry;
    }

    public void injectMembers(DeepLinkingBroadcastReceiver deepLinkingBroadcastReceiver) {
        injectRegistry(deepLinkingBroadcastReceiver, (ActionHandlerRegistry) this.registryProvider.get());
    }
}
