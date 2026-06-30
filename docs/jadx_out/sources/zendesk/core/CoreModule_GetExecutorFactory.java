package zendesk.core;

import h5.b;
import h5.d;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class CoreModule_GetExecutorFactory implements b {
    private final CoreModule module;

    public CoreModule_GetExecutorFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetExecutorFactory create(CoreModule coreModule) {
        return new CoreModule_GetExecutorFactory(coreModule);
    }

    public static Executor getExecutor(CoreModule coreModule) {
        return (Executor) d.f(coreModule.getExecutor());
    }

    @Override // f6.a
    public Executor get() {
        return getExecutor(this.module);
    }
}
