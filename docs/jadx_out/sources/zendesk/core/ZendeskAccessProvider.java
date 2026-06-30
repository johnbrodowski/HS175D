package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.a;
import e5.f;
import java.io.IOException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskAccessProvider implements AccessProvider {
    private static final String LOG_TAG = "ZendeskAccessProvider";
    private final AccessService accessService;
    private final IdentityManager identityManager;

    ZendeskAccessProvider(@NonNull IdentityManager identityManager, @NonNull AccessService accessService) {
        this.identityManager = identityManager;
        this.accessService = accessService;
    }

    @Override // zendesk.core.AccessProvider
    public Response<AuthenticationResponse> getAuthTokenViaAnonymous(@NonNull AnonymousIdentity anonymousIdentity) {
        a.b(LOG_TAG, "Requesting an access token for anonymous identity.", new Object[0]);
        try {
            return this.accessService.getAuthTokenForAnonymous(new AuthenticationRequestWrapper(new ApiAnonymousIdentity(anonymousIdentity, this.identityManager.getSdkGuid()))).execute();
        } catch (IOException e8) {
            a.d(LOG_TAG, e8.getMessage(), e8, new Object[0]);
            return null;
        }
    }

    @Override // zendesk.core.AccessProvider
    @Nullable
    public Response<AuthenticationResponse> getAuthTokenViaJwt(@NonNull JwtIdentity jwtIdentity) {
        a.b(LOG_TAG, "Requesting an access token for jwt identity.", new Object[0]);
        if (f.d(jwtIdentity.getJwtUserIdentifier())) {
            a.e(LOG_TAG, AccessProvider.NO_JWT_ERROR_MESSAGE, new Object[0]);
            return null;
        }
        try {
            return this.accessService.getAuthTokenForJwt(new AuthenticationRequestWrapper(jwtIdentity)).execute();
        } catch (IOException e8) {
            a.d(LOG_TAG, e8.getMessage(), e8, new Object[0]);
            return null;
        }
    }
}
