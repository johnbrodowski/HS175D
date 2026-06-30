package zendesk.core;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskAuthHeaderInterceptor implements Interceptor {
    private IdentityManager identityManager;

    ZendeskAuthHeaderInterceptor(IdentityManager identityManager) {
        this.identityManager = identityManager;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        Identity identity = this.identityManager.getIdentity();
        String storedAccessTokenAsBearerToken = this.identityManager.getStoredAccessTokenAsBearerToken();
        if (UrlHelper.isGuideRequest(chain.request().url().toString()) && !UrlHelper.isVoteRequest(chain.request().url().toString()) && (identity instanceof AnonymousIdentity)) {
            return chain.proceed(builderNewBuilder.build());
        }
        if (storedAccessTokenAsBearerToken != null) {
            builderNewBuilder.addHeader(Constants.AUTHORIZATION_HEADER, storedAccessTokenAsBearerToken);
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
