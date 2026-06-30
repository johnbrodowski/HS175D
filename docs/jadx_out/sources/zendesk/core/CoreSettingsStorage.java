package zendesk.core;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
interface CoreSettingsStorage {
    @NonNull
    BlipsSettings getBlipsSettings();

    @NonNull
    CoreSettings getCoreSettings();
}
