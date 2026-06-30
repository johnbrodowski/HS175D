package zendesk.support;

import h5.b;
import h5.d;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportSdkModule_MainThreadExecutorFactory implements b {
    private final SupportSdkModule module;

    public SupportSdkModule_MainThreadExecutorFactory(SupportSdkModule supportSdkModule) {
        this.module = supportSdkModule;
    }

    public static SupportSdkModule_MainThreadExecutorFactory create(SupportSdkModule supportSdkModule) {
        return new SupportSdkModule_MainThreadExecutorFactory(supportSdkModule);
    }

    public static Executor mainThreadExecutor(SupportSdkModule supportSdkModule) {
        return (Executor) d.f(supportSdkModule.mainThreadExecutor());
    }

    @Override // f6.a
    public Executor get() {
        return mainThreadExecutor(this.module);
    }
}
