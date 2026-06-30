package x6;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c extends x6.b implements x6.a {
    private static final Pattern W = Pattern.compile("(\\d{1,3},\\d{1,3},\\d{1,3},\\d{1,3}),(\\d{1,3}),(\\d{1,3})");
    private int A;
    private int B;
    private InetAddress C;
    private int D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private long I;
    private y6.d J;
    private int K;
    private boolean L;
    private boolean M;
    private String N;
    private h O;
    private String P;
    private d Q;
    private z6.d R;
    private long S;
    private int T = 1000;
    private boolean U = false;
    private HashMap V;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13022v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f13023w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f13024x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f13025y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Random f13026z;

    private static class a implements z6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f13027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f13028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f13030d = System.currentTimeMillis();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13031e;

        a(c cVar, long j7, int i7) throws SocketException {
            this.f13028b = j7;
            this.f13027a = cVar;
            this.f13029c = cVar.m();
            cVar.q(i7);
        }

        @Override // z6.d
        public void a(long j7, int i7, long j8) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f13030d > this.f13028b) {
                try {
                    this.f13027a.x();
                } catch (SocketTimeoutException unused) {
                    this.f13031e++;
                } catch (IOException unused2) {
                }
                this.f13030d = jCurrentTimeMillis;
            }
        }

        void b() throws IOException {
            while (true) {
                int i7 = this.f13031e;
                this.f13031e = i7 - 1;
                if (i7 <= 0) {
                    this.f13027a.q(this.f13029c);
                    return;
                }
                this.f13027a.v();
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Properties f13032a;

        static {
            Properties properties;
            InputStream resourceAsStream = c.class.getResourceAsStream("/systemType.properties");
            if (resourceAsStream != null) {
                properties = new Properties();
                try {
                    properties.load(resourceAsStream);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
                try {
                    resourceAsStream.close();
                } catch (IOException unused3) {
                }
            } else {
                properties = null;
            }
            f13032a = properties;
        }
    }

    public c() {
        Y();
        this.f13023w = -1;
        this.H = true;
        this.J = new y6.c();
        this.Q = null;
        this.L = false;
        this.M = false;
        this.f13026z = new Random();
    }

    private void Y() {
        this.f13022v = 0;
        this.f13025y = null;
        this.f13024x = -1;
        this.C = null;
        this.A = 0;
        this.B = 0;
        this.D = 0;
        this.F = 7;
        this.E = 4;
        this.G = 10;
        this.I = 0L;
        this.N = null;
        this.O = null;
        this.P = "";
        this.K = 1024;
        this.V = null;
    }

    private z6.d Z(z6.d dVar) {
        if (dVar == null) {
            return this.R;
        }
        if (this.R == null) {
            return dVar;
        }
        z6.b bVar = new z6.b();
        bVar.b(dVar);
        bVar.b(this.R);
        return bVar;
    }

    private void a0(String str) throws w6.a {
        String strTrim = str.substring(str.indexOf(40) + 1, str.indexOf(41)).trim();
        char cCharAt = strTrim.charAt(0);
        char cCharAt2 = strTrim.charAt(1);
        char cCharAt3 = strTrim.charAt(2);
        char cCharAt4 = strTrim.charAt(strTrim.length() - 1);
        if (cCharAt != cCharAt2 || cCharAt2 != cCharAt3 || cCharAt3 != cCharAt4) {
            throw new w6.a("Could not parse extended passive host information.\nServer Reply: " + strTrim);
        }
        try {
            int i7 = Integer.parseInt(strTrim.substring(3, strTrim.length() - 1));
            this.f13025y = l().getHostAddress();
            this.f13024x = i7;
        } catch (NumberFormatException unused) {
            throw new w6.a("Could not parse extended passive host information.\nServer Reply: " + strTrim);
        }
    }

    private void b0(String str) throws w6.a {
        Matcher matcher = W.matcher(str);
        if (!matcher.find()) {
            throw new w6.a("Could not parse passive host information.\nServer Reply: " + str);
        }
        this.f13025y = matcher.group(1).replace(',', '.');
        try {
            this.f13024x = Integer.parseInt(matcher.group(3)) | (Integer.parseInt(matcher.group(2)) << 8);
            try {
                if (!InetAddress.getByName(this.f13025y).isSiteLocalAddress() || l().isSiteLocalAddress()) {
                    return;
                }
                String hostAddress = l().getHostAddress();
                i(0, "[Replacing site local address " + this.f13025y + " with " + hostAddress + "]\n");
                this.f13025y = hostAddress;
            } catch (UnknownHostException unused) {
                throw new w6.a("Could not parse passive host information.\nServer Reply: " + str);
            }
        } catch (NumberFormatException unused2) {
            throw new w6.a("Could not parse passive port information.\nServer Reply: " + str);
        }
    }

    private boolean c0(int i7, String str, InputStream inputStream) throws IOException {
        Socket socketD0 = d0(i7, str);
        if (socketD0 == null) {
            return false;
        }
        OutputStream bufferedOutputStream = new BufferedOutputStream(socketD0.getOutputStream(), i0());
        if (this.D == 0) {
            bufferedOutputStream = new z6.g(bufferedOutputStream);
        }
        long j7 = this.S;
        a aVar = j7 > 0 ? new a(this, j7, this.T) : null;
        try {
            z6.h.b(inputStream, bufferedOutputStream, i0(), -1L, Z(aVar), false);
            bufferedOutputStream.close();
            socketD0.close();
            boolean zF0 = f0();
            if (aVar != null) {
                aVar.b();
            }
            return zF0;
        } catch (IOException e8) {
            z6.h.a(socketD0);
            throw e8;
        }
    }

    private int h0() {
        int i7;
        int i8 = this.A;
        if (i8 <= 0 || (i7 = this.B) < i8) {
            return 0;
        }
        return i7 == i8 ? i7 : this.f13026z.nextInt((i7 - i8) + 1) + this.A;
    }

    private InetAddress j0() {
        InetAddress inetAddress = this.C;
        return inetAddress != null ? inetAddress : k();
    }

    private static Properties m0() {
        return b.f13032a;
    }

    private boolean p0() {
        String strSubstring;
        String strSubstring2;
        if (this.V == null) {
            boolean zA = m.a(D());
            this.V = new HashMap();
            if (!zA) {
                return false;
            }
            for (String str : I()) {
                if (str.startsWith(" ")) {
                    int iIndexOf = str.indexOf(32, 1);
                    if (iIndexOf > 0) {
                        strSubstring = str.substring(1, iIndexOf);
                        strSubstring2 = str.substring(iIndexOf + 1);
                    } else {
                        strSubstring = str.substring(1);
                        strSubstring2 = "";
                    }
                    String upperCase = strSubstring.toUpperCase(Locale.ENGLISH);
                    Set hashSet = (Set) this.V.get(upperCase);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        this.V.put(upperCase, hashSet);
                    }
                    hashSet.add(strSubstring2);
                }
            }
        }
        return true;
    }

    private l r0(h hVar, String str) throws IOException {
        l lVar = new l(hVar);
        Socket socketD0 = d0(26, k0(str));
        if (socketD0 == null) {
            return lVar;
        }
        try {
            lVar.c(socketD0.getInputStream(), E());
            z6.h.a(socketD0);
            f0();
            return lVar;
        } catch (Throwable th) {
            z6.h.a(socketD0);
            throw th;
        }
    }

    private boolean y0(long j7) {
        this.I = 0L;
        return m.b(Q(Long.toString(j7)));
    }

    public boolean A0(int i7) {
        if (!m.a(L(i7))) {
            return false;
        }
        this.G = i7;
        return true;
    }

    public boolean B0(int i7) {
        if (!m.a(W(i7))) {
            return false;
        }
        this.D = i7;
        this.E = 4;
        return true;
    }

    public boolean C0(String str, InputStream inputStream) {
        return c0(14, str, inputStream);
    }

    @Override // x6.a
    public void a(d dVar) {
        this.Q = dVar;
    }

    @Override // x6.b, w6.d
    protected void b() throws IOException {
        super.b();
        Y();
        if (this.U) {
            ArrayList arrayList = new ArrayList(this.f13014n);
            int i7 = this.f13013m;
            if (o0("UTF8") || o0("UTF-8")) {
                U("UTF-8");
                this.f13020t = new z6.a(new InputStreamReader(this.f12752d, E()));
                this.f13021u = new BufferedWriter(new OutputStreamWriter(this.f12753e, E()));
            }
            this.f13014n.clear();
            this.f13014n.addAll(arrayList);
            this.f13013m = i7;
        }
    }

    protected Socket d0(int i7, String str) throws IOException {
        Socket socketAccept;
        int i8 = this.f13022v;
        if (i8 != 0 && i8 != 2) {
            return null;
        }
        boolean z7 = l() instanceof Inet6Address;
        if (this.f13022v == 0) {
            ServerSocket serverSocketCreateServerSocket = this.f12755g.createServerSocket(h0(), 1, j0());
            if (z7) {
                if (!m.a(B(j0(), serverSocketCreateServerSocket.getLocalPort()))) {
                    return null;
                }
            } else if (!m.a(O(j0(), serverSocketCreateServerSocket.getLocalPort()))) {
                return null;
            }
            long j7 = this.I;
            if (j7 > 0 && !y0(j7)) {
                return null;
            }
            if (!m.c(S(i7, str))) {
                return null;
            }
            int i9 = this.f13023w;
            if (i9 >= 0) {
                serverSocketCreateServerSocket.setSoTimeout(i9);
            }
            try {
                socketAccept = serverSocketCreateServerSocket.accept();
            } finally {
                serverSocketCreateServerSocket.close();
            }
        } else {
            if ((s0() || z7) && C() == 229) {
                a0((String) this.f13014n.get(0));
            } else {
                if (z7 || N() != 227) {
                    return null;
                }
                b0((String) this.f13014n.get(0));
            }
            Socket socketCreateSocket = this.f12754f.createSocket();
            socketCreateSocket.connect(new InetSocketAddress(this.f13025y, this.f13024x), this.f12756h);
            long j8 = this.I;
            if (j8 > 0 && !y0(j8)) {
                socketCreateSocket.close();
                return null;
            }
            if (!m.c(S(i7, str))) {
                socketCreateSocket.close();
                return null;
            }
            socketAccept = socketCreateSocket;
        }
        if (!this.H || r(socketAccept)) {
            int i10 = this.f13023w;
            if (i10 >= 0) {
                socketAccept.setSoTimeout(i10);
            }
            return socketAccept;
        }
        InetAddress inetAddress = socketAccept.getInetAddress();
        InetAddress inetAddressL = l();
        socketAccept.close();
        throw new IOException("Host attempting data connection " + inetAddress.getHostAddress() + " is not same as server " + inetAddressL.getHostAddress());
    }

    public boolean e0(String str) {
        return m.a(A(str));
    }

    public boolean f0() {
        return m.a(F());
    }

    @Override // x6.b, w6.d
    public void g() {
        super.g();
        Y();
    }

    public void g0() {
        this.f13022v = 2;
        this.f13025y = null;
        this.f13024x = -1;
    }

    public int i0() {
        return this.K;
    }

    protected String k0(String str) {
        if (!l0()) {
            return str;
        }
        if (str == null) {
            return "-a";
        }
        StringBuilder sb = new StringBuilder(str.length() + 3);
        sb.append("-a ");
        sb.append(str);
        return sb.toString();
    }

    public boolean l0() {
        return this.L;
    }

    public String n0() throws IOException {
        if (this.N == null) {
            if (!m.a(V())) {
                throw new IOException("Unable to determine system type - response: " + H());
            }
            this.N = ((String) this.f13014n.get(r0.size() - 1)).substring(4);
        }
        return this.N;
    }

    public boolean o0(String str) {
        if (p0()) {
            return this.V.containsKey(str.toUpperCase(Locale.ENGLISH));
        }
        return false;
    }

    public l q0(String str, String str2) throws IOException {
        String property;
        if (this.O == null || !this.P.equals(str)) {
            if (str != null) {
                this.O = this.J.b(str);
                this.P = str;
            } else {
                d dVar = this.Q;
                if (dVar != null) {
                    this.O = this.J.a(dVar);
                    this.P = this.Q.e();
                } else {
                    String property2 = System.getProperty("org.apache.commons.net.ftp.systemType");
                    if (property2 == null) {
                        property2 = n0();
                        Properties propertiesM0 = m0();
                        if (propertiesM0 != null && (property = propertiesM0.getProperty(property2)) != null) {
                            property2 = property;
                        }
                    }
                    this.O = this.J.b(property2);
                    this.P = property2;
                }
            }
        }
        return r0(this.O, str2);
    }

    public boolean s0() {
        return this.M;
    }

    public g[] t0() {
        return u0(null);
    }

    public g[] u0(String str) {
        return q0(null, str).a();
    }

    public boolean v0(String str, String str2) {
        X(str);
        if (m.a(this.f13013m)) {
            return true;
        }
        if (m.b(this.f13013m)) {
            return m.a(M(str2));
        }
        return false;
    }

    public boolean w0() {
        return m.a(P());
    }

    public boolean x0(String str) {
        return m.a(K(str));
    }

    public InputStream z0(String str) throws IOException {
        Socket socketD0 = d0(13, str);
        if (socketD0 == null) {
            return null;
        }
        InputStream inputStream = socketD0.getInputStream();
        if (this.D == 0) {
            inputStream = new z6.e(new BufferedInputStream(inputStream, i0()));
        }
        return new z6.f(socketD0, inputStream);
    }
}
