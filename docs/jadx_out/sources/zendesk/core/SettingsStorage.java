package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
interface SettingsStorage {
    boolean areSettingsUpToDate(long j7, @NonNull TimeUnit timeUnit);

    void clear();

    Map<String, JsonElement> getRawSettings();

    @Nullable
    <E> E getSettings(@NonNull String str, @NonNull Class<E> cls);

    boolean hasStoredSettings();

    void storeRawSettings(@NonNull Map<String, JsonElement> map);
}
