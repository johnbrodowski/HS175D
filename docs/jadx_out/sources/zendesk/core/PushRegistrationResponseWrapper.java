package zendesk.core;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
class PushRegistrationResponseWrapper {

    @SerializedName("push_notification_device")
    private PushRegistrationResponse registrationResponse;

    PushRegistrationResponseWrapper() {
    }

    @Nullable
    PushRegistrationResponse getRegistrationResponse() {
        return this.registrationResponse;
    }
}
