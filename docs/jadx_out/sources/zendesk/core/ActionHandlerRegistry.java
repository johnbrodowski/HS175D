package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ActionHandlerRegistry {
    void add(@NonNull ActionHandler actionHandler);

    void clear();

    @Nullable
    ActionHandler handlerByAction(@NonNull String str);

    @NonNull
    List<ActionHandler> handlersByAction(@NonNull String str);

    void remove(@NonNull ActionHandler actionHandler);

    void updateSettings(Map<String, JsonElement> map);
}
