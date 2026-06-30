package t0;

import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f10720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f10721b;

    public static class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f10722a;

        public a(Resources resources) {
            this.f10722a = resources;
        }

        @Override // t0.n
        public m b(q qVar) {
            return new r(this.f10722a, qVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class b implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f10723a;

        public b(Resources resources) {
            this.f10723a = resources;
        }

        @Override // t0.n
        public m b(q qVar) {
            return new r(this.f10723a, qVar.d(Uri.class, InputStream.class));
        }
    }

    public r(Resources resources, m mVar) {
        this.f10721b = resources;
        this.f10720a = mVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f10721b.getResourcePackageName(num.intValue()) + '/' + this.f10721b.getResourceTypeName(num.intValue()) + '/' + this.f10721b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e8) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e8);
            return null;
        }
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Integer num, int i7, int i8, l0.j jVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f10720a.a(uriD, i7, i8, jVar);
    }

    @Override // t0.m
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }
}
