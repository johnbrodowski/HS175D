package m0;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import m0.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f8952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f8953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f8954c;

    public j(ContentResolver contentResolver, Uri uri) {
        this.f8953b = contentResolver;
        this.f8952a = uri;
    }

    @Override // m0.b
    public void b() {
        Object obj = this.f8954c;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(Object obj);

    @Override // m0.b
    public final void d(i0.g gVar, b.a aVar) {
        try {
            Object objE = e(this.f8952a, this.f8953b);
            this.f8954c = objE;
            aVar.e(objE);
        } catch (FileNotFoundException e8) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e8);
            }
            aVar.c(e8);
        }
    }

    protected abstract Object e(Uri uri, ContentResolver contentResolver);

    @Override // m0.b
    public l0.a f() {
        return l0.a.LOCAL;
    }

    @Override // m0.b
    public void cancel() {
    }
}
