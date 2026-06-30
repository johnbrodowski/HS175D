package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d5.f;

/* JADX INFO: loaded from: classes2.dex */
public interface SettingsProvider {
    void getCoreSettings(@Nullable f fVar);

    <E extends Settings> void getSettingsForSdk(@NonNull String str, @NonNull Class<E> cls, @Nullable f fVar);
}
