package zendesk.core;

import androidx.annotation.NonNull;
import com.google.gson.JsonElement;
import e5.f;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskSettingsStorage implements SettingsStorage {
    private static final String LAST_UPDATE = "last_settings_update";
    private static final String RAWSETTTINGS_KEYSET = "rawsettings_keyset";
    private final BaseStorage settingsStorage;

    ZendeskSettingsStorage(BaseStorage baseStorage) {
        this.settingsStorage = baseStorage;
    }

    @Override // zendesk.core.SettingsStorage
    public boolean areSettingsUpToDate(long j7, @NonNull TimeUnit timeUnit) {
        Long l7;
        synchronized (this.settingsStorage) {
            l7 = (Long) this.settingsStorage.get(LAST_UPDATE, Long.class);
        }
        if (l7 == null || l7.longValue() == -1) {
            return false;
        }
        return System.currentTimeMillis() - l7.longValue() < TimeUnit.MILLISECONDS.convert(j7, timeUnit);
    }

    @Override // zendesk.core.SettingsStorage
    public void clear() {
        synchronized (this.settingsStorage) {
            this.settingsStorage.clear();
        }
    }

    @Override // zendesk.core.SettingsStorage
    public Map<String, JsonElement> getRawSettings() {
        HashMap map;
        synchronized (this.settingsStorage) {
            try {
                map = new HashMap();
                Set<String> set = (Set) this.settingsStorage.get(RAWSETTTINGS_KEYSET, Set.class);
                if (set != null) {
                    for (String str : set) {
                        if (str != null) {
                            map.put(str, (JsonElement) this.settingsStorage.get(str, JsonElement.class));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Override // zendesk.core.SettingsStorage
    public <E> E getSettings(@NonNull String str, @NonNull Class<E> cls) {
        E e8;
        synchronized (this.settingsStorage) {
            e8 = (E) this.settingsStorage.get(str, cls);
        }
        return e8;
    }

    @Override // zendesk.core.SettingsStorage
    public boolean hasStoredSettings() {
        boolean zB;
        synchronized (this.settingsStorage) {
            zB = f.b(this.settingsStorage.get(LAST_UPDATE));
        }
        return zB;
    }

    @Override // zendesk.core.SettingsStorage
    public void storeRawSettings(@NonNull Map<String, JsonElement> map) {
        synchronized (this.settingsStorage) {
            try {
                this.settingsStorage.put(LAST_UPDATE, Long.valueOf(System.currentTimeMillis()));
                for (Map.Entry<String, JsonElement> entry : map.entrySet()) {
                    this.settingsStorage.put(entry.getKey(), entry.getValue());
                }
                this.settingsStorage.put(RAWSETTTINGS_KEYSET, map.keySet());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
