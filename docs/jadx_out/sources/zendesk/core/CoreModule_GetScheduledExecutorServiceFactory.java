package zendesk.core;

import h5.b;
import h5.d;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule_GetScheduledExecutorServiceFactory implements b {
    private final CoreModule module;

    public CoreModule_GetScheduledExecutorServiceFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetScheduledExecutorServiceFactory create(CoreModule coreModule) {
        return new CoreModule_GetScheduledExecutorServiceFactory(coreModule);
    }

    public static ScheduledExecutorService getScheduledExecutorService(CoreModule coreModule) {
        return (ScheduledExecutorService) d.f(coreModule.getScheduledExecutorService());
    }

    @Override // f6.a
    public ScheduledExecutorService get() {
        return getScheduledExecutorService(this.module);
    }
}
