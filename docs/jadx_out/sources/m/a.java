package m;

import f.e;
import f.f;
import f0.e0;
import f0.j;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected File f8929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e.a f8930b;

    /* JADX INFO: renamed from: m.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0087a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8931a;

        static {
            int[] iArr = new int[e.a.values().length];
            f8931a = iArr;
            try {
                iArr[e.a.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8931a[e.a.Classpath.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8931a[e.a.Absolute.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8931a[e.a.External.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected a(String str, e.a aVar) {
        this.f8930b = aVar;
        this.f8929a = new File(str);
    }

    private int b() {
        int iF = (int) f();
        if (iF != 0) {
            return iF;
        }
        return 512;
    }

    public abstract a a(String str);

    public boolean c() {
        int i7 = C0087a.f8931a[this.f8930b.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                return e().exists();
            }
        } else if (e().exists()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("/");
        sb.append(this.f8929a.getPath().replace('\\', '/'));
        return a.class.getResource(sb.toString()) != null;
    }

    public String d() {
        String name = this.f8929a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public File e() {
        return this.f8930b == e.a.External ? new File(f.f7820d.e(), this.f8929a.getPath()) : this.f8929a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8930b == aVar.f8930b && j().equals(aVar.j());
    }

    public long f() {
        e.a aVar = this.f8930b;
        if (aVar != e.a.Classpath && (aVar != e.a.Internal || this.f8929a.exists())) {
            return e().length();
        }
        InputStream inputStreamM = m();
        try {
            long jAvailable = inputStreamM.available();
            e0.a(inputStreamM);
            return jAvailable;
        } catch (Exception unused) {
            e0.a(inputStreamM);
            return 0L;
        } catch (Throwable th) {
            e0.a(inputStreamM);
            throw th;
        }
    }

    public String g() {
        return this.f8929a.getName();
    }

    public String h() {
        String name = this.f8929a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    public int hashCode() {
        return ((37 + this.f8930b.hashCode()) * 67) + j().hashCode();
    }

    public abstract a i();

    public String j() {
        return this.f8929a.getPath().replace('\\', '/');
    }

    public String k() {
        String strReplace = this.f8929a.getPath().replace('\\', '/');
        int iLastIndexOf = strReplace.lastIndexOf(46);
        return iLastIndexOf == -1 ? strReplace : strReplace.substring(0, iLastIndexOf);
    }

    public BufferedInputStream l(int i7) {
        return new BufferedInputStream(m(), i7);
    }

    public InputStream m() {
        e.a aVar = this.f8930b;
        if (aVar == e.a.Classpath || ((aVar == e.a.Internal && !e().exists()) || (this.f8930b == e.a.Local && !e().exists()))) {
            InputStream resourceAsStream = a.class.getResourceAsStream("/" + this.f8929a.getPath().replace('\\', '/'));
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            throw new j("File not found: " + this.f8929a + " (" + this.f8930b + ")");
        }
        try {
            return new FileInputStream(e());
        } catch (Exception e8) {
            if (e().isDirectory()) {
                throw new j("Cannot open a stream to a directory: " + this.f8929a + " (" + this.f8930b + ")", e8);
            }
            throw new j("Error reading file: " + this.f8929a + " (" + this.f8930b + ")", e8);
        }
    }

    public byte[] n() {
        InputStream inputStreamM = m();
        try {
            try {
                return e0.d(inputStreamM, b());
            } catch (IOException e8) {
                throw new j("Error reading file: " + this, e8);
            }
        } finally {
            e0.a(inputStreamM);
        }
    }

    public String o() {
        return p(null);
    }

    public String p(String str) {
        StringBuilder sb = new StringBuilder(b());
        InputStreamReader inputStreamReader = null;
        try {
            try {
                inputStreamReader = str == null ? new InputStreamReader(m()) : new InputStreamReader(m(), str);
                char[] cArr = new char[256];
                while (true) {
                    int i7 = inputStreamReader.read(cArr);
                    if (i7 == -1) {
                        e0.a(inputStreamReader);
                        return sb.toString();
                    }
                    sb.append(cArr, 0, i7);
                }
            } catch (IOException e8) {
                throw new j("Error reading layout file: " + this, e8);
            }
        } catch (Throwable th) {
            e0.a(inputStreamReader);
            throw th;
        }
    }

    public BufferedReader q(int i7) {
        return new BufferedReader(new InputStreamReader(m()), i7);
    }

    public Reader r(String str) {
        InputStream inputStreamM = m();
        try {
            return new InputStreamReader(inputStreamM, str);
        } catch (UnsupportedEncodingException e8) {
            e0.a(inputStreamM);
            throw new j("Error reading file: " + this, e8);
        }
    }

    public abstract a s(String str);

    public e.a t() {
        return this.f8930b;
    }

    public String toString() {
        return this.f8929a.getPath().replace('\\', '/');
    }

    protected a(File file, e.a aVar) {
        this.f8929a = file;
        this.f8930b = aVar;
    }
}
