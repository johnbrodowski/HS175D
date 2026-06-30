package r4;

import android.content.Context;
import android.util.Log;
import com.hy.syma.model.g;
import com.hy.syma.tcp.TcpManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f10373e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f10374a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TcpManager f10375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.hy.syma.usb.a f10377d;

    public c(Context context) {
        this.f10376c = context;
    }

    public static c a(Context context) {
        if (f10373e == null) {
            f10373e = new c(context);
        }
        return f10373e;
    }

    public boolean b() {
        TcpManager tcpManager = this.f10375b;
        return (tcpManager != null && tcpManager.j()) || c();
    }

    public boolean c() {
        com.hy.syma.usb.a aVar = this.f10377d;
        return aVar != null && aVar.i0() && this.f10377d.f0();
    }

    public void d(g gVar) {
        for (int i7 = 0; i7 < this.f10374a.size(); i7++) {
            ((d) this.f10374a.get(i7)).S(gVar);
        }
    }

    public void e(byte[] bArr) {
        for (int i7 = 0; i7 < this.f10374a.size(); i7++) {
            ((d) this.f10374a.get(i7)).update(bArr);
        }
    }

    public void f(d dVar) {
        this.f10374a.add(dVar);
    }

    public synchronized boolean g(String str) {
        if (c()) {
            return i(str);
        }
        TcpManager tcpManager = this.f10375b;
        boolean zL = tcpManager != null ? tcpManager.l(str) : false;
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        return zL;
    }

    public boolean h(byte[] bArr) {
        if (c()) {
            return j(bArr);
        }
        TcpManager tcpManager = this.f10375b;
        if (tcpManager != null) {
            return tcpManager.m(bArr);
        }
        return false;
    }

    public boolean i(String str) {
        Log.i("TAG", "sendToUSB " + str);
        com.hy.syma.usb.a aVar = this.f10377d;
        if (aVar != null) {
            return aVar.j0(str);
        }
        return false;
    }

    public boolean j(byte[] bArr) {
        com.hy.syma.usb.a aVar = this.f10377d;
        if (aVar != null) {
            return aVar.k0(bArr);
        }
        return false;
    }

    public void k(com.hy.syma.usb.a aVar) {
        this.f10377d = aVar;
    }

    public void l(TcpManager tcpManager) {
        this.f10375b = tcpManager;
    }

    public void m() {
        TcpManager tcpManager = this.f10375b;
        if (tcpManager != null) {
            tcpManager.i(true);
        }
    }

    public void n(d dVar) {
        this.f10374a.remove(dVar);
    }
}
