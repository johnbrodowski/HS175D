package zendesk.messaging;

import android.os.Handler;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingActivityModule_HandlerFactory implements b {

    private static final class InstanceHolder {
        private static final MessagingActivityModule_HandlerFactory INSTANCE = new MessagingActivityModule_HandlerFactory();
    }

    public static MessagingActivityModule_HandlerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Handler handler() {
        return (Handler) d.f(MessagingActivityModule.handler());
    }

    @Override // f6.a
    public Handler get() {
        return handler();
    }
}
