package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import zendesk.core.Settings;

/* JADX INFO: loaded from: classes2.dex */
public class SettingsPack<E extends Settings> {
    private CoreSettings coreSettings;
    private E settings;

    SettingsPack(@NonNull CoreSettings coreSettings, @Nullable E e8) {
        this.coreSettings = coreSettings;
        this.settings = e8;
    }

    @NonNull
    public CoreSettings getCoreSettings() {
        return this.coreSettings;
    }

    @Nullable
    public E getSettings() {
        return this.settings;
    }
}
