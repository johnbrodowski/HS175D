package t4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UUID f10955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f10956b;

    public g(Context context) {
        if (f10955a == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("tobindevice_id.xml", 0);
            String string = sharedPreferences.getString("device_id", null);
            String string2 = sharedPreferences.getString("imei", null);
            if (!TextUtils.isEmpty(string2)) {
                f10956b = string2;
                sharedPreferences.edit().putString("imei", f10956b).commit();
            }
            if (string != null) {
                f10955a = UUID.fromString(string);
                sharedPreferences.edit().putString("device_id", f10955a.toString()).commit();
                return;
            }
            String string3 = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (!TextUtils.isEmpty("") && !TextUtils.isEmpty("")) {
                long j7 = 0;
                f10955a = new UUID(string3.hashCode(), j7 | (j7 << 32));
            } else if (TextUtils.isEmpty(string3) || "9774d56d682e549c".equals(string3) || Build.VERSION.SDK_INT > 26) {
                f10955a = UUID.randomUUID();
            } else {
                f10955a = UUID.nameUUIDFromBytes(string3.getBytes());
            }
            if (!TextUtils.isEmpty("")) {
                f10956b = "";
                sharedPreferences.edit().putString("imei", f10956b).commit();
            }
            sharedPreferences.edit().putString("device_id", f10955a.toString()).commit();
        }
    }

    public UUID a() {
        return f10955a;
    }
}
