package u0;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import l0.j;
import t0.g;
import t0.m;
import t0.n;
import t0.q;

/* JADX INFO: loaded from: classes.dex */
public class b implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f12246b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f12247a;

    public static class a implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new b(qVar.d(g.class, InputStream.class));
        }
    }

    public b(m mVar) {
        this.f12247a = mVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, j jVar) {
        return this.f12247a.a(new g(uri.toString()), i7, i8, jVar);
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return f12246b.contains(uri.getScheme());
    }
}
