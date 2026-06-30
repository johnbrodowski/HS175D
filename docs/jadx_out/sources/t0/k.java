package t0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10685a;

    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10686a;

        public a(Context context) {
            this.f10686a = context;
        }

        @Override // t0.n
        public m b(q qVar) {
            return new k(this.f10686a);
        }
    }

    k(Context context) {
        this.f10685a = context;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(uri), new b(this.f10685a, uri));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return n0.b.b(uri);
    }

    private static class b implements m0.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f10687c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f10689b;

        b(Context context, Uri uri) {
            this.f10688a = context;
            this.f10689b = uri;
        }

        @Override // m0.b
        public Class a() {
            return File.class;
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            Cursor cursorQuery = this.f10688a.getContentResolver().query(this.f10689b, f10687c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.e(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f10689b));
        }

        @Override // m0.b
        public l0.a f() {
            return l0.a.LOCAL;
        }

        @Override // m0.b
        public void b() {
        }

        @Override // m0.b
        public void cancel() {
        }
    }
}
