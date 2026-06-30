package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d5.f;

/* JADX INFO: loaded from: classes2.dex */
public interface PushRegistrationProvider {
    boolean isRegisteredForPush();

    void registerWithDeviceIdentifier(@NonNull String str, @Nullable f fVar);

    void registerWithUAChannelId(@NonNull String str, @Nullable f fVar);

    void unregisterDevice(@Nullable f fVar);
}
