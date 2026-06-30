package n0;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import i0.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import m0.b;

/* JADX INFO: loaded from: classes.dex */
public class c implements m0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f9188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f9189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f9190c;

    static class a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f9191b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f9192a;

        a(ContentResolver contentResolver) {
            this.f9192a = contentResolver;
        }

        @Override // n0.d
        public Cursor a(Uri uri) {
            return this.f9192a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f9191b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f9193b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f9194a;

        b(ContentResolver contentResolver) {
            this.f9194a = contentResolver;
        }

        @Override // n0.d
        public Cursor a(Uri uri) {
            return this.f9194a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f9193b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    c(Uri uri, e eVar) {
        this.f9188a = uri;
        this.f9189b = eVar;
    }

    private static c c(Context context, Uri uri, d dVar) {
        return new c(uri, new e(i0.c.b(context).i().d(), dVar, i0.c.b(context).d(), context.getContentResolver()));
    }

    public static c e(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws FileNotFoundException {
        InputStream inputStreamB = this.f9189b.b(this.f9188a);
        int iA = inputStreamB != null ? this.f9189b.a(this.f9188a) : -1;
        return iA != -1 ? new m0.e(inputStreamB, iA) : inputStreamB;
    }

    @Override // m0.b
    public Class a() {
        return InputStream.class;
    }

    @Override // m0.b
    public void b() {
        InputStream inputStream = this.f9190c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // m0.b
    public void d(g gVar, b.a aVar) {
        try {
            InputStream inputStreamH = h();
            this.f9190c = inputStreamH;
            aVar.e(inputStreamH);
        } catch (FileNotFoundException e8) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e8);
            }
            aVar.c(e8);
        }
    }

    @Override // m0.b
    public l0.a f() {
        return l0.a.LOCAL;
    }

    @Override // m0.b
    public void cancel() {
    }
}
