package m4;

import android.location.Location;
import android.util.Log;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import m4.a;
import org.libsdl.app.RemoteIdAppSystemInfo;

/* JADX INFO: loaded from: classes.dex */
public class d extends Thread {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f9044l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static d f9045m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static b f9046n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile boolean f9047o = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DatagramSocket f9052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InetAddress f9053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m4.a f9054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f9055h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.hy.syma.usb.a f9057j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f9048a = {-40, -64, -39};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f9049b = new byte[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f9050c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9051d = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    RemoteIdAppSystemInfo f9056i = new RemoteIdAppSystemInfo();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9058k = 0;

    class a implements a.b {
        a() {
        }

        @Override // m4.a.b
        public void a(n4.d dVar) {
            synchronized (this) {
                try {
                    if (d.f9046n != null) {
                        d.f9046n.a(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // m4.a.b
        public void b(n4.c cVar) {
            synchronized (this) {
                try {
                    if (d.f9046n != null) {
                        d.f9046n.e(cVar.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface b {
        void a(n4.d dVar);

        void b(m4.b bVar);

        void c(String str);

        void d(boolean z7);

        void e(byte[] bArr);
    }

    public class c extends Thread {
        public c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!d.this.f9051d && !isInterrupted()) {
                if (d.this.f9057j.i0() || d.this.i()) {
                    d dVar = d.this;
                    dVar.k(dVar.f9056i.onToByte());
                    d.this.n(100);
                } else {
                    d.this.n(2000);
                }
            }
        }
    }

    private d() {
        if (f9044l) {
            Log.i("UdpRemoteIdThread", "UdpRemoteIdThread CREATE");
        }
        this.f9057j = com.hy.syma.usb.a.e0();
        try {
            this.f9053f = InetAddress.getByName("192.168.100.1");
        } catch (UnknownHostException e8) {
            e8.printStackTrace();
        }
        this.f9054g = new m4.a(new a());
        c cVar = new c();
        this.f9055h = cVar;
        cVar.start();
    }

    public static String e(byte[] bArr) {
        return f(bArr, bArr.length);
    }

    public static String f(byte[] bArr, int i7) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (int i8 = 0; i8 < i7; i8++) {
            String hexString = Integer.toHexString(bArr[i8] & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        int length = stringBuffer.length();
        if (length == 1 || length == 0) {
            return stringBuffer.toString();
        }
        if (length % 2 == 1) {
            length--;
            stringBuffer.insert(length, " ");
        }
        while (length > 0) {
            stringBuffer.insert(length, " ");
            length -= 2;
        }
        return stringBuffer.toString();
    }

    public static synchronized d h() {
        d dVar = f9045m;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        f9045m = dVar2;
        dVar2.start();
        return f9045m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i7) {
        try {
            Thread.sleep(i7);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
    }

    public void g(byte[] bArr) {
        if (f9044l) {
            Log.i("UdpRemoteIdThread", "receive :" + t4.c.c(bArr, 100));
        }
        m4.b bVar = new m4.b(bArr);
        this.f9054g.j("xxx", 0L, bVar.a());
        b bVar2 = f9046n;
        if (bVar2 != null) {
            bVar2.b(bVar);
            f9046n.d(true);
        }
    }

    public synchronized boolean i() {
        try {
            boolean z7 = true;
            if (this.f9050c) {
                return true;
            }
            try {
                DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
                this.f9052e = datagramSocket;
                datagramSocket.setReuseAddress(true);
                this.f9052e.bind(new InetSocketAddress(23333));
                this.f9052e.setSoTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                this.f9052e.setBroadcast(true);
                this.f9052e.setReuseAddress(true);
                this.f9052e.connect(this.f9053f, 23333);
                b bVar = f9046n;
                if (bVar != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("isConnectedSocket:");
                    DatagramSocket datagramSocket2 = this.f9052e;
                    sb.append(datagramSocket2 == null ? "socket=null" : Boolean.valueOf(datagramSocket2.isConnected()));
                    bVar.c(sb.toString());
                }
                if (f9044l) {
                    Log.d("UdpRemoteIdThread", "isConnectedSocket:" + this.f9052e.isConnected());
                }
                DatagramSocket datagramSocket3 = this.f9052e;
                if (datagramSocket3 == null || !datagramSocket3.isConnected()) {
                    z7 = false;
                }
                this.f9050c = z7;
                return z7;
            } catch (SocketException e8) {
                b bVar2 = f9046n;
                if (bVar2 != null) {
                    bVar2.c("isConnectedSocket:" + e8);
                }
                if (f9044l) {
                    Log.e("UdpRemoteIdThread", "isConnectedSocket:" + e8);
                }
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Thread
    public void interrupt() {
        super.interrupt();
        if (this.f9055h.isInterrupted()) {
            return;
        }
        this.f9055h.interrupt();
    }

    public void j(Location location) {
        this.f9056i.setOperatorLatitude(location.getLatitude());
        this.f9056i.setOperatorLongitude(location.getLongitude());
        this.f9056i.setOperatorAltitudeGeo((float) location.getAltitude());
    }

    public void k(byte[] bArr) {
        try {
            c4.b.a().b(this.f9052e, new DatagramPacket(bArr, bArr.length, this.f9053f, 23333));
            if (f9044l) {
                Log.i("UdpRemoteIdThread", "send :" + e(bArr));
            }
        } catch (Exception e8) {
            this.f9052e.close();
            this.f9052e = null;
            this.f9050c = false;
            if (f9044l) {
                Log.e("UdpRemoteIdThread", "send ex:" + e8);
            }
        }
    }

    public void l(int i7) {
        this.f9056i.setAppCMD(i7);
    }

    public void m(b bVar) {
        synchronized (this) {
            try {
                f9046n = bVar;
                if (f9044l) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("setOnLogListener:");
                    sb.append(this.f9058k);
                    sb.append(" ");
                    sb.append(f9046n == null);
                    Log.i("UdpRemoteIdThread", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        while (!this.f9051d) {
            if (i()) {
                byte[] bArr = this.f9049b;
                DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
                while (!isInterrupted()) {
                    try {
                        if (this.f9052e != null) {
                            if (f9044l) {
                                Log.e("UdpRemoteIdThread", "socket!=null");
                            }
                            this.f9052e.receive(datagramPacket);
                            g(datagramPacket.getData());
                            f9047o = true;
                        }
                    } catch (Exception e8) {
                        if (f9044l) {
                            Log.e("UdpRemoteIdThread", "Exception ex:" + e8.toString());
                        }
                        f9047o = false;
                    }
                }
            }
            n(500);
        }
    }
}
