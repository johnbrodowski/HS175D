package x6;

import androidx.exifinterface.media.ExifInterface;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends w6.d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f13013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected ArrayList f13014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f13015o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f13016p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected String f13017q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected w6.c f13018r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f13019s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected BufferedReader f13020t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected BufferedWriter f13021u;

    public b() {
        p(21);
        this.f13014n = new ArrayList();
        this.f13015o = false;
        this.f13016p = null;
        this.f13017q = "ISO-8859-1";
        this.f13018r = new w6.c(this);
    }

    private String s(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (str2 != null) {
            sb.append(' ');
            sb.append(str2);
        }
        sb.append("\r\n");
        return sb.toString();
    }

    private void t() throws IOException {
        u(true);
    }

    private void u(boolean z7) throws IOException {
        this.f13015o = true;
        this.f13014n.clear();
        String line = this.f13020t.readLine();
        if (line == null) {
            throw new f("Connection closed without indication.");
        }
        int length = line.length();
        if (length < 3) {
            throw new w6.a("Truncated server reply: " + line);
        }
        try {
            String strSubstring = line.substring(0, 3);
            this.f13013m = Integer.parseInt(strSubstring);
            this.f13014n.add(line);
            if (length > 3 && line.charAt(3) == '-') {
                while (true) {
                    String line2 = this.f13020t.readLine();
                    if (line2 == null) {
                        throw new f("Connection closed without indication.");
                    }
                    this.f13014n.add(line2);
                    if (J()) {
                        if (!z(line2, strSubstring)) {
                            break;
                        }
                    } else if (!w(line2)) {
                        break;
                    }
                }
            }
            i(this.f13013m, H());
            if (this.f13013m == 421) {
                throw new f("FTP response 421 received.  Server closed connection.");
            }
        } catch (NumberFormatException unused) {
            throw new w6.a("Could not parse response code.\nServer Reply: " + line);
        }
    }

    private boolean w(String str) {
        return str.length() < 4 || str.charAt(3) == '-' || !Character.isDigit(str.charAt(0));
    }

    private void y(String str) throws IOException {
        try {
            this.f13021u.write(str);
            this.f13021u.flush();
        } catch (SocketException e8) {
            if (!n()) {
                throw new f("Connection unexpectedly closed.");
            }
            throw e8;
        }
    }

    private boolean z(String str, String str2) {
        return (str.startsWith(str2) && str.charAt(3) == ' ') ? false : true;
    }

    public int A(String str) {
        return S(3, str);
    }

    public int B(InetAddress inetAddress, int i7) {
        StringBuilder sb = new StringBuilder();
        String hostAddress = inetAddress.getHostAddress();
        int iIndexOf = hostAddress.indexOf("%");
        if (iIndexOf > 0) {
            hostAddress = hostAddress.substring(0, iIndexOf);
        }
        sb.append("|");
        if (inetAddress instanceof Inet4Address) {
            sb.append("1");
        } else if (inetAddress instanceof Inet6Address) {
            sb.append(ExifInterface.GPS_MEASUREMENT_2D);
        }
        sb.append("|");
        sb.append(hostAddress);
        sb.append("|");
        sb.append(i7);
        sb.append("|");
        return S(37, sb.toString());
    }

    public int C() {
        return R(36);
    }

    public int D() {
        return R(34);
    }

    public String E() {
        return this.f13017q;
    }

    public int F() throws IOException {
        t();
        return this.f13013m;
    }

    public int G() {
        return this.f13013m;
    }

    public String H() {
        if (!this.f13015o) {
            return this.f13016p;
        }
        StringBuilder sb = new StringBuilder(256);
        Iterator it = this.f13014n.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\r\n");
        }
        this.f13015o = false;
        String string = sb.toString();
        this.f13016p = string;
        return string;
    }

    public String[] I() {
        ArrayList arrayList = this.f13014n;
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public boolean J() {
        return this.f13019s;
    }

    public int K(String str) {
        return S(24, str);
    }

    public int L(int i7) {
        return S(12, "AEILNTCFRPSBC".substring(i7, i7 + 1));
    }

    public int M(String str) {
        return S(1, str);
    }

    public int N() {
        return R(9);
    }

    public int O(InetAddress inetAddress, int i7) {
        StringBuilder sb = new StringBuilder(24);
        sb.append(inetAddress.getHostAddress().replace('.', ','));
        sb.append(',');
        sb.append(i7 >>> 8);
        sb.append(',');
        sb.append(i7 & 255);
        return S(8, sb.toString());
    }

    public int P() {
        return R(7);
    }

    public int Q(String str) {
        return S(18, str);
    }

    public int R(int i7) {
        return S(i7, null);
    }

    public int S(int i7, String str) {
        return T(e.a(i7), str);
    }

    public int T(String str, String str2) throws IOException {
        if (this.f13021u == null) {
            throw new IOException("Connection is not open");
        }
        String strS = s(str, str2);
        y(strS);
        h(str, strS);
        t();
        return this.f13013m;
    }

    public void U(String str) {
        this.f13017q = str;
    }

    public int V() {
        return R(29);
    }

    public int W(int i7) {
        return S(10, "AEILNTCFRPSBC".substring(i7, i7 + 1));
    }

    public int X(String str) {
        return S(0, str);
    }

    @Override // w6.d
    protected void b() throws IOException {
        super.b();
        this.f13020t = new z6.a(new InputStreamReader(this.f12752d, E()));
        this.f13021u = new BufferedWriter(new OutputStreamWriter(this.f12753e, E()));
        if (this.f12756h <= 0) {
            t();
            if (m.c(this.f13013m)) {
                t();
                return;
            }
            return;
        }
        int soTimeout = this.f12750b.getSoTimeout();
        this.f12750b.setSoTimeout(this.f12756h);
        try {
            try {
                t();
                if (m.c(this.f13013m)) {
                    t();
                }
            } catch (SocketTimeoutException e8) {
                IOException iOException = new IOException("Timed out waiting for initial connect reply");
                iOException.initCause(e8);
                throw iOException;
            }
        } finally {
            this.f12750b.setSoTimeout(soTimeout);
        }
    }

    @Override // w6.d
    public void g() {
        super.g();
        this.f13020t = null;
        this.f13021u = null;
        this.f13015o = false;
        this.f13016p = null;
    }

    @Override // w6.d
    protected w6.c j() {
        return this.f13018r;
    }

    protected void v() throws IOException {
        u(false);
    }

    protected void x() throws IOException {
        y(s(e.a(32), null));
        v();
    }
}
