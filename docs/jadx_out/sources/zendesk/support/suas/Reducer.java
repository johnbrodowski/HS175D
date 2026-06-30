package zendesk.support.suas;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Reducer<E> {
    @NonNull
    public abstract E getInitialState();

    @NonNull
    public String getStateKey() {
        return State.keyForClass(getInitialState().getClass());
    }

    @Nullable
    public abstract E reduce(@NonNull E e8, @NonNull Action<?> action);
}
