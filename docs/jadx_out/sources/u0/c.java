package u0;

import android.content.Context;
import android.net.Uri;
import l0.j;
import t0.m;
import t0.n;
import t0.q;

/* JADX INFO: loaded from: classes.dex */
public class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12248a;

    public static class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f12249a;

        public a(Context context) {
            this.f12249a = context;
        }

        @Override // t0.n
        public m b(q qVar) {
            return new c(this.f12249a);
        }
    }

    public c(Context context) {
        this.f12248a = context.getApplicationContext();
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(Uri uri, int i7, int i8, j jVar) {
        if (n0.b.d(i7, i8)) {
            return new m.a(new i1.b(uri), n0.c.e(this.f12248a, uri));
        }
        return null;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return n0.b.a(uri);
    }
}
