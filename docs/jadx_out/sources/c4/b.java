package c4;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f488a;

    public static synchronized b a() {
        try {
            if (f488a == null) {
                f488a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f488a;
    }

    public void b(DatagramSocket datagramSocket, DatagramPacket datagramPacket) throws IOException {
        com.hy.syma.usb.a aVarE0 = com.hy.syma.usb.a.e0();
        if (!aVarE0.i0()) {
            datagramSocket.send(datagramPacket);
            return;
        }
        int length = datagramPacket.getData().length;
        byte[] bArr = new byte[length];
        System.arraycopy(datagramPacket.getData(), 0, bArr, 0, length);
        aVarE0.l0(bArr, datagramPacket.getPort());
    }
}
