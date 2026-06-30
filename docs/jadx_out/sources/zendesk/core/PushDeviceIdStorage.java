package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
interface PushDeviceIdStorage {
    @Nullable
    PushRegistrationRequest getPushRegistrationRequest();

    @Nullable
    String getRegisteredDeviceId();

    boolean hasRegisteredDeviceId();

    void removePushRegistrationRequest();

    void removeRegisteredDeviceId();

    void storePushRegistrationRequest(@NonNull PushRegistrationRequest pushRegistrationRequest);

    void storeRegisteredDeviceId(@NonNull String str);
}
