package w6;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import javax.net.ServerSocketFactory;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final SocketFactory f12747k = SocketFactory.getDefault();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ServerSocketFactory f12748l = ServerSocketFactory.getDefault();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f12756h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12757i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12758j = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Socket f12750b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected InputStream f12752d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected OutputStream f12753e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f12749a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f12751c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected SocketFactory f12754f = f12747k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ServerSocketFactory f12755g = f12748l;

    private void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private void d(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    protected void b() throws SocketException {
        this.f12750b.setSoTimeout(this.f12749a);
        this.f12752d = this.f12750b.getInputStream();
        this.f12753e = this.f12750b.getOutputStream();
    }

    public void e(String str, int i7) throws IOException {
        f(InetAddress.getByName(str), i7);
    }

    public void f(InetAddress inetAddress, int i7) throws IOException {
        Socket socketCreateSocket = this.f12754f.createSocket();
        this.f12750b = socketCreateSocket;
        int i8 = this.f12757i;
        if (i8 != -1) {
            socketCreateSocket.setReceiveBufferSize(i8);
        }
        int i9 = this.f12758j;
        if (i9 != -1) {
            this.f12750b.setSendBufferSize(i9);
        }
        this.f12750b.connect(new InetSocketAddress(inetAddress, i7), this.f12756h);
        b();
    }

    public void g() {
        d(this.f12750b);
        c(this.f12752d);
        c(this.f12753e);
        this.f12750b = null;
        this.f12752d = null;
        this.f12753e = null;
    }

    protected void h(String str, String str2) {
        if (j().c() > 0) {
            j().a(str, str2);
        }
    }

    protected void i(int i7, String str) {
        if (j().c() > 0) {
            j().b(i7, str);
        }
    }

    protected abstract c j();

    public InetAddress k() {
        return this.f12750b.getLocalAddress();
    }

    public InetAddress l() {
        return this.f12750b.getInetAddress();
    }

    public int m() {
        return this.f12750b.getSoTimeout();
    }

    public boolean n() {
        Socket socket = this.f12750b;
        if (socket == null) {
            return false;
        }
        return socket.isConnected();
    }

    public void o(int i7) {
        this.f12756h = i7;
    }

    public void p(int i7) {
        this.f12751c = i7;
    }

    public void q(int i7) throws SocketException {
        this.f12750b.setSoTimeout(i7);
    }

    public boolean r(Socket socket) {
        return socket.getInetAddress().equals(l());
    }
}
