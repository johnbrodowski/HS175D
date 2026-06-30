package zendesk.core;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
interface IdentityManager {
    String getBlipsUuid();

    @Nullable
    Identity getIdentity();

    String getSdkGuid();

    String getStoredAccessTokenAsBearerToken();

    @Nullable
    Long getUserId();

    boolean identityIsDifferent(Identity identity);

    void storeAccessToken(AccessToken accessToken);

    Identity updateAndPersistIdentity(Identity identity);
}
