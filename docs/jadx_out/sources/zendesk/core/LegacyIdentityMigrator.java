package zendesk.core;

import androidx.annotation.Nullable;
import c5.a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import e5.f;
import zendesk.core.AnonymousIdentity;

/* JADX INFO: loaded from: classes2.dex */
class LegacyIdentityMigrator {
    private static final String ANONYMOUS_EMAIL_KEY = "email";
    private static final String ANONYMOUS_NAME_KEY = "name";
    private static final String JWT_TOKEN_KEY = "token";
    private static final String LEGACY_ACCESS_TOKEN_KEY = "access_token";
    private static final String LEGACY_ACCESS_TOKEN_USER_ID_KEY = "user_id";
    private static final String LEGACY_IDENTITY_KEY = "zendesk-identity";
    private static final String LEGACY_IDENTITY_TYPE_KEY = "zendesk-identity-type";
    private static final String LEGACY_PUSH_DEVICE_ID_KEY = "identifier";
    private static final String LEGACY_PUSH_RESPONSE_KEY = "pushRegResponseIdentifier";
    private static final String LEGACY_SDK_GUID_KEY = "uuid";
    private static final String LEGACY_STORED_TOKEN_KEY = "stored_token";
    private static final String LEGACY_USER_ID_KEY = "user_id";
    private static final String LOG_TAG = "LegacyIdentityStorage";
    private IdentityManager identityManager;
    private IdentityStorage identityStorage;
    private SharedPreferencesStorage legacyIdentityStorage;
    private SharedPreferencesStorage legacyPushStorage;
    private PushDeviceIdStorage pushDeviceIdStorage;

