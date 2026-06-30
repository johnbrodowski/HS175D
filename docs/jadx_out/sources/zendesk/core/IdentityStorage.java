package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
interface IdentityStorage {
    void clear();

    String getBlipsUuid();

    @Nullable
    Identity getIdentity();

    AccessToken getStoredAccessToken();

    @Nullable
    Long getUserId();

    @NonNull
    String getUuid();

    void storeAccessToken(AccessToken accessToken);

    void storeIdentity(Identity identity);

    void storeSdkGuid(String str);

    void storeUserId(Long l7);

    String updateBlipsUuid();

    String updateSdkGuid();
}
