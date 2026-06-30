package b4;

import b4.e;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.libsdl.app.FlySendGPSInfo;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static FlySendGPSInfo f303g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramPacket f305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f306c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f307d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f308e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private lgPro f309f = lxSigPro.getLogicInstance();

    public d(DatagramSocket datagramSocket) {
        f303g = new FlySendGPSInfo();
        this.f304a = datagramSocket;
        try {
            this.f305b = new DatagramPacket(new byte[1024], 1024, InetAddress.getByName("192.168.100.1"), 19798);
        } catch (UnknownHostException e8) {
            e8.printStackTrace();
        }
    }

    public void a(DatagramSocket datagramSocket) {
        this.f304a = datagramSocket;
    }

    public void b(FlySendGPSInfo flySendGPSInfo) {
        f303g = flySendGPSInfo;
    }

    public void c(int i7) {
        this.f308e = i7;
    }

    public void d(boolean z7) {
        this.f306c = z7;
    }

    public void e(boolean z7) {
        this.f307d = z7;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f306c) {
            synchronized (d.class) {
                try {
                    if (this.f309f.CntState() == 5 && !this.f307d && f303g.getFollowGpsLat() != 0 && f303g.getFollowGpsLon() != 0) {
                        SDLActivity.getFlySendGPSData(f303g);
                        this.f309f.DataForward(f303g.getData(), f303g.getData().length);
                        d.class.wait(200L);
                    } else if (this.f307d || f303g.getFollowGpsLat() == 0 || f303g.getFollowGpsLon() == 0) {
                        Thread.sleep(500L);
                    } else {
                        try {
                            if (this.f308e == 4) {
                                SDLActivity.getFlySendGPSData(f303g);
                                byte[] data = f303g.getData();
                                int iOrdinal = e.b.regularPkt.ordinal();
                                int length = data.length;
                                h hVar = new h();
                                hVar.f(72);
                                hVar.i(iOrdinal);
                                hVar.h(4);
                                hVar.g(length);
                                byte[] bArrA = hVar.a();
                                int i7 = length + 4;
                                byte[] bArr = new byte[i7];
                                System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
                                System.arraycopy(data, 0, bArr, bArrA.length, data.length);
                                this.f305b.setData(bArr);
                                this.f305b.setLength(i7);
                            } else {
                                SDLActivity.getFlySendGPSData(f303g);
                                this.f305b.setData(f303g.getData());
                                this.f305b.setLength(f303g.getLength());
                            }
                            c4.b.a().b(this.f304a, this.f305b);
                            Thread.sleep(200L);
                        } catch (Exception e8) {
                            e8.printStackTrace();
                            Thread.sleep(500L);
                        }
                    }
                } catch (InterruptedException e9) {
                    e9.printStackTrace();
                } finally {
                }
            }
        }
        SDLActivity.releaseFlySendData();
    }
}
