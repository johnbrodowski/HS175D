package b4;

import androidx.recyclerview.widget.ItemTouchHelper;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramPacket f350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f351c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c4.a f352d;

    public i(DatagramSocket datagramSocket, c4.a aVar) {
        this.f352d = aVar;
        this.f349a = datagramSocket;
    }

    public void a(DatagramSocket datagramSocket) {
        this.f349a = datagramSocket;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f351c) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(new byte[ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION], ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, InetAddress.getByName("192.168.100.1"), 19799);
                this.f350b = datagramPacket;
                this.f349a.receive(datagramPacket);
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            this.f352d.c(this.f350b.getData(), this.f350b.getLength());
        }
        SDLActivity.releaseFlyReceiveData();
    }
}
