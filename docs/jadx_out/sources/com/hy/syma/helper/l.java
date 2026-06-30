package com.hy.syma.helper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Parcelable;
import android.util.Log;
import com.hy.syma.HyApplication;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static l f5865k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5866a = "WifiHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager f5867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WifiInfo f5868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f5869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f5870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IntentFilter f5871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f5872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ConnectivityManager f5873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f5874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Handler f5875j;

    class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: com.hy.syma.helper.l$a$a, reason: collision with other inner class name */
        class RunnableC0045a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Network f5877a;

            RunnableC0045a(Network network) {
                this.f5877a = network;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.hy.syma.usb.a.e0().B()) {
                    return;
                }
                Log.i("WifiHelper", "bindProcessToNetwork ret:" + l.this.f5873h.bindProcessToNetwork(this.f5877a));
                b4.a.n().r();
            }
        }

        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Log.i("WifiHelper", "onAvailable " + network.toString());
            l.this.f5875j.post(new RunnableC0045a(network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i7) {
            super.onLosing(network, i7);
            Log.i("WifiHelper", "onLosing");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            Log.i("WifiHelper", "onLost");
            l.this.f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            Log.i("WifiHelper", "onUnavailable");
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            return true;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("WifiHelper", "clean bindProcessToNetwork ret:" + l.this.f5873h.bindProcessToNetwork(null));
            b4.a.n().r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Parcelable parcelableExtra;
            if ("android.net.wifi.SCAN_RESULTS".equals(intent.getAction())) {
                l lVar = l.this;
                lVar.f5869d = lVar.f5867b.getScanResults();
                for (int i7 = 0; i7 < l.this.f5872g.size(); i7++) {
                    ((e) l.this.f5872g.get(i7)).c();
                }
            }
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("wifi_state", 0);
                for (int i8 = 0; i8 < l.this.f5872g.size(); i8++) {
                    ((e) l.this.f5872g.get(i8)).a(intExtra);
                }
            }
            if (!"android.net.wifi.STATE_CHANGE".equals(intent.getAction()) || (parcelableExtra = intent.getParcelableExtra("networkInfo")) == null) {
                return;
            }
            NetworkInfo networkInfo = (NetworkInfo) parcelableExtra;
            l lVar2 = l.this;
            lVar2.f5868c = lVar2.f5867b.getConnectionInfo();
            String strG = l.this.g();
            Log.i("WifiHelper", "networkInfo：" + networkInfo + "; ssid:" + strG);
            if (strG.contains("HolyStoneEIS")) {
                HyApplication.f3367l = true;
            }
            if ("CONNECTED".equals(networkInfo.getState().toString())) {
                l.this.p(context);
            }
            for (int i9 = 0; i9 < l.this.f5872g.size(); i9++) {
                ((e) l.this.f5872g.get(i9)).b(networkInfo);
            }
        }
    }

    public interface e {
        void a(int i7);

        void b(NetworkInfo networkInfo);

        void c();
    }

    public l(Context context) {
        this.f5867b = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f5873h = (ConnectivityManager) context.getSystemService("connectivity");
        this.f5868c = this.f5867b.getConnectionInfo();
        IntentFilter intentFilter = new IntentFilter();
        this.f5871f = intentFilter;
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        this.f5871f.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        this.f5871f.addAction("android.net.wifi.STATE_CHANGE");
        this.f5870e = new d();
        this.f5872g = new ArrayList();
        n();
    }

    public static synchronized l h(Context context) {
        try {
            if (f5865k == null) {
                f5865k = new l(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5865k;
    }

    public static String k(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return null;
        }
        String extraInfo = activeNetworkInfo.getExtraInfo();
        return (extraInfo == null || extraInfo.length() <= 0) ? activeNetworkInfo.getTypeName() : extraInfo;
    }

    private void n() {
        HandlerThread handlerThread = new HandlerThread("WifiHelper.handlerThread");
        handlerThread.start();
        this.f5875j = new Handler(handlerThread.getLooper(), new b());
    }

    public void f() {
        this.f5875j.post(new c());
    }

    public String g() {
        WifiInfo wifiInfo = this.f5868c;
        if (wifiInfo == null) {
            return "";
        }
        String ssid = wifiInfo.getSSID();
        return (ssid.startsWith("\"") && ssid.endsWith("\"")) ? ssid.substring(1, ssid.length() - 1) : ssid;
    }

    public IntentFilter i() {
        return this.f5871f;
    }

    public NetworkInfo j() {
        return this.f5873h.getActiveNetworkInfo();
    }

    public WifiInfo l() {
        return this.f5867b.getConnectionInfo();
    }

    public d m() {
        return this.f5870e;
    }

    public void o(e eVar) {
        this.f5872g.add(eVar);
    }

    public void p(Context context) {
        Log.i("WifiHelper", "requestNetwork " + k(context));
        for (Network network : this.f5873h.getAllNetworks()) {
            Log.i("WifiHelper", "networks item" + network + " " + this.f5873h.getNetworkCapabilities(network));
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1);
        NetworkRequest networkRequestBuild = builder.build();
        r();
        a aVar = new a();
        this.f5874i = aVar;
        this.f5873h.requestNetwork(networkRequestBuild, aVar);
    }

    public void q(e eVar) {
        this.f5872g.remove(eVar);
    }

    public void r() {
        Log.i("WifiHelper", "unregisterNetwork ");
        if (this.f5874i != null) {
            Log.i("WifiHelper", "clean bindProcessToNetwork ret:" + this.f5873h.bindProcessToNetwork(null));
            this.f5873h.unregisterNetworkCallback(this.f5874i);
        }
    }
}
