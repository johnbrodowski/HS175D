package k;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import f.e;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class f extends m.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AssetManager f8657c;

    f(AssetManager assetManager, String str, e.a aVar) {
        super(str.replace('\\', '/'), aVar);
        this.f8657c = assetManager;
    }

    @Override // m.a
    public m.a a(String str) {
        String strReplace = str.replace('\\', '/');
        return this.f8929a.getPath().length() == 0 ? new f(this.f8657c, new File(strReplace), this.f8930b) : new f(this.f8657c, new File(this.f8929a, strReplace), this.f8930b);
    }

    @Override // m.a
    public boolean c() {
        if (this.f8930b != e.a.Internal) {
            return super.c();
        }
        String path = this.f8929a.getPath();
        try {
            this.f8657c.open(path).close();
            return true;
        } catch (Exception unused) {
            try {
                return this.f8657c.list(path).length > 0;
            } catch (Exception unused2) {
                return false;
            }
        }
    }

    @Override // m.a
    public File e() {
        return this.f8930b == e.a.Local ? new File(f.f.f7820d.c(), this.f8929a.getPath()) : super.e();
    }

    @Override // m.a
    public long f() {
        if (this.f8930b == e.a.Internal) {
            AssetFileDescriptor assetFileDescriptorOpenFd = null;
            try {
                assetFileDescriptorOpenFd = this.f8657c.openFd(this.f8929a.getPath());
                long length = assetFileDescriptorOpenFd.getLength();
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException unused) {
                }
                return length;
            } catch (IOException unused2) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (Throwable th) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
        return super.f();
    }

    @Override // m.a
    public m.a i() {
        File parentFile = this.f8929a.getParentFile();
        if (parentFile == null) {
            parentFile = this.f8930b == e.a.Absolute ? new File("/") : new File("");
        }
        return new f(this.f8657c, parentFile, this.f8930b);
    }

    @Override // m.a
    public InputStream m() {
        if (this.f8930b != e.a.Internal) {
            return super.m();
        }
        try {
            return this.f8657c.open(this.f8929a.getPath());
        } catch (IOException e8) {
            throw new f0.j("Error reading file: " + this.f8929a + " (" + this.f8930b + ")", e8);
        }
    }

    @Override // m.a
    public m.a s(String str) {
        String strReplace = str.replace('\\', '/');
        if (this.f8929a.getPath().length() != 0) {
            return f.f.f7820d.d(new File(this.f8929a.getParent(), strReplace).getPath(), this.f8930b);
        }
        throw new f0.j("Cannot get the sibling of the root.");
    }

    public AssetFileDescriptor u() {
        AssetManager assetManager = this.f8657c;
        if (assetManager != null) {
            return assetManager.openFd(j());
        }
        return null;
    }

    f(AssetManager assetManager, File file, e.a aVar) {
        super(file, aVar);
        this.f8657c = assetManager;
    }
}
