package zendesk.messaging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public enum EngineListRegistry {
    INSTANCE;

    private final Map<String, List<Engine>> enginesRegistry = new HashMap();

    EngineListRegistry() {
    }

    public String register(@NonNull List<Engine> list) {
        String string = UUID.randomUUID().toString();
        this.enginesRegistry.put(string, list);
        return string;
    }

    @Nullable
    public List<Engine> retrieveEngineList(@NonNull String str) {
        return this.enginesRegistry.remove(str);
    }
}
