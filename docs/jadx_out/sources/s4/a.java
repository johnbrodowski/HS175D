package s4;

import android.util.Log;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import j4.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class a extends Thread {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f10554n = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f10565k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private DatagramSocket f10567m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f10555a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f10556b = {-40, -64, -39};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f10557c = new byte[102400];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f10558d = "/storage/emulated/0/test640.jpeg";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10559e = "/storage/emulated/0/test_420.yuv";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f10560f = "/storage/emulated/0/testC.jpeg";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10561g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10562h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10563i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10564j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f10566l = null;

    public a(f fVar) {
        if (f10554n) {
            Log.v("UdpThread", "UdpThread ()");
        }
        this.f10565k = fVar;
    }

    public byte[] a(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            if (f10554n) {
                Log.e("UdpThread", "!file.exists()");
            }
            return null;
        }
        long length = file.length();
        if (length > 2147483647L) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        int i7 = (int) length;
        byte[] bArr = new byte[i7];
        int i8 = 0;
        while (i8 < i7) {
            int i9 = fileInputStream.read(bArr, i8, i7 - i8);
            if (i9 < 0) {
                break;
            }
            i8 += i9;
        }
        if (i8 == i7) {
            fileInputStream.close();
            return bArr;
        }
        throw new IOException("Could not completely read file " + file.getName());
    }

    public void b(f fVar) {
        this.f10565k = fVar;
    }

    public void c() {
        this.f10563i = true;
        this.f10564j = true;
        this.f10562h = false;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        f fVar;
        f fVar2;
        super.run();
        while (!this.f10564j) {
            if (this.f10561g) {
                try {
                    byte[] bArr = this.f10566l;
                    if (bArr != null) {
                        SDLActivity.nativeUdpData(bArr, bArr.length);
                        if (!this.f10562h && (fVar = this.f10565k) != null) {
                            this.f10562h = true;
                            fVar.O();
                        }
                    } else {
                        try {
                            this.f10566l = a(this.f10558d);
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    Thread.sleep(33L);
                } catch (InterruptedException e9) {
                    e9.printStackTrace();
                    if (f10554n) {
                        Log.e("UdpThread", "InterruptedException ex:" + e9.toString());
                    }
                    this.f10562h = false;
                }
            } else {
                try {
                    DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
                    this.f10567m = datagramSocket;
                    datagramSocket.setReuseAddress(true);
                    this.f10567m.bind(new InetSocketAddress(1563));
                    InetAddress byName = InetAddress.getByName("192.168.100.1");
                    byte[] bArr2 = this.f10556b;
                    DatagramPacket datagramPacket = new DatagramPacket(bArr2, bArr2.length, byName, 1563);
                    this.f10567m.setSoTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                    this.f10567m.setBroadcast(true);
                    this.f10567m.setReuseAddress(true);
                    this.f10567m.connect(byName, 1563);
                    this.f10567m.send(datagramPacket);
                    if (f10554n) {
                        Log.i("UdpThread", "sendPacket size:" + datagramPacket.getLength() + " socket.getLocalPort():" + this.f10567m.getLocalPort());
                    }
                    byte[] bArr3 = this.f10557c;
                    DatagramPacket datagramPacket2 = new DatagramPacket(bArr3, bArr3.length);
                    while (!this.f10563i) {
                        try {
                            try {
                                if (f10554n) {
                                    Log.e("UdpThread", "receive ");
                                }
                                this.f10567m.receive(datagramPacket2);
                                if (!this.f10562h && (fVar2 = this.f10565k) != null) {
                                    this.f10562h = true;
                                    fVar2.O();
                                }
                                if (f10554n) {
                                    Log.d("UdpThread", "getData size:" + datagramPacket2.getData().length + "  datagramPacket.getLength():" + datagramPacket2.getLength() + " isNotified:" + this.f10562h);
                                }
                                if (this.f10565k != null) {
                                    SDLActivity.nativeUdpData(datagramPacket2.getData(), datagramPacket2.getLength());
                                }
                            } catch (Throwable th) {
                                if (f10554n) {
                                    Log.i("UdpThread", "finally");
                                }
                                DatagramSocket datagramSocket2 = this.f10567m;
                                if (datagramSocket2 != null && datagramSocket2.isConnected()) {
                                    if (f10554n) {
                                        Log.i("UdpThread", "socket.disconnect");
                                    }
                                    this.f10567m.disconnect();
                                }
                                DatagramSocket datagramSocket3 = this.f10567m;
                                if (datagramSocket3 != null && !datagramSocket3.isClosed()) {
                                    if (f10554n) {
                                        Log.i("UdpThread", "socket.close()");
                                    }
                                    this.f10567m.close();
                                }
                                this.f10567m = null;
                                throw th;
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            if (f10554n) {
                                Log.e("UdpThread", "Exception ex:" + e10.toString());
                            }
                            this.f10562h = false;
                            if (f10554n) {
                                Log.i("UdpThread", "finally");
                            }
                            DatagramSocket datagramSocket4 = this.f10567m;
                            if (datagramSocket4 != null && datagramSocket4.isConnected()) {
                                if (f10554n) {
                                    Log.i("UdpThread", "socket.disconnect");
                                }
                                this.f10567m.disconnect();
                            }
                            DatagramSocket datagramSocket5 = this.f10567m;
                            if (datagramSocket5 != null && !datagramSocket5.isClosed()) {
                                if (f10554n) {
                                    Log.i("UdpThread", "socket.close()");
                                }
                                this.f10567m.close();
                            }
                        }
                    }
                    if (f10554n) {
                        Log.i("UdpThread", "finally");
                    }
                    DatagramSocket datagramSocket6 = this.f10567m;
                    if (datagramSocket6 != null && datagramSocket6.isConnected()) {
                        if (f10554n) {
                            Log.i("UdpThread", "socket.disconnect");
                        }
                        this.f10567m.disconnect();
                    }
                    DatagramSocket datagramSocket7 = this.f10567m;
                    if (datagramSocket7 != null && !datagramSocket7.isClosed()) {
                        if (f10554n) {
                            Log.i("UdpThread", "socket.close()");
                        }
                        this.f10567m.close();
                    }
                    this.f10567m = null;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (f10554n) {
                        Log.e("UdpThread", "Exception e:" + e11.toString());
                    }
                }
                if (this.f10564j) {
                    if (f10554n) {
                        Log.i("UdpThread", "isTagxxx");
                        return;
                    }
                    return;
                }
                try {
                    if (f10554n) {
                        Log.i("UdpThread", "sleep 1000");
                    }
                    Thread.sleep(1000L);
                } catch (InterruptedException e12) {
                    e12.printStackTrace();
                    if (f10554n) {
                        Log.e("UdpThread", "InterruptedException :" + e12.toString());
                    }
                }
            }
        }
    }
}
