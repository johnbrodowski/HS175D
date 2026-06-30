package t0;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class w implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f10731b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f10732a;

    public static class a implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new w(qVar.d(g.class, InputStream.class));
        }
    }

    public w(m mVar) {
        this.f10732a = mVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, l0.j jVar) {
        return this.f10732a.a(new g(uri.toString()), i7, i8, jVar);
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return f10731b.contains(uri.getScheme());
    }
}
