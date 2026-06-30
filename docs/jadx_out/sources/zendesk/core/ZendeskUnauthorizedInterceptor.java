package zendesk.core;

import c5.a;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskUnauthorizedInterceptor implements Interceptor {
    private static final String LOG_TAG = "ZendeskUnauthorizedInterceptor";
    private final IdentityManager identityManager;
    private final SessionStorage sessionStorage;

    ZendeskUnauthorizedInterceptor(SessionStorage sessionStorage, IdentityManager identityManager) {
        this.sessionStorage = sessionStorage;
        this.identityManager = identityManager;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response responseProceed = chain.proceed(chain.request());
        if (!responseProceed.isSuccessful() && 401 == responseProceed.code()) {
            if (UrlHelper.isGuideRequest(chain.request().url().toString()) && (this.identityManager.getIdentity() instanceof AnonymousIdentity)) {
                a.b(LOG_TAG, "Unauthorized guide request", new Object[0]);
            } else {
                onHttpUnauthorized();
            }
        }
        return responseProceed;
    }

    void onHttpUnauthorized() {
        this.sessionStorage.clear();
    }
}
