package q0;

import android.util.Log;
import j0.a;
import java.io.File;
import java.io.IOException;
import q0.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static e f10237f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f10239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10240c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j0.a f10242e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f10241d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f10238a = new j();

    protected e(File file, int i7) {
        this.f10239b = file;
        this.f10240c = i7;
    }

    public static synchronized a c(File file, int i7) {
        try {
            if (f10237f == null) {
                f10237f = new e(file, i7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10237f;
    }

    private synchronized j0.a d() {
        try {
            if (this.f10242e == null) {
                this.f10242e = j0.a.q(this.f10239b, 1, 1, this.f10240c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10242e;
    }

    @Override // q0.a
    public void a(l0.h hVar, a.b bVar) {
        j0.a aVarD;
        this.f10241d.a(hVar);
        try {
            String strB = this.f10238a.b(hVar);
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + hVar);
            }
            try {
                aVarD = d();
            } catch (IOException e8) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e8);
                }
            }
            if (aVarD.o(strB) != null) {
                return;
            }
            a.c cVarM = aVarD.m(strB);
            if (cVarM == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strB);
            }
            try {
                if (bVar.a(cVarM.f(0))) {
                    cVarM.e();
                }
                cVarM.b();
            } catch (Throwable th) {
                cVarM.b();
                throw th;
            }
        } finally {
            this.f10241d.b(hVar);
        }
    }

    @Override // q0.a
    public File b(l0.h hVar) {
        String strB = this.f10238a.b(hVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + hVar);
        }
        try {
            a.e eVarO = d().o(strB);
            if (eVarO != null) {
                return eVarO.a(0);
            }
            return null;
        } catch (IOException e8) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e8);
            return null;
        }
    }
}
