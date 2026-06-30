package zendesk.support.suas;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface Middleware {
    void onAction(@NonNull Action<?> action, @NonNull GetState getState, @NonNull Dispatcher dispatcher, @NonNull Continuation continuation);
}
