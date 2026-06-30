package x;

import n.l;

/* JADX INFO: loaded from: classes.dex */
public interface j {

    public static class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g.d f12786a;

        public a(g.d dVar) {
            this.f12786a = dVar;
        }

        @Override // x.j
        public l a(String str) {
            return (l) this.f12786a.j(str, l.class);
        }
    }

    l a(String str);
}
