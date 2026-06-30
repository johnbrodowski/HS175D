package zendesk.support.suas;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface StateSelector<E> {
    @Nullable
    E selectData(@NonNull State state);
}
