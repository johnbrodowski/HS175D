package zendesk.core;

import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class ZendeskMachineIdStorage implements MachineIdStorage {
    private static final String MACHINE_ID_KEY = "machine_id_key";
    private final SharedPreferences sharedPreferences;

    public ZendeskMachineIdStorage(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    private String generateMachineId() {
        String string = UUID.randomUUID().toString();
        this.sharedPreferences.edit().putString(MACHINE_ID_KEY, string).apply();
        return string;
    }

    @Override // zendesk.core.MachineIdStorage
    public String getMachineId() {
        String string = this.sharedPreferences.getString(MACHINE_ID_KEY, null);
        return (string == null || string.isEmpty()) ? generateMachineId() : string;
    }
}
