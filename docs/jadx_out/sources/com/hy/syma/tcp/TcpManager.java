package com.hy.syma.tcp;

import android.app.Service;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.IBinder;
import android.util.Log;
import com.hy.syma.HyApplication;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.helper.l;
import com.hy.syma.model.g;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import r4.c;

/* JADX INFO: loaded from: classes.dex */
public class TcpManager extends Service implements l.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static int f6144n = 4646;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f6145o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f6146p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static SocketAddress f6147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f6148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static WifiManager f6149s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f6150a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Socket f6152c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f6154e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f6158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SettingHelper f6159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b4.a f6160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f6161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.hy.syma.usb.a f6162m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6151b = "192.168.100.120";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6153d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BufferedWriter f6155f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f6156g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f6157h = null;

    private class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6163a;

        public void a(boolean z7) {
            this.f6163a = z7;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.f6163a) {
                if (!TcpManager.this.f6162m.C() && TcpManager.this.k()) {
                    this.f6163a = true;
                    return;
                } else {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                }
            }
        }

        private a() {
        }
    }

    class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6165a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f6166b = new byte[1024];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DataInputStream f6167c;

        public b(InputStream inputStream) {
            this.f6167c = null;
            this.f6167c = new DataInputStream(inputStream);
        }

        public void a(boolean z7) {
            this.f6165a = z7;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.f6165a) {
                try {
                    if (TcpManager.this.f6152c != null && !TcpManager.this.f6152c.isInputShutdown()) {
                        if (TcpManager.f6145o) {
                            Log.w("TcpManager", "dataInputStream readBoolean:");
                        }
                        int i7 = this.f6167c.read(this.f6166b);
                        if (i7 != -1 && TcpManager.f6145o) {
                            Log.w("TcpManager", "dataInputStream readBoolean:" + i7);
                        }
                        if (i7 > 0) {
                            byte[] bArr = new byte[i7];
                            System.arraycopy(this.f6166b, 0, bArr, 0, i7);
                            r4.a.a(TcpManager.this.f6150a, bArr, i7);
                        } else {
                            this.f6165a = false;
                            TcpManager.this.i(true);
                            if (TcpManager.f6145o) {
                                Log.w("TcpManager", "dataInputStream Thread:" + i7);
                            }
                        }
                    }
                    return;
                } catch (IOException e8) {
                    e8.printStackTrace();
                    this.f6165a = true;
                    if (TcpManager.f6145o) {
                        Log.w("TcpManager", "ReceiveThread e.printStackTrace()");
                    }
                    TcpManager.this.i(true);
                    return;
                }
            }
            if (TcpManager.f6145o) {
                Log.w("TcpManager", "ReceiveThread edn:");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean k() {
        try {
            if (f6145o) {
                Log.i("TcpManager", "isConnectSocket:  " + this.f6153d);
            }
            if (!this.f6153d && HyApplication.f3366k == 0) {
                try {
                    if (!this.f6162m.C()) {
                        NetworkInfo networkInfoJ = this.f6161l.j();
                        if (networkInfoJ == null) {
                            if (f6145o) {
                                Log.i("TcpManager", "isConnectSocket: networkInfo null");
                            }
                            this.f6150a.d(new g(t3.c.MAX.ordinal()));
                            return false;
                        }
                        if (networkInfoJ.getState() != NetworkInfo.State.CONNECTED) {
                            if (f6145o) {
                                Log.i("TcpManager", "isConnectSocket: networkInfo.getState() CONNECTED");
                            }
                            this.f6150a.d(new g(t3.c.MAX.ordinal()));
                            return false;
                        }
                    }
                    Socket socket = this.f6152c;
                    if (socket != null && socket.isClosed()) {
                        i(false);
                    }
                    Socket socket2 = new Socket();
                    this.f6152c = socket2;
                    socket2.setTcpNoDelay(true);
                    f6148r = f6146p ? this.f6151b : "192.168.100.1";
                    if (this.f6161l.l() != null) {
                        if (f6145o) {
                            Log.i("TcpManager", "socketServerAddress:" + f6148r + " " + this.f6161l.l().getSSID());
                        }
                    } else if (f6145o) {
                        Log.w("TcpManager", "socketServerAddress:" + f6148r + "  wifiHelper.getWifiInfo()=null");
                    }
                    f6147q = new InetSocketAddress(f6148r, f6144n);
                    Socket socket3 = this.f6152c;
                    if (socket3 == null || socket3.isConnected()) {
                        i(false);
                        return false;
                    }
                    this.f6152c.connect(f6147q, 2000);
                    this.f6156g = this.f6152c.getOutputStream();
                    this.f6157h = this.f6152c.getInputStream();
                    this.f6155f = new BufferedWriter(new OutputStreamWriter(this.f6156g));
                    if (f6145o) {
                        Log.i("TcpManager", "isConnectSocket sendTCP Socket:" + this.f6152c.toString() + " " + this.f6152c.isConnected());
                    }
                    this.f6153d = true;
                    if (this.f6154e == null) {
                        b bVar = new b(this.f6157h);
                        this.f6154e = bVar;
                        bVar.start();
                    }
                } catch (IOException e8) {
                    if (f6145o) {
                        Log.w("TcpManager", "isConnectSocket e:" + e8.toString());
                    }
                    i(false);
                    return false;
                }
            }
            return this.f6153d;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.hy.syma.helper.l.e
    public void a(int i7) {
        if (i7 != 1) {
            return;
        }
        i(true);
    }

    @Override // com.hy.syma.helper.l.e
    public void b(NetworkInfo networkInfo) {
        if (f6145o) {
            Log.i("TcpManager", "onNetworkStateChangeAction:  " + networkInfo.getState());
        }
    }

    @Override // com.hy.syma.helper.l.e
    public void c() {
    }

    public synchronized void i(boolean z7) {
        try {
            if (f6145o) {
                Log.d("TcpManager", "\tcloseSocket:" + z7);
            }
            if (this.f6150a != null && !this.f6162m.C()) {
                this.f6159j.O0(null);
                this.f6150a.d(new g(t3.c.MAX.ordinal()));
            }
            if (this.f6152c != null) {
                try {
                    this.f6153d = false;
                    if (f6145o) {
                        Log.d("TcpManager", "socket.closeSocket()");
                    }
                    BufferedWriter bufferedWriter = this.f6155f;
                    if (bufferedWriter != null) {
                        bufferedWriter.close();
                        this.f6155f = null;
                    }
                    this.f6152c.close();
                    this.f6152c = null;
                } catch (IOException e8) {
                    if (f6145o) {
                        Log.d("TcpManager", "closeSocket e" + e8.toString());
                    }
                }
            }
            b bVar = this.f6154e;
            if (bVar != null) {
                bVar.a(true);
                this.f6154e = null;
            }
            if (z7) {
                a aVar = this.f6158i;
                if (aVar != null) {
                    aVar.a(true);
                    this.f6158i = null;
                }
                a aVar2 = new a();
                this.f6158i = aVar2;
                aVar2.start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean j() {
        return this.f6153d;
    }

    public boolean l(String str) {
        if (k()) {
            try {
                if (f6145o) {
                    Log.d("TcpManager", "BufferedWriter: ");
                }
                String str2 = str.replace("\n", " ") + "\n";
                Log.i("TcpManager", "send content:" + str2);
                this.f6155f.write(str2);
                this.f6155f.flush();
            } catch (IOException e8) {
                if (f6145o) {
                    Log.e("TcpManager", "connet fail:" + e8.toString());
                }
                i(true);
                return false;
            }
        }
        if (f6145o) {
            Log.d("TcpManager", "sendTCP end ");
        }
        return this.f6153d;
    }

    public boolean m(byte[] bArr) {
        if (this.f6153d) {
            try {
                if (f6145o) {
                    Log.d("TcpManager", "BufferedWriter: " + t4.c.c(bArr, 50));
                }
                this.f6156g.write(bArr);
                this.f6156g.flush();
            } catch (IOException e8) {
                e8.printStackTrace();
                if (f6145o) {
                    Log.e("TcpManager", "send fail:" + e8.toString());
                }
                i(true);
                return false;
            }
        }
        if (f6145o) {
            Log.d("TcpManager", "sendTCP end ");
        }
        return this.f6153d;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (f6145o) {
            Log.v("TcpManager", "onCreate  ");
        }
        SettingHelper.O(this);
        this.f6160k = b4.a.n();
        c cVarA = c.a(this);
        this.f6150a = cVarA;
        cVarA.l(this);
        l lVarH = l.h(getApplicationContext());
        this.f6161l = lVarH;
        lVarH.o(this);
        this.f6162m = com.hy.syma.usb.a.e0();
        f6149s = (WifiManager) getSystemService("wifi");
        this.f6159j = SettingHelper.O(this);
        a aVar = new a();
        this.f6158i = aVar;
        aVar.start();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f6161l.q(this);
        i(false);
        a aVar = this.f6158i;
        if (aVar != null) {
            aVar.a(true);
            this.f6158i = null;
        }
    }
}
