package zendesk.support;

import e5.f;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
class HelpCenterCachingInterceptor implements Interceptor {
    HelpCenterCachingInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response responseProceed = chain.proceed(chain.request());
        return f.b(responseProceed.headers().get("X-ZD-Cache-Control")) ? responseProceed.newBuilder().header("Cache-Control", responseProceed.header("X-ZD-Cache-Control")).build() : responseProceed;
    }
}
