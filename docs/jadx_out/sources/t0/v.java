package t0;

import android.content.ContentResolver;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class v implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f10727b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10728a;

    public static class a implements n, b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10729a;

        public a(ContentResolver contentResolver) {
            this.f10729a = contentResolver;
        }

        @Override // t0.v.b
        public m0.b a(Uri uri) {
            return new m0.g(this.f10729a, uri);
        }

        @Override // t0.n
        public m b(q qVar) {
            return new v(this);
        }
    }

    public interface b {
        m0.b a(Uri uri);
    }

    public static class c implements n, b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10730a;

        public c(ContentResolver contentResolver) {
            this.f10730a = contentResolver;
        }

        @Override // t0.v.b
        public m0.b a(Uri uri) {
            return new m0.l(this.f10730a, uri);
        }

        @Override // t0.n
        public m b(q qVar) {
            return new v(this);
        }
    }

    public v(b bVar) {
        this.f10728a = bVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(uri), this.f10728a.a(uri));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return f10727b.contains(uri.getScheme());
    }
}
