package t0;

import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class u implements m {

    public static class a implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new u();
        }
    }

    @Override // t0.m
    public m.a a(Object obj, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(obj), new b(obj));
    }

    @Override // t0.m
    public boolean b(Object obj) {
        return true;
    }

    private static class b implements m0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10726a;

        public b(Object obj) {
            this.f10726a = obj;
        }

        @Override // m0.b
        public Class a() {
            return this.f10726a.getClass();
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            aVar.e(this.f10726a);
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
