package u0;

import android.content.Context;
import android.net.Uri;
import l0.j;
import t0.m;
import t0.n;
import t0.q;
import w0.r;

/* JADX INFO: loaded from: classes.dex */
public class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12250a;

    public static class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f12251a;

        public a(Context context) {
            this.f12251a = context;
        }

        @Override // t0.n
        public m b(q qVar) {
            return new d(this.f12251a);
        }
    }

    d(Context context) {
        this.f12250a = context.getApplicationContext();
    }

    private boolean e(j jVar) {
        Long l7 = (Long) jVar.c(r.f12600c);
        return l7 != null && l7.longValue() == -1;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, j jVar) {
        if (n0.b.d(i7, i8) && e(jVar)) {
            return new m.a(new i1.b(uri), n0.c.g(this.f12250a, uri));
        }
        return null;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return n0.b.c(uri);
    }
}
