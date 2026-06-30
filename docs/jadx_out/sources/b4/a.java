package b4;

import android.content.Context;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.model.q;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.libsdl.app.FlyHY0FInfo;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendCircleInfo;
import org.libsdl.app.FlySendControl;
import org.libsdl.app.FlySendGPSInfo;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.FlySendWayPointInfo;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static a f261r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramSocket f263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b4.e f264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b4.d f265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b4.c f266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b4.b f267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ExecutorService f269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FlySendWayPointInfo f272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f276o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h f277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c4.a f278q;

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    class RunnableC0006a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FlySendBaseInfo f279a;

        RunnableC0006a(FlySendBaseInfo flySendBaseInfo) {
            this.f279a = flySendBaseInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i7 = 0; i7 < 25; i7++) {
                a.this.f266e.g(this.f279a);
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FlySendBaseInfo f281a;

        b(FlySendBaseInfo flySendBaseInfo) {
            this.f281a = flySendBaseInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i7 = 0; i7 < 25; i7++) {
                a.this.f266e.b(this.f281a);
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FlySendCircleInfo f283a;

        c(FlySendCircleInfo flySendCircleInfo) {
            this.f283a = flySendCircleInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i7 = 0; i7 < 25; i7++) {
                a.this.f266e.c(this.f283a);
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (a.this.f276o) {
                if (a.this.f274m.size() == a.this.f273l.size()) {
                    if (a.this.f277p != null) {
                        a.this.f277p.a();
                        return;
                    }
                    return;
                }
                int size = a.this.f273l.size();
                if (size > 31) {
                    size = 31;
                }
                int i7 = 0;
                while (i7 < size) {
                    if (a.this.f274m.indexOf(Integer.valueOf(i7)) == -1) {
                        q qVar = (q) a.this.f273l.get(i7);
                        if (t4.k.b(qVar.b(), qVar.c())) {
                            double[] dArrA = t4.k.a(qVar.b(), qVar.c());
                            a.this.f272k.setPointGpsLat(new Double(dArrA[0] * 1.0E7d).intValue());
                            a.this.f272k.setPointGpsLon(new Double(dArrA[1] * 1.0E7d).intValue());
                        } else {
                            a.this.f272k.setPointGpsLat(new Double(qVar.b() * 1.0E7d).intValue());
                            a.this.f272k.setPointGpsLon(new Double(qVar.c() * 1.0E7d).intValue());
                        }
                        a.this.f272k.setPointAltitude(0);
                        a.this.f272k.setPointNum(i7);
                        a.this.f272k.setPointTime(qVar.a());
                        a.this.f272k.setPointSpeed(qVar.d() * 10);
                        a.this.f266e.f(a.this.f272k);
                        try {
                            Thread.sleep(20L);
                        } catch (InterruptedException e8) {
                            e8.printStackTrace();
                        }
                    } else {
                        i7++;
                    }
                }
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f286a;

        e(byte[] bArr) {
            this.f286a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i7 = 0; i7 < 25; i7++) {
                a.this.f266e.d(this.f286a);
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f288a;

        f(byte[] bArr) {
            this.f288a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f270i.b(this.f288a);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f290a;

        g(byte[] bArr) {
            this.f290a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f266e.e(this.f290a);
        }
    }

    public interface h {
        void a();
    }

    public a() {
        try {
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            this.f262a = datagramSocket;
            datagramSocket.setReuseAddress(true);
            this.f262a.bind(new InetSocketAddress(9961));
        } catch (SocketException e8) {
            e8.printStackTrace();
        }
        this.f278q = c4.a.g();
        this.f264c = new b4.e(this.f262a);
        this.f265d = new b4.d(this.f262a);
        this.f267f = new b4.b(this.f262a, this.f278q);
        this.f266e = new b4.c(this.f262a);
        this.f268g = new l(this.f278q);
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket((SocketAddress) null);
            this.f263b = datagramSocket2;
            datagramSocket2.setReuseAddress(true);
            this.f263b.bind(new InetSocketAddress(19799));
        } catch (SocketException e9) {
            e9.printStackTrace();
        }
        this.f270i = new j(this.f263b);
        this.f271j = new i(this.f263b, this.f278q);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(6);
        this.f269h = executorServiceNewFixedThreadPool;
        executorServiceNewFixedThreadPool.execute(this.f264c);
        this.f269h.execute(this.f265d);
        this.f269h.execute(this.f267f);
        this.f269h.execute(this.f268g);
        this.f269h.execute(this.f271j);
        f261r = this;
        this.f272k = new FlySendWayPointInfo();
    }

    public static synchronized a n() {
        try {
            if (f261r == null) {
                f261r = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f261r;
    }

    public void A(FlySendBaseInfo flySendBaseInfo) {
        new Thread(new RunnableC0006a(flySendBaseInfo)).start();
    }

    public void B(com.hy.syma.model.b bVar) {
        this.f264c.a(bVar);
    }

    public void C(h hVar) {
        this.f277p = hVar;
    }

    public void D(int i7) {
        this.f264c.g(i7);
        this.f266e.i(i7);
        this.f265d.c(i7);
    }

    public void E() {
        this.f276o = false;
    }

    public void F(boolean z7) {
        this.f264c.f(z7);
    }

    public void G() {
        this.f264c.h(true);
        this.f264c = null;
        this.f265d.d(true);
        this.f265d = null;
        this.f278q.l(null);
        this.f267f.c(true);
        this.f267f = null;
        this.f269h.shutdownNow();
        f261r = null;
        this.f276o = false;
    }

    public void H(FlySendControl flySendControl) {
        this.f264c.c(flySendControl);
    }

    public void I(FlySendGPSInfo flySendGPSInfo) {
        this.f265d.b(flySendGPSInfo);
    }

    public void J(FlySendInfo flySendInfo) {
        this.f264c.d(flySendInfo);
    }

    public void K(int i7, Context context) {
        com.hy.syma.model.b bVarH = SettingHelper.O(context).h();
        this.f278q.j(bVarH);
        if (this.f264c == null || bVarH == null) {
            return;
        }
        B(bVarH);
        this.f264c.e(i7);
        if (bVarH.h() == 4 || bVarH.h() == 5 || bVarH.h() == 7 || bVarH.h() == 10 || bVarH.h() == 9 || bVarH.i() >= 1000) {
            this.f264c.e(i7);
            D(4);
        } else {
            this.f267f.a(bVarH);
            D(2);
        }
    }

    public void L(int i7, double[] dArr) {
        FlyHY0FInfo flyHY0FInfo = new FlyHY0FInfo();
        flyHY0FInfo.setHome_reset_flag(1);
        flyHY0FInfo.setHome_type(i7);
        flyHY0FInfo.setHome_gps_lon((int) (dArr[1] * 1.0E7d));
        flyHY0FInfo.setHome_gps_lat((int) (dArr[0] * 1.0E7d));
        w(flyHY0FInfo.getData());
    }

    public void M(byte[] bArr) {
        this.f268g.a(bArr);
    }

    public void N(byte[] bArr) {
        this.f268g.a(bArr);
    }

    public void h(int i7) {
        List list = this.f274m;
        if (list != null) {
            list.add(Integer.valueOf(i7));
        }
    }

    public void i() {
        FlyHY0FInfo flyHY0FInfo = new FlyHY0FInfo();
        flyHY0FInfo.setAbort_lowbat_rtl_flag(1);
        w(flyHY0FInfo.getData());
    }

    public void j() {
        byte[] bArr = new byte[58];
        bArr[0] = -86;
        bArr[1] = 51;
        bArr[2] = (byte) 53;
        bArr[3] = (byte) 0;
        bArr[57] = 51;
        for (int i7 = 2; i7 < 57; i7++) {
            bArr[57] = (byte) (bArr[57] ^ bArr[i7]);
        }
        bArr[57] = (byte) (bArr[57] & 255);
        f261r.y(bArr);
    }

    public void k(byte[] bArr) {
        this.f270i.d(bArr);
    }

    public void l(int i7, int i8) {
        byte[] bArr = new byte[6];
        bArr[0] = -86;
        bArr[1] = 62;
        bArr[2] = (byte) 1;
        bArr[3] = (byte) 0;
        if (i7 == 50) {
            bArr[4] = 0;
        } else if (i7 > 50) {
            bArr[4] = 1;
        } else {
            bArr[4] = 2;
        }
        bArr[4] = (byte) (bArr[4] | (i8 << 4));
        bArr[5] = 62;
        for (int i9 = 2; i9 < 5; i9++) {
            bArr[5] = (byte) (bArr[5] ^ bArr[i9]);
        }
        bArr[5] = (byte) (bArr[5] & 255);
        f261r.k(bArr);
    }

    public void m(int i7, int i8) {
        byte[] bArr = new byte[6];
        bArr[0] = -86;
        bArr[1] = 62;
        bArr[2] = (byte) 1;
        bArr[3] = (byte) 0;
        if (i7 == 50) {
            bArr[4] = 0;
        } else if (i7 < 50) {
            bArr[4] = 2;
        } else {
            bArr[4] = 1;
        }
        bArr[4] = (byte) ((bArr[4] << 2) | (i8 << 4));
        bArr[5] = 62;
        for (int i9 = 2; i9 < 5; i9++) {
            bArr[5] = (byte) (bArr[5] ^ bArr[i9]);
        }
        bArr[5] = (byte) (bArr[5] & 255);
        f261r.k(bArr);
    }

    public List o() {
        return this.f274m;
    }

    public void p() {
        this.f264c.i(true);
        this.f265d.e(true);
        this.f278q.l(null);
    }

    public void q() {
        this.f265d.e(true);
    }

    public void r() {
        this.f262a.close();
        try {
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            this.f262a = datagramSocket;
            datagramSocket.setReuseAddress(true);
            this.f262a.bind(new InetSocketAddress(9961));
        } catch (SocketException e8) {
            e8.printStackTrace();
        }
        this.f263b.close();
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket((SocketAddress) null);
            this.f263b = datagramSocket2;
            datagramSocket2.setReuseAddress(true);
            this.f263b.bind(new InetSocketAddress(19799));
        } catch (SocketException e9) {
            e9.printStackTrace();
        }
        this.f264c.b(this.f262a);
        this.f265d.a(this.f262a);
        this.f267f.b(this.f262a);
        this.f266e.h(this.f262a);
        this.f270i.c(this.f263b);
        this.f271j.a(this.f263b);
    }

    public void s(j4.b bVar) {
        this.f264c.i(false);
        this.f278q.l(bVar);
    }

    public void t() {
        this.f265d.e(false);
    }

    public void u(FlySendBaseInfo flySendBaseInfo) {
        new Thread(new b(flySendBaseInfo)).start();
    }

    public void v(FlySendCircleInfo flySendCircleInfo) {
        new Thread(new c(flySendCircleInfo)).start();
    }

    public void w(byte[] bArr) {
        new Thread(new e(bArr)).start();
    }

    public void x(byte[] bArr) {
        new Thread(new g(bArr)).start();
    }

    public void y(byte[] bArr) {
        new Thread(new f(bArr)).start();
    }

    public void z(List list, int i7) {
        this.f273l = new ArrayList(list);
        this.f275n = i7;
        if (this.f274m == null) {
            this.f274m = new ArrayList();
        }
        this.f274m.clear();
        this.f276o = true;
        new Thread(new d()).start();
    }
}
