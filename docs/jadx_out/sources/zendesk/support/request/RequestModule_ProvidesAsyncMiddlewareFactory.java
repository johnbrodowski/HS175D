package zendesk.support.request;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesAsyncMiddlewareFactory implements b {

    private static final class InstanceHolder {
        private static final RequestModule_ProvidesAsyncMiddlewareFactory INSTANCE = new RequestModule_ProvidesAsyncMiddlewareFactory();

        private InstanceHolder() {
        }
    }

    public static RequestModule_ProvidesAsyncMiddlewareFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AsyncMiddleware providesAsyncMiddleware() {
        return (AsyncMiddleware) d.f(RequestModule.providesAsyncMiddleware());
    }

    @Override // f6.a
    public AsyncMiddleware get() {
        return providesAsyncMiddleware();
    }
}
