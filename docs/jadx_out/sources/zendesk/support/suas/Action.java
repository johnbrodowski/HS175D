package zendesk.support.suas;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Action<E> {
    private final String actionType;
    private final E data;

    public Action(@NonNull String str, @Nullable E e8) {
        this.actionType = str;
        this.data = e8;
    }

    @NonNull
    public String getActionType() {
        return this.actionType;
    }

    @Nullable
    public <F> F getData(@NonNull Class<F> cls) {
        if (cls.isInstance(this.data)) {
            return cls.cast(this.data);
        }
        return null;
    }

    @Nullable
    public E getRawData() {
        return this.data;
    }

    public String toString() {
        return "Action{actionType='" + this.actionType + "', data=" + this.data + '}';
    }

    @Nullable
    public <F> F getData() {
        return this.data;
    }

    public Action(@NonNull String str) {
        this.actionType = str;
        this.data = null;
    }
}
