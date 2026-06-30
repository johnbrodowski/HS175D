package b4;

import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.libsdl.app.FlySendControl;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static FlySendInfo f310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static FlySendControl f311l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramPacket f313b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f316e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.hy.syma.model.b f320i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f314c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f315d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f317f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f318g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private lgPro f319h = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f321j = 0;

    enum a {
        BCC,
        CRC16,
        chk_type_max
    }

    enum b {
        regularPkt,
        ctrlPkt,
        BodyFollowPkt,
        HandFollowPkt,
        type_max
    }

    public e(DatagramSocket datagramSocket) {
        f310k = new FlySendInfo();
        f311l = new FlySendControl();
        this.f312a = datagramSocket;
        try {
            this.f313b = new DatagramPacket(new byte[1024], 1024, InetAddress.getByName("192.168.100.1"), 19798);
        } catch (UnknownHostException e8) {
            e8.printStackTrace();
        }
    }

    public void a(com.hy.syma.model.b bVar) {
        this.f320i = bVar;
    }

    public void b(DatagramSocket datagramSocket) {
        this.f312a = datagramSocket;
    }

    public void c(FlySendControl flySendControl) {
        f311l = flySendControl;
    }

    public void d(FlySendInfo flySendInfo) {
        f310k = f310k.copyFlySendInfo(flySendInfo);
    }

    public void e(int i7) {
        f310k.setLength(i7);
        f310k.setSetLength(i7 != 0);
    }

    public void f(boolean z7) {
        this.f316e = z7;
    }

    public void g(int i7) {
        this.f317f = i7;
    }

    public void h(boolean z7) {
        this.f314c = z7;
    }

    public void i(boolean z7) {
        this.f315d = z7;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] dataA9;
        int length;
        int i7;
        byte[] bArrA;
        while (!this.f314c) {
            synchronized (e.class) {
                try {
                    if (this.f320i != null && f310k.isSetLength() && !this.f315d) {
                        try {
                            int i8 = this.f317f;
                            if (i8 == 1) {
                                SDLActivity.getFlySendData(f310k);
                                this.f313b.setData(f310k.getData());
                                this.f313b.setLength(f310k.getLength());
                            } else if (i8 == 4) {
                                com.hy.syma.model.b bVar = this.f320i;
                                if (bVar == null || bVar.i() != 1006) {
                                    SDLActivity.getFlySendDataA9(f310k);
                                    dataA9 = f310k.getDataA9();
                                } else {
                                    SDLActivity.getFlySendDataA9HY(f310k, false);
                                    dataA9 = f310k.getDataA9hy();
                                }
                                if (this.f316e) {
                                    int iOrdinal = b.ctrlPkt.ordinal();
                                    length = dataA9.length;
                                    h hVar = new h();
                                    hVar.f(72);
                                    hVar.i(iOrdinal);
                                    i7 = 11;
                                    hVar.h(11);
                                    hVar.g(length);
                                    f fVar = new f();
                                    fVar.m(hVar);
                                    fVar.o(14);
                                    fVar.n(15);
                                    fVar.p(16);
                                    fVar.q(17);
                                    fVar.k(12);
                                    fVar.l(a.BCC.ordinal());
                                    fVar.j(length - 2);
                                    bArrA = fVar.a();
                                } else {
                                    if (f310k.getVisionType() == 3) {
                                        int iOrdinal2 = b.regularPkt.ordinal();
                                        length = dataA9.length;
                                        h hVar2 = new h();
                                        hVar2.f(72);
                                        hVar2.i(iOrdinal2);
                                        hVar2.h(4);
                                        hVar2.g(length);
                                        bArrA = hVar2.a();
                                    } else {
                                        com.hy.syma.model.b bVar2 = this.f320i;
                                        if (bVar2 == null || bVar2.i() != 1006) {
                                            int iOrdinal3 = (f310k.getVisionType() == 2 ? b.BodyFollowPkt : b.HandFollowPkt).ordinal();
                                            length = dataA9.length;
                                            h hVar3 = new h();
                                            hVar3.f(72);
                                            hVar3.i(iOrdinal3);
                                            hVar3.h(19);
                                            hVar3.g(length);
                                            f fVar2 = new f();
                                            fVar2.m(hVar3);
                                            fVar2.o(22);
                                            fVar2.n(23);
                                            fVar2.p(24);
                                            fVar2.q(25);
                                            fVar2.k(20);
                                            fVar2.l(a.BCC.ordinal());
                                            fVar2.j(length - 2);
                                            g gVar = new g();
                                            gVar.d(fVar2);
                                            gVar.e(f310k.getSX());
                                            gVar.f(f310k.getSY());
                                            gVar.b(f310k.getEX());
                                            gVar.c(f310k.getEY());
                                            byte[] bArrA2 = gVar.a();
                                            i7 = 19;
                                            bArrA = bArrA2;
                                        } else {
                                            byte[] bArr = new byte[16];
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(15);
                                            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                                            byteBufferAllocate.put((byte) 104);
                                            byteBufferAllocate.put((byte) 12);
                                            byteBufferAllocate.put((byte) 12);
                                            byteBufferAllocate.put((byte) 1);
                                            byteBufferAllocate.put((byte) f310k.getVisionType());
                                            byteBufferAllocate.put((byte) 1);
                                            byteBufferAllocate.putShort((short) f310k.getSX());
                                            byteBufferAllocate.putShort((short) f310k.getSY());
                                            byteBufferAllocate.putShort((short) f310k.getEX());
                                            byteBufferAllocate.putShort((short) f310k.getEY());
                                            int i9 = this.f321j;
                                            this.f321j = i9 + 1;
                                            byteBufferAllocate.put((byte) i9);
                                            byteBufferAllocate.flip();
                                            byteBufferAllocate.get(bArr, 0, 15);
                                            bArr[15] = 0;
                                            for (int i10 = 1; i10 < 15; i10++) {
                                                bArr[15] = (byte) (bArr[15] ^ bArr[i10]);
                                            }
                                            bArr[15] = (byte) (bArr[15] & 255);
                                            b bVar3 = b.regularPkt;
                                            int iOrdinal4 = bVar3.ordinal();
                                            h hVar4 = new h();
                                            hVar4.f(72);
                                            hVar4.i(iOrdinal4);
                                            hVar4.h(4);
                                            hVar4.g(16);
                                            byte[] bArrA3 = hVar4.a();
                                            byte[] bArr2 = new byte[20];
                                            System.arraycopy(bArrA3, 0, bArr2, 0, bArrA3.length);
                                            System.arraycopy(bArr, 0, bArr2, bArrA3.length, 16);
                                            this.f313b.setData(bArr2);
                                            this.f313b.setLength(20);
                                            c4.b.a().b(this.f312a, this.f313b);
                                            int iOrdinal5 = bVar3.ordinal();
                                            length = dataA9.length;
                                            h hVar5 = new h();
                                            hVar5.f(72);
                                            hVar5.i(iOrdinal5);
                                            hVar5.h(4);
                                            hVar5.g(length);
                                            bArrA = hVar5.a();
                                        }
                                    }
                                    i7 = 4;
                                }
                                int i11 = i7 + length;
                                byte[] bArr3 = new byte[i11];
                                System.arraycopy(bArrA, 0, bArr3, 0, bArrA.length);
                                System.arraycopy(dataA9, 0, bArr3, bArrA.length, dataA9.length);
                                this.f313b.setData(bArr3);
                                this.f313b.setLength(i11);
                            } else {
                                SDLActivity.getFlySendData2(f310k);
                                this.f313b.setData(f310k.getData2());
                                this.f313b.setLength(f310k.getLength2());
                            }
                            c4.b.a().b(this.f312a, this.f313b);
                            com.hy.syma.model.b bVar4 = this.f320i;
                            if (bVar4 == null || bVar4.i() != 1006) {
                                Thread.sleep(20L);
                            } else {
                                Thread.sleep(10L);
                                FlySendControl flySendControl = f311l;
                                SDLActivity.nativeGetFlySendControlExpand(flySendControl, flySendControl.getLength());
                                if (this.f317f == 4) {
                                    byte[] data = f311l.getData();
                                    int iOrdinal6 = b.regularPkt.ordinal();
                                    int length2 = data.length;
                                    h hVar6 = new h();
                                    hVar6.f(72);
                                    hVar6.i(iOrdinal6);
                                    hVar6.h(4);
                                    hVar6.g(length2);
                                    byte[] bArrA4 = hVar6.a();
                                    int i12 = length2 + 4;
                                    byte[] bArr4 = new byte[i12];
                                    System.arraycopy(bArrA4, 0, bArr4, 0, bArrA4.length);
                                    System.arraycopy(data, 0, bArr4, bArrA4.length, data.length);
                                    this.f313b.setData(bArr4);
                                    this.f313b.setLength(i12);
                                    c4.b.a().b(this.f312a, this.f313b);
                                }
                            }
                        } catch (Exception e8) {
                            e8.printStackTrace();
                            Thread.sleep(500L);
                        }
                    } else if (this.f319h.CntState() != 5 || this.f315d) {
                        Thread.sleep(500L);
                    } else {
                        SDLActivity.getFlySendDataA9(f310k);
                        this.f319h.DataForward(f310k.getDataA9(), f310k.getDataA9().length);
                        Thread.sleep(20L);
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
