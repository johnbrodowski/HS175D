package zendesk.core;

import h5.b;
import h5.d;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule_GetExecutorServiceFactory implements b {
    private final CoreModule module;

    public CoreModule_GetExecutorServiceFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetExecutorServiceFactory create(CoreModule coreModule) {
        return new CoreModule_GetExecutorServiceFactory(coreModule);
    }

    public static ExecutorService getExecutorService(CoreModule coreModule) {
        return (ExecutorService) d.f(coreModule.getExecutorService());
    }

    @Override // f6.a
    public ExecutorService get() {
        return getExecutorService(this.module);
    }
}
