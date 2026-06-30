package p3;

import android.util.Log;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f10053i = "GLThreadManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q3.c f10060g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10054a = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10061h = true;

    private void b() {
        if (this.f10055b) {
            return;
        }
        this.f10056c = 131072;
        this.f10058e = true;
        if (this.f10061h) {
            Log.w(f10053i, "checkGLESVersion mGLESVersion = " + this.f10056c + " mMultipleGLESContextsAllowed = " + this.f10058e);
        }
        this.f10055b = true;
    }

    public synchronized void a(GL10 gl10) {
        try {
            if (!this.f10057d) {
                b();
                String strGlGetString = gl10.glGetString(7937);
                if (this.f10056c < 131072) {
                    this.f10058e = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                    notifyAll();
                }
                this.f10059f = !this.f10058e;
                if (this.f10061h) {
                    Log.w(f10053i, "checkGLDriver renderer = \"" + strGlGetString + "\" multipleContextsAllowed = " + this.f10058e + " mLimitedGLESContexts = " + this.f10059f);
                }
                this.f10057d = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void c(q3.c cVar) {
        if (this.f10060g == cVar) {
            this.f10060g = null;
        }
        notifyAll();
    }

    public synchronized void d(q3.c cVar) {
        try {
            if (this.f10054a) {
                Log.i("EGLARThread", "exiting tid=" + cVar.getId());
            }
            cVar.f10313b = true;
            if (this.f10060g == cVar) {
                this.f10060g = null;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
