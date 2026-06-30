package u0;

import java.io.InputStream;
import java.net.URL;
import l0.j;
import t0.g;
import t0.m;
import t0.n;
import t0.q;

/* JADX INFO: loaded from: classes.dex */
public class e implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f12252a;

    public static class a implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new e(qVar.d(g.class, InputStream.class));
        }
    }

    public e(m mVar) {
        this.f12252a = mVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(URL url, int i7, int i8, j jVar) {
        return this.f12252a.a(new g(url), i7, i8, jVar);
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(URL url) {
        return true;
    }
}
