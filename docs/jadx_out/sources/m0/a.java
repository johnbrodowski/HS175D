package m0;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import m0.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f8933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f8934c;

    public a(AssetManager assetManager, String str) {
        this.f8933b = assetManager;
        this.f8932a = str;
    }

    @Override // m0.b
    public void b() {
        Object obj = this.f8934c;
        if (obj == null) {
            return;
        }
        try {
            c(obj);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(Object obj);

    @Override // m0.b
    public void d(i0.g gVar, b.a aVar) {
        try {
            Object objE = e(this.f8933b, this.f8932a);
            this.f8934c = objE;
            aVar.e(objE);
        } catch (IOException e8) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e8);
            }
            aVar.c(e8);
        }
    }

    protected abstract Object e(AssetManager assetManager, String str);

    @Override // m0.b
    public l0.a f() {
        return l0.a.LOCAL;
    }

    @Override // m0.b
    public void cancel() {
    }
}
