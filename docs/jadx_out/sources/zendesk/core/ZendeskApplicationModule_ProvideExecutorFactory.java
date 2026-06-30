package zendesk.core;

import h5.b;
import h5.d;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class ZendeskApplicationModule_ProvideExecutorFactory implements b {

    private static final class InstanceHolder {
        private static final ZendeskApplicationModule_ProvideExecutorFactory INSTANCE = new ZendeskApplicationModule_ProvideExecutorFactory();

        private InstanceHolder() {
        }
    }

    public static ZendeskApplicationModule_ProvideExecutorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScheduledExecutorService provideExecutor() {
        return (ScheduledExecutorService) d.f(ZendeskApplicationModule.provideExecutor());
    }

    @Override // f6.a
    public ScheduledExecutorService get() {
        return provideExecutor();
    }
}
