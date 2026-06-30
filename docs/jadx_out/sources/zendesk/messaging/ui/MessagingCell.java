package zendesk.messaging.ui;

import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import zendesk.messaging.ui.Updatable;

/* JADX INFO: loaded from: classes2.dex */
class MessagingCell<T, V extends View & Updatable<T>> {
    private final String id;
    private final int layoutRes;
    private final T state;
    private final Class<V> viewClassType;

    MessagingCell(@NonNull String str, @NonNull T t7, @LayoutRes int i7, @NonNull Class<V> cls) {
        this.id = str;
        this.state = t7;
        this.layoutRes = i7;
        this.viewClassType = cls;
    }

    boolean areContentsTheSame(@NonNull MessagingCell messagingCell) {
        return getId().equals(messagingCell.getId()) && messagingCell.state.equals(this.state);
    }

    void bind(@NonNull V v7) {
        ((Updatable) v7).update(this.state);
    }

    @NonNull
    String getId() {
        return this.id;
    }

    @LayoutRes
    int getLayoutRes() {
        return this.layoutRes;
    }

    public Class<V> getViewClassType() {
        return this.viewClassType;
    }
}