    /* JADX INFO: renamed from: zendesk.core.LegacyIdentityMigrator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$core$AuthenticationType;

        static {
            int[] iArr = new int[AuthenticationType.values().length];
            $SwitchMap$zendesk$core$AuthenticationType = iArr;
            try {
                iArr[AuthenticationType.ANONYMOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$core$AuthenticationType[AuthenticationType.JWT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    LegacyIdentityMigrator(SharedPreferencesStorage sharedPreferencesStorage, SharedPreferencesStorage sharedPreferencesStorage2, IdentityStorage identityStorage, IdentityManager identityManager, PushDeviceIdStorage pushDeviceIdStorage) {
        this.legacyIdentityStorage = sharedPreferencesStorage;
        this.legacyPushStorage = sharedPreferencesStorage2;
        this.identityStorage = identityStorage;
        this.identityManager = identityManager;
        this.pushDeviceIdStorage = pushDeviceIdStorage;
    }

    private void clear() {
        this.legacyIdentityStorage.remove(LEGACY_IDENTITY_TYPE_KEY);
        this.legacyIdentityStorage.remove(LEGACY_IDENTITY_KEY);
        this.legacyIdentityStorage.remove(LEGACY_STORED_TOKEN_KEY);
        this.legacyIdentityStorage.remove(LEGACY_SDK_GUID_KEY);
        this.legacyIdentityStorage.remove("user_id");
        this.legacyPushStorage.remove(LEGACY_PUSH_RESPONSE_KEY);
    }

    @Nullable
    private AccessToken getLegacyAccessToken() {
        String str = this.legacyIdentityStorage.get(LEGACY_STORED_TOKEN_KEY);
        if (f.d(str)) {
            return null;
        }
        try {
            JsonElement jsonElement = new JsonParser().parse(str);
            if (jsonElement != null && jsonElement.isJsonObject()) {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                JsonElement jsonElement2 = asJsonObject.get(LEGACY_ACCESS_TOKEN_KEY);
                JsonElement jsonElement3 = asJsonObject.get("user_id");
                if (jsonElement2 != null && jsonElement3 != null) {
                    return new AccessToken(jsonElement2.getAsString(), jsonElement3.getAsString());
                }
            }
            return null;
        } catch (JsonSyntaxException e8) {
            a.j(LOG_TAG, "Unable to read legacy AccessToken.", e8, new Object[0]);
            return null;
        }
    }

    @Nullable
    private Identity getLegacyIdentity() {
        AuthenticationType legacyIdentityType = getLegacyIdentityType();
        if (legacyIdentityType == null) {
            return null;
        }
        int i7 = AnonymousClass1.$SwitchMap$zendesk$core$AuthenticationType[legacyIdentityType.ordinal()];
        if (i7 == 1) {
            return readLegacyAnonymousIdentity();
        }
        if (i7 != 2) {
            return null;
        }
        return readLegacyJwtIdentity();
    }

    @Nullable
    private AuthenticationType getLegacyIdentityType() {
        return AuthenticationType.getAuthType(this.legacyIdentityStorage.get(LEGACY_IDENTITY_TYPE_KEY));
    }

    @Nullable
    private String getLegacyPushId() {
        JsonElement jsonElement;
        String str = this.legacyPushStorage.get(LEGACY_PUSH_RESPONSE_KEY);
        if (f.b(str)) {
            try {
                JsonElement jsonElement2 = new JsonParser().parse(str);
                if (jsonElement2 != null && jsonElement2.isJsonObject() && (jsonElement = jsonElement2.getAsJsonObject().get(LEGACY_PUSH_DEVICE_ID_KEY)) != null) {
                    return jsonElement.getAsString();
                }
            } catch (JsonSyntaxException e8) {
                a.j(LOG_TAG, "Unable to read legacy push device ID.", e8, new Object[0]);
            }
        }
        return null;
    }

    @Nullable
    private String getLegacySdkGuid() {
        return this.legacyIdentityStorage.get(LEGACY_SDK_GUID_KEY);
    }

    private long getLegacyUserId() {
        return this.legacyIdentityStorage.getLong("user_id");
    }

    @Nullable
    private AnonymousIdentity readLegacyAnonymousIdentity() {
        String str = this.legacyIdentityStorage.get(LEGACY_IDENTITY_KEY);
        if (f.d(str)) {
            return null;
        }
        try {
            JsonElement jsonElement = new JsonParser().parse(str);
            if (jsonElement != null && jsonElement.isJsonObject()) {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                AnonymousIdentity.Builder builder = new AnonymousIdentity.Builder();
                JsonElement jsonElement2 = asJsonObject.get("email");
                if (jsonElement2 != null) {
                    builder.withEmailIdentifier(jsonElement2.getAsString());
                }
                JsonElement jsonElement3 = asJsonObject.get(ANONYMOUS_NAME_KEY);
                if (jsonElement3 != null) {
                    builder.withNameIdentifier(jsonElement3.getAsString());
                }
                return (AnonymousIdentity) builder.build();
            }
            return null;
        } catch (JsonSyntaxException e8) {
            a.j(LOG_TAG, "Unable to read legacy AnonymousIdentity.", e8, new Object[0]);
            return null;
        }
    }

    private JwtIdentity readLegacyJwtIdentity() {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String str = this.legacyIdentityStorage.get(LEGACY_IDENTITY_KEY);
        if (f.d(str)) {
            return null;
        }
        try {
            JsonElement jsonElement2 = new JsonParser().parse(str);
            if (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement = asJsonObject.get(JWT_TOKEN_KEY)) == null) {
                return null;
            }
            return new JwtIdentity(jsonElement.getAsString());
        } catch (JsonSyntaxException e8) {
            a.j(LOG_TAG, "Unable to read legacy JwtIdentity.", e8, new Object[0]);
            return null;
        }
    }

    void checkAndMigrateIdentity() {
        Identity legacyIdentity = getLegacyIdentity();
        if (legacyIdentity == null) {
            return;
        }
        this.identityStorage.storeIdentity(legacyIdentity);
        long legacyUserId = getLegacyUserId();
        if (legacyUserId != 0) {
            this.identityStorage.storeUserId(Long.valueOf(legacyUserId));
        }
        AccessToken legacyAccessToken = getLegacyAccessToken();
        if (legacyAccessToken != null) {
            this.identityManager.storeAccessToken(legacyAccessToken);
        }
        if (getLegacyIdentityType() == AuthenticationType.ANONYMOUS) {
            String legacySdkGuid = getLegacySdkGuid();
            if (f.b(legacySdkGuid)) {
                this.identityStorage.storeSdkGuid(legacySdkGuid);
            }
        }
        String legacyPushId = getLegacyPushId();
        if (f.b(legacyPushId)) {
            this.pushDeviceIdStorage.storeRegisteredDeviceId(legacyPushId);
        }
        clear();
    }
}
