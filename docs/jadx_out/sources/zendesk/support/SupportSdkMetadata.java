package zendesk.support;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.os.EnvironmentCompat;
import c5.a;
import e5.d;
import e5.f;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class SupportSdkMetadata {
    private static final int BAD_VALUE = -1;
    private static final long BYTES_MULTIPLIER = 1024;
    private static final String DEVICE_INFO_API_VERSION = "device_api";
    private static final String DEVICE_INFO_BATTERY = "device_battery";
    private static final String DEVICE_INFO_DEVICE_NAME = "device_name";
    private static final String DEVICE_INFO_LOW_MEMORY = "device_low_memory";
    private static final String DEVICE_INFO_MANUFACTURER = "device_manufacturer";
    private static final String DEVICE_INFO_MODEL_TYPE = "device_model";
    private static final String DEVICE_INFO_OS_VERSION = "device_os";
    private static final String DEVICE_INFO_TOTAL_MEMORY = "device_total_memory";
    private static final String DEVICE_INFO_USED_MEMORY = "device_used_memory";
    private static final int EXPECTED_TOKEN_COUNT = 3;
    private static final String LOG_TAG = "SupportSdkMetadata";
    private final ActivityManager activityManager;
    private final Context context;

    SupportSdkMetadata(Context context) {
        this.context = context;
        this.activityManager = (ActivityManager) context.getSystemService("activity");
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

    private String getManufacturer() {
        String str = Build.MANUFACTURER;
        return (EnvironmentCompat.MEDIA_UNKNOWN.equals(str) || f.d(str)) ? "" : str;
    }

    private String getModel() {
        String str = Build.MODEL;
        boolean z7 = true;
        boolean z8 = EnvironmentCompat.MEDIA_UNKNOWN.equals(str) || f.d(str);
        String str2 = Build.DEVICE;
        if (!EnvironmentCompat.MEDIA_UNKNOWN.equals(str2) && !f.d(str2)) {
            z7 = false;
        }
        return (z8 && z7) ? "" : str.equals(str2) ? str : String.format(Locale.US, "%s/%s", str, str2);
    }

    private String getModelDeviceName() {
        return Build.DEVICE;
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

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long getTotalMemoryCompat() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zendesk.support.SupportSdkMetadata.getTotalMemoryCompat():long");
    }

    private long getUsedMemory() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo);
        return getTotalMemory() - memoryInfo.availMem;
    }

    private int getVersionCode() {
        return Build.VERSION.SDK_INT;
    }

    private String getVersionName() {
        return Build.VERSION.RELEASE;
    }

    private boolean isLowMemory() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }

    Map<String, String> getDeviceInfoAsMapForMetaData() {
        HashMap map = new HashMap();
        map.put(DEVICE_INFO_OS_VERSION, getVersionName());
        map.put(DEVICE_INFO_API_VERSION, String.valueOf(getVersionCode()));
        map.put(DEVICE_INFO_MODEL_TYPE, getModel());
        map.put(DEVICE_INFO_DEVICE_NAME, getModelDeviceName());
        map.put(DEVICE_INFO_MANUFACTURER, getManufacturer());
        map.put(DEVICE_INFO_TOTAL_MEMORY, getBytesInMb(getTotalMemory()));
        map.put(DEVICE_INFO_USED_MEMORY, getBytesInMb(getUsedMemory()));
        map.put(DEVICE_INFO_LOW_MEMORY, String.valueOf(isLowMemory()));
        map.put(DEVICE_INFO_BATTERY, String.valueOf(getBatteryLevel()));
        return map;
    }

    String getLocale() {
        return d.d(Locale.getDefault());
    }
}
