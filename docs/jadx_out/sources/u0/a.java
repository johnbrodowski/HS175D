package u0;

import l0.i;
import l0.j;
import m0.h;
import t0.g;
import t0.l;
import t0.m;
import t0.n;
import t0.q;

/* JADX INFO: loaded from: classes.dex */
public class a implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f12243b = i.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f12244a;

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    public static class C0154a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f12245a = new l(500);

        @Override // t0.n
        public m b(q qVar) {
            return new a(this.f12245a);
        }
    }

    public a(l lVar) {
        this.f12244a = lVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(g gVar, int i7, int i8, j jVar) {
        l lVar = this.f12244a;
        if (lVar != null) {
            g gVar2 = (g) lVar.a(gVar, 0, 0);
            if (gVar2 == null) {
                this.f12244a.b(gVar, 0, 0, gVar);
            } else {
                gVar = gVar2;
            }
        }
        return new m.a(gVar, new h(gVar, ((Integer) jVar.c(f12243b)).intValue()));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(g gVar) {
        return true;
    }
}
