package zendesk.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.os.EnvironmentCompat;
import c5.a;
import e5.d;
import e5.f;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class DeviceInfo {
    private static final int BAD_VALUE = -1;
    private static final long BYTES_MULTIPLIER = 1024;
    private static final int EXPECTED_TOKEN_COUNT = 3;
    private static final String LOG_TAG = "DeviceInfo";
    private static final String PLATFORM_ANDROID = "Android";
    private final ActivityManager activityManager;
    private final Context context;

    DeviceInfo(Context context) {
        this.context = context;
        this.activityManager = (ActivityManager) context.getSystemService("activity");
    }

    private long getAvailableInternalDiskMemory() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    private int getBatteryLevel() {
        Intent intentRegisterReceiver = this.context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return intentRegisterReceiver.getIntExtra("level", -1);
        }
        return -1;
    }

    private String getBytesInMb(long j7) {
        return String.valueOf(j7 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    public static Locale getCurrentLocale(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    private long getDiskSize() {
        return getTotalInternalDiskSize();
    }

    private String getManufacturer() {
        String str = Build.MANUFACTURER;
        return (EnvironmentCompat.MEDIA_UNKNOWN.equals(str) || f.d(str)) ? "" : str;
    }

    private String getOS() {
        String str = Build.VERSION.RELEASE;
        if (!EnvironmentCompat.MEDIA_UNKNOWN.equals(str)) {
            f.d(str);
        }
        return String.format(Locale.US, "%s/%s", str, Integer.valueOf(Build.VERSION.SDK_INT));
    }

    private long getTotalInternalDiskSize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }

    private long getTotalMemory() {
        a.b(LOG_TAG, "Using getTotalMemoryApi() to determine memory", new Object[0]);
        return getTotalMemoryApi();
    }

    private long getTotalMemoryApi() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private long getUsedDiskSpace() {
        return getDiskSize() - getAvailableInternalDiskMemory();
    }

    private long getUsedMemory() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo);
        return getTotalMemory() - memoryInfo.availMem;
    }

    Map<String, String> getInfo() {
        HashMap map = new HashMap();
        String os = getOS();
        String model = getModel();
        long usedMemory = getUsedMemory();
        long totalMemory = getTotalMemory();
        long diskSize = getDiskSize();
        long usedDiskSpace = getUsedDiskSpace();
        int batteryLevel = getBatteryLevel();
        String locale = getLocale();
        String manufacturer = getManufacturer();
        if (!f.d(os)) {
            map.put("os", os);
        }
        if (!f.d(model)) {
            map.put("model", model);
        }
        if (usedMemory != -1) {
            map.put("memory_used", getBytesInMb(usedMemory));
        }
        if (totalMemory != -1) {
            map.put("memory_total", getBytesInMb(totalMemory));
        }
        if (diskSize != -1) {
            map.put("disk_total", getBytesInMb(diskSize));
        }
        if (usedDiskSpace != -1) {
            map.put("disk_used", getBytesInMb(usedDiskSpace));
        }
        if (batteryLevel != -1) {
            map.put("battery_level", String.valueOf(batteryLevel));
        }
        if (!f.d(locale)) {
            map.put("sys_locale", locale);
        }
        if (!f.d(manufacturer)) {
            map.put("manufacturer", manufacturer);
        }
        map.put("platform", PLATFORM_ANDROID);
        return map;
    }

    String getLocale() {
        return d.d(Locale.getDefault());
    }

    String getModel() {
        String str = Build.MODEL;
        boolean z7 = true;
        boolean z8 = EnvironmentCompat.MEDIA_UNKNOWN.equals(str) || f.d(str);
        String str2 = Build.DEVICE;
        if (!EnvironmentCompat.MEDIA_UNKNOWN.equals(str2) && !f.d(str2)) {
            z7 = false;
        }
        return (z8 && z7) ? "" : str.equals(str2) ? str : String.format(Locale.US, "%s/%s", str, str2);
    }
}
