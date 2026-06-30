package zendesk.support;

import h5.b;
import h5.d;
import java.util.List;
import zendesk.core.ActionHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportSdkModule_ProvidesActionHandlersFactory implements b {
    private final SupportSdkModule module;

    public SupportSdkModule_ProvidesActionHandlersFactory(SupportSdkModule supportSdkModule) {
        this.module = supportSdkModule;
    }

    public static SupportSdkModule_ProvidesActionHandlersFactory create(SupportSdkModule supportSdkModule) {
        return new SupportSdkModule_ProvidesActionHandlersFactory(supportSdkModule);
    }

    public static List<ActionHandler> providesActionHandlers(SupportSdkModule supportSdkModule) {
        return (List) d.f(supportSdkModule.providesActionHandlers());
    }

    @Override // f6.a
    public List<ActionHandler> get() {
        return providesActionHandlers(this.module);
    }
}
