package b4;

import b4.e;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendCircleInfo;
import org.libsdl.app.FlySendWayPointInfo;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramPacket f298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f299c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f300d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f301e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private lgPro f302f = lxSigPro.getLogicInstance();

    public c(DatagramSocket datagramSocket) {
        this.f297a = datagramSocket;
        try {
            this.f298b = new DatagramPacket(new byte[1024], 1024, InetAddress.getByName("192.168.100.1"), 19798);
        } catch (UnknownHostException e8) {
            e8.printStackTrace();
        }
    }

    public synchronized void a(byte[] bArr) {
        DatagramPacket datagramPacket = this.f298b;
        if (datagramPacket != null) {
            datagramPacket.setData(bArr);
            this.f298b.setLength(bArr.length);
            try {
                c4.b.a().b(this.f297a, this.f298b);
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }

    public boolean b(FlySendBaseInfo flySendBaseInfo) {
        if (this.f302f.CntState() == 5) {
            SDLActivity.getFlySendBaseData3(flySendBaseInfo);
            byte[] data3 = flySendBaseInfo.getData3();
            data3[2] = 16;
            byte[] bArr = new byte[20];
            bArr[19] = (byte) ((((data3[8] ^ (data3[7] ^ (data3[6] ^ ((data3[4] ^ ((16 ^ data3[1]) ^ data3[3])) ^ data3[5])))) ^ data3[9]) ^ data3[10]) & 255);
            System.arraycopy(data3, 0, bArr, 0, 3);
            System.arraycopy(data3, 3, bArr, 11, data3.length - 3);
            this.f302f.DataForward(bArr, 20);
        } else {
            int i7 = this.f299c;
            if (i7 == 1) {
                SDLActivity.getFlySendBaseData(flySendBaseInfo);
                a(flySendBaseInfo.getData());
            } else if (i7 == 4) {
                SDLActivity.getFlySendBaseData2(flySendBaseInfo);
                byte[] data2 = flySendBaseInfo.getData2();
                int iOrdinal = e.b.regularPkt.ordinal();
                int length = data2.length;
                h hVar = new h();
                hVar.f(72);
                hVar.i(iOrdinal);
                hVar.h(4);
                hVar.g(length + 9);
                byte[] bArrA = hVar.a();
                data2[2] = 15;
                byte[] bArr2 = new byte[length + 13];
                byte b8 = (byte) (((data2[8] ^ (data2[7] ^ (data2[6] ^ ((data2[4] ^ ((15 ^ data2[1]) ^ data2[3])) ^ data2[5])))) ^ data2[9]) & 255);
                System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
                System.arraycopy(data2, 0, bArr2, bArrA.length, 3);
                System.arraycopy(data2, 3, bArr2, bArrA.length + 11, data2.length - 3);
                bArr2[length + 12] = b8;
                a(bArr2);
            } else {
                SDLActivity.getFlySendBaseData2(flySendBaseInfo);
                a(flySendBaseInfo.getData2());
            }
        }
        return true;
    }

    public boolean c(FlySendCircleInfo flySendCircleInfo) {
        if (this.f302f.CntState() == 5) {
            SDLActivity.getFlySendCircleData(flySendCircleInfo);
            this.f302f.DataForward(flySendCircleInfo.getData(), flySendCircleInfo.getData().length);
            return true;
        }
        if (this.f299c != 4) {
            SDLActivity.getFlySendCircleData(flySendCircleInfo);
            a(flySendCircleInfo.getData());
            return true;
        }
        SDLActivity.getFlySendCircleData(flySendCircleInfo);
        byte[] data = flySendCircleInfo.getData();
        int iOrdinal = e.b.regularPkt.ordinal();
        int length = data.length;
        h hVar = new h();
        hVar.f(72);
        hVar.i(iOrdinal);
        hVar.h(4);
        hVar.g(length);
        byte[] bArrA = hVar.a();
        byte[] bArr = new byte[length + 4];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(data, 0, bArr, bArrA.length, data.length);
        a(bArr);
        return true;
    }

    public boolean d(byte[] bArr) {
        if (this.f302f.CntState() == 5) {
            this.f302f.DataForward(bArr, bArr.length);
        } else {
            int i7 = this.f299c;
            if (i7 != 1 && i7 == 4) {
                int iOrdinal = e.b.regularPkt.ordinal();
                int length = bArr.length;
                h hVar = new h();
                hVar.f(72);
                hVar.i(iOrdinal);
                hVar.h(4);
                hVar.g(length);
                byte[] bArrA = hVar.a();
                byte[] bArr2 = new byte[length + 4];
                System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
                System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
                a(bArr2);
            } else {
                a(bArr);
            }
        }
        return true;
    }

    public void e(byte[] bArr) {
        if (this.f302f.CntState() == 5) {
            this.f302f.DataForward(bArr, bArr.length);
        } else {
            a(bArr);
        }
    }

    public boolean f(FlySendWayPointInfo flySendWayPointInfo) {
        if (this.f302f.CntState() == 5) {
            SDLActivity.getFlySendWayPointData(flySendWayPointInfo);
            this.f302f.DataForward(flySendWayPointInfo.getData(), flySendWayPointInfo.getData().length);
            return true;
        }
        if (this.f299c != 4) {
            SDLActivity.getFlySendWayPointData(flySendWayPointInfo);
            a(flySendWayPointInfo.getData());
            return true;
        }
        SDLActivity.getFlySendWayPointData(flySendWayPointInfo);
        byte[] data = flySendWayPointInfo.getData();
        int iOrdinal = e.b.regularPkt.ordinal();
        int length = data.length;
        h hVar = new h();
        hVar.f(72);
        hVar.i(iOrdinal);
        hVar.h(4);
        hVar.g(length);
        byte[] bArrA = hVar.a();
        byte[] bArr = new byte[length + 4];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(data, 0, bArr, bArrA.length, data.length);
        a(bArr);
        return true;
    }

    public boolean g(FlySendBaseInfo flySendBaseInfo) {
        if (this.f299c != 4) {
            SDLActivity.getFlySendXLBaseData(flySendBaseInfo);
            a(flySendBaseInfo.getDataXL());
            return true;
        }
        SDLActivity.getFlySendXLBaseData(flySendBaseInfo);
        byte[] dataXL = flySendBaseInfo.getDataXL();
        int iOrdinal = e.b.regularPkt.ordinal();
        int length = dataXL.length;
        h hVar = new h();
        hVar.f(72);
        hVar.i(iOrdinal);
        hVar.h(4);
        hVar.g(length);
        byte[] bArrA = hVar.a();
        byte[] bArr = new byte[length + 4];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(dataXL, 0, bArr, bArrA.length, dataXL.length);
        a(bArr);
        return true;
    }

    public void h(DatagramSocket datagramSocket) {
        this.f297a = datagramSocket;
    }

    public void i(int i7) {
        this.f299c = i7;
    }
}
