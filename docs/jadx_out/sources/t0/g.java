package t0;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g implements l0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f10667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f10668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f10671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f10672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10673h;

    public g(URL url) {
        this(url, h.f10675b);
    }

    private byte[] d() {
        if (this.f10672g == null) {
            this.f10672g = c().getBytes(l0.h.f8881a);
        }
        return this.f10672g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f10670e)) {
            String string = this.f10669d;
            if (TextUtils.isEmpty(string)) {
                string = this.f10668c.toString();
            }
            this.f10670e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%");
        }
        return this.f10670e;
    }

    private URL g() {
        if (this.f10671f == null) {
            this.f10671f = new URL(f());
        }
        return this.f10671f;
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f10669d;
        return str != null ? str : this.f10668c.toString();
    }

    public Map e() {
        return this.f10667b.a();
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f10667b.equals(gVar.f10667b);
    }

    public URL h() {
        return g();
    }

    @Override // l0.h
    public int hashCode() {
        if (this.f10673h == 0) {
            int iHashCode = c().hashCode();
            this.f10673h = iHashCode;
            this.f10673h = (iHashCode * 31) + this.f10667b.hashCode();
        }
        return this.f10673h;
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.f10675b);
    }

    public g(URL url, h hVar) {
        this.f10668c = (URL) j1.h.d(url);
        this.f10669d = null;
        this.f10667b = (h) j1.h.d(hVar);
    }

    public g(String str, h hVar) {
        this.f10668c = null;
        this.f10669d = j1.h.b(str);
        this.f10667b = (h) j1.h.d(hVar);
    }
}
