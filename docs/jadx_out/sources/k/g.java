package k;

import android.content.res.AssetManager;
import android.os.Environment;
import f.e;

/* JADX INFO: loaded from: classes.dex */
public class g implements f.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f8658a = Environment.getExternalStorageDirectory().getAbsolutePath() + "/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f8659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AssetManager f8660c;

    public g(AssetManager assetManager, String str) {
        this.f8660c = assetManager;
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        this.f8659b = str;
    }

    @Override // f.e
    public m.a a(String str) {
        return new f(this.f8660c, str, e.a.Internal);
    }

    @Override // f.e
    public m.a b(String str) {
        return new f((AssetManager) null, str, e.a.Local);
    }

    @Override // f.e
    public String c() {
        return this.f8659b;
    }

    @Override // f.e
    public m.a d(String str, e.a aVar) {
        return new f(aVar == e.a.Internal ? this.f8660c : null, str, aVar);
    }

    @Override // f.e
    public String e() {
        return this.f8658a;
    }
}
