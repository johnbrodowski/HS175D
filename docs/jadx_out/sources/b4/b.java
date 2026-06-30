package b4;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramPacket f293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f294c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c4.a f295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.hy.syma.model.b f296e;

    public b(DatagramSocket datagramSocket, c4.a aVar) {
        this.f292a = datagramSocket;
        this.f295d = aVar;
    }

    public void a(com.hy.syma.model.b bVar) {
        this.f296e = bVar;
    }

    public void b(DatagramSocket datagramSocket) {
        this.f292a = datagramSocket;
    }

    public void c(boolean z7) {
        this.f294c = z7;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f294c) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(new byte[42], 42, InetAddress.getByName("192.168.100.1"), 19798);
                this.f293b = datagramPacket;
                this.f292a.receive(datagramPacket);
            } catch (IOException unused) {
            }
            this.f295d.c(this.f293b.getData(), this.f293b.getLength());
        }
        SDLActivity.releaseFlyReceiveData();
    }
}
