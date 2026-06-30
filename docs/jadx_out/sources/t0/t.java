package t0;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class t implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f10725a;

    public static class a implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new t(qVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class b implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new t(qVar.d(Uri.class, InputStream.class));
        }
    }

    public t(m mVar) {
        this.f10725a = mVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("/")) {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(String str, int i7, int i8, l0.j jVar) {
        Uri uriE = e(str);
        if (uriE == null) {
            return null;
        }
        return this.f10725a.a(uriE, i7, i8, jVar);
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(String str) {
        return true;
    }
}
