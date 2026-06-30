package n0;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import l0.g;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f9195f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f9197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.b f9198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentResolver f9199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f9200e;

    public e(List list, d dVar, p0.b bVar, ContentResolver contentResolver) {
        this(list, f9195f, dVar, bVar, contentResolver);
    }

    public int a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f9199d.openInputStream(uri);
                int iA = g.a(this.f9200e, inputStreamOpenInputStream, this.f9198c);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iA;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException | NullPointerException e8) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e8);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        }
    }

    public InputStream b(Uri uri) throws FileNotFoundException {
        Cursor cursorA = this.f9197b.a(uri);
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    String string = cursorA.getString(0);
                    if (TextUtils.isEmpty(string)) {
                        return null;
                    }
                    File fileB = this.f9196a.b(string);
                    Uri uriFromFile = (!this.f9196a.a(fileB) || this.f9196a.c(fileB) <= 0) ? null : Uri.fromFile(fileB);
                    if (uriFromFile == null) {
                        return null;
                    }
                    try {
                        return this.f9199d.openInputStream(uriFromFile);
                    } catch (NullPointerException e8) {
                        throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uriFromFile).initCause(e8));
                    }
                }
            } finally {
                cursorA.close();
            }
        }
        if (cursorA != null) {
        }
        return null;
    }

    public e(List list, a aVar, d dVar, p0.b bVar, ContentResolver contentResolver) {
        this.f9196a = aVar;
        this.f9197b = dVar;
        this.f9198c = bVar;
        this.f9199d = contentResolver;
        this.f9200e = list;
    }
}
