package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
interface Serializer {
    @Nullable
    <E> E deserialize(@Nullable Object obj, @NonNull Class<E> cls);

    @Nullable
    String serialize(@Nullable Object obj);
}
