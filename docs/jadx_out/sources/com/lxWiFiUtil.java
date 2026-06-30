package com;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class lxWiFiUtil {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final lxWiFiUtil f6807l = new lxWiFiUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6808a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager f6809b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6810c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6811d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WifiBroadcastReceiver f6812e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6813f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6814g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private NetworkInfo.State f6815h = NetworkInfo.State.UNKNOWN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f6816i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f6817j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f6818k = null;

    public class WifiBroadcastReceiver extends BroadcastReceiver {
        public WifiBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("wifi_state", 0);
                if (lxWiFiUtil.this.f6814g == intExtra) {
                    return;
                }
                lxWiFiUtil.this.f6814g = intExtra;
                if (intExtra == 0) {
                    Log.i("lxWiFiUtil", "正在关闭");
                    return;
                }
                if (intExtra == 1) {
                    Log.i("lxWiFiUtil", "已经关闭");
                    lxWiFiUtil.this.f6809b.setWifiEnabled(true);
                    return;
                }
                if (intExtra == 2) {
                    Log.i("lxWiFiUtil", "正在打开");
                    return;
                }
                if (intExtra != 3) {
                    if (intExtra != 4) {
                        return;
                    }
                    Log.i("lxWiFiUtil", "未知状态");
                    return;
                } else {
                    Log.i("lxWiFiUtil", "已经打开");
                    lxWiFiUtil.this.f6813f = true;
                    lxWiFiUtil.this.v();
                    return;
                }
            }
            if (!"android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
                if (!"android.net.wifi.SCAN_RESULTS".equals(intent.getAction()) || lxWiFiUtil.this.f6818k == null || lxWiFiUtil.this.f6818k.f6827b) {
                    return;
                }
                lxWiFiUtil.this.t();
                return;
            }
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            String strX = lxWiFiUtil.this.x(networkInfo.getDetailedState());
            if (lxWiFiUtil.this.f6815h == networkInfo.getState()) {
                return;
            }
            lxWiFiUtil.this.f6815h = networkInfo.getState();
            Log.i("lxWiFiUtil", "NetworkInfo : " + strX + " " + networkInfo.getState() + "  " + networkInfo.toString());
            int i7 = b.f6824a[networkInfo.getState().ordinal()];
            if (i7 == 2) {
                Log.i("lxWiFiUtil", "wifi 正在连接");
                lxWiFiUtil.this.w(true);
            } else if (i7 == 3) {
                lxWiFiUtil.q(lxWiFiUtil.this.f6808a);
                lxWiFiUtil.this.w(false);
            } else {
                if (i7 != 6) {
                    return;
                }
                Log.i("lxWiFiUtil", "wifi 已 断开连接");
                lxWiFiUtil.this.f6813f = true;
            }
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f6822c;

        a(String str, String str2, String str3) {
            this.f6820a = str;
            this.f6821b = str2;
            this.f6822c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            WifiConfiguration wifiConfiguration;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str2 = "\"" + this.f6820a + "\"";
            str = "\"" + this.f6821b + "\"";
            Log.i("lxWiFiUtil", "开始连接wifi: " + str2);
            wifiConfiguration = new WifiConfiguration();
            wifiConfiguration.SSID = str2;
            String str3 = this.f6822c;
            str3.hashCode();
            switch (str3) {
                case "WEP":
                    wifiConfiguration.wepKeys[0] = str;
                    wifiConfiguration.wepTxKeyIndex = 0;
                    wifiConfiguration.allowedKeyManagement.set(0);
                    wifiConfiguration.allowedGroupCiphers.set(0);
                    break;
                case "WPA":
                    wifiConfiguration.preSharedKey = str;
                    break;
                case "OPEN":
                    wifiConfiguration.allowedKeyManagement.set(0);
                    break;
            }
            WifiManager wifiManager = (WifiManager) lxWiFiUtil.this.f6808a.getApplicationContext().getSystemService("wifi");
            wifiManager.addNetwork(wifiConfiguration);
            Iterator<WifiConfiguration> it = wifiManager.getConfiguredNetworks().iterator();
            while (true) {
                if (it.hasNext()) {
                    WifiConfiguration next = it.next();
                    String str4 = next.SSID;
                    if (str4 != null && str4.equals(str2)) {
                        wifiManager.disconnect();
                        wifiManager.enableNetwork(next.networkId, true);
                        wifiManager.reconnect();
                    }
                }
            }
            Log.d("lxWiFiUtil", "connectWifi: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6825b;

        static {
            int[] iArr = new int[NetworkInfo.DetailedState.values().length];
            f6825b = iArr;
            try {
                iArr[NetworkInfo.DetailedState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.SCANNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.AUTHENTICATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.CONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.SUSPENDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.DISCONNECTING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.DISCONNECTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.BLOCKED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6825b[NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[NetworkInfo.State.values().length];
            f6824a = iArr2;
            try {
                iArr2[NetworkInfo.State.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6824a[NetworkInfo.State.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6824a[NetworkInfo.State.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6824a[NetworkInfo.State.SUSPENDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6824a[NetworkInfo.State.DISCONNECTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f6824a[NetworkInfo.State.DISCONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private lxWiFiUtil() {
    }

    private void A() {
        c cVar = this.f6818k;
        if (cVar != null) {
            cVar.f6826a = false;
            cVar.interrupt();
            this.f6818k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return ContextCompat.checkSelfPermission(this.f6808a, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private int p(String str, String str2, String str3) {
        String strQ = q(this.f6808a);
        if (TextUtils.isEmpty(str) || str.equals(strQ)) {
            return -1;
        }
        w(true);
        new Thread(new a(str, str2, str3)).start();
        return 0;
    }

    public static String q(Context context) {
        String ssid;
        String extraInfo = null;
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1 && (extraInfo = activeNetworkInfo.getExtraInfo()) != null) {
                    extraInfo = extraInfo.replaceAll("\"", "");
                }
            } catch (Exception unused) {
            }
        }
        return (extraInfo != null || (ssid = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getSSID()) == null) ? extraInfo : ssid.replaceAll("\"", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0103, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void t() {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxWiFiUtil.t():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        WifiManager wifiManager = this.f6809b;
        if (wifiManager != null) {
            wifiManager.startScan();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z7) {
        c cVar = this.f6818k;
        if (cVar != null) {
            cVar.f6827b = z7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String x(NetworkInfo.DetailedState detailedState) {
        switch (b.f6825b[detailedState.ordinal()]) {
            case 1:
                return "空闲";
            case 2:
                return "正在扫描";
            case 3:
                return "连接中";
            case 4:
                return "正在身份验证";
            case 5:
                return "获取Ip地址";
            case 6:
                return "已连接";
            case 7:
                return "已暂停";
            case 8:
                return "正在断开连接";
            case 9:
                return "已断开";
            case 10:
                return "失败";
            case 11:
                return "已阻止";
            case 12:
                return "暂时关闭";
            default:
                return null;
        }
    }

    private void y(Context context, boolean z7) {
        Context applicationContext = context.getApplicationContext();
        this.f6808a = applicationContext;
        if (!z7) {
            o();
            A();
            this.f6808a.unregisterReceiver(this.f6812e);
            this.f6809b = null;
            return;
        }
        this.f6809b = (WifiManager) applicationContext.getApplicationContext().getSystemService("wifi");
        this.f6812e = new WifiBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        this.f6808a.registerReceiver(this.f6812e, intentFilter);
        z();
    }

    private void z() {
        A();
        if (this.f6818k == null) {
            c cVar = new c(this, null);
            this.f6818k = cVar;
            cVar.start();
        }
    }

    public void o() {
        f6807l.f6811d = null;
        synchronized (this.f6810c) {
            this.f6810c.clear();
        }
    }

    public void r() {
        y(this.f6808a, false);
    }

    public void s() {
        c cVar = this.f6818k;
        if (cVar != null) {
            cVar.f6827b = false;
        }
    }

    public void u() {
        c cVar = this.f6818k;
        if (cVar != null) {
            cVar.f6827b = true;
        }
    }

    private class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f6828c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f6829d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6830e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f6831f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f6832g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f6833h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String[] f6834i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String[] f6835j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String[] f6836k;

        private c() {
            this.f6826a = true;
            this.f6827b = false;
            this.f6828c = 0L;
            this.f6829d = 0L;
            this.f6830e = -1;
            this.f6831f = 0L;
            this.f6832g = 0L;
            this.f6833h = 0L;
            this.f6834i = new String[]{"断开", "连接中", "已经连接", "校验中", "校验错误", "校验成功", "未定义"};
            this.f6835j = new String[]{"h264", "jpeg", "yuv420", "未知"};
            this.f6836k = new String[]{"未图传", "停止中", "图传中"};
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f6826a) {
                try {
                    Thread.sleep(10L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!this.f6827b && lxWiFiUtil.this.n() && jCurrentTimeMillis - this.f6828c > 1000) {
                        this.f6828c = jCurrentTimeMillis;
                        lxWiFiUtil.this.v();
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }

        /* synthetic */ c(lxWiFiUtil lxwifiutil, a aVar) {
            this();
        }
    }
}
