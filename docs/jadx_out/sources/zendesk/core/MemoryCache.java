package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface MemoryCache {
    void clear();

    boolean contains(@NonNull String str);

    @Nullable
    <T> T get(@NonNull String str);

    @NonNull
    <T> T getOrDefault(@NonNull String str, T t7);

    void put(@NonNull String str, Object obj);

    void remove(@NonNull String str);
}
