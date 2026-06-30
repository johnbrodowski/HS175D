package zendesk.core;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ActionHandler {
    boolean canHandle(@NonNull String str);

    @Nullable
    ActionDescription getActionDescription();

    int getPriority();

    void handle(@Nullable Map<String, Object> map, @NonNull Context context);

    void updateSettings(Map<String, JsonElement> map);
}
