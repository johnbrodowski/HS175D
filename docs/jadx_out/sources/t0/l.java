package t0;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j1.e f10690a;

    class a extends j1.e {
        a(int i7) {
            super(i7);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // j1.e
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f10692d = j1.i.d(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f10695c;

        private b() {
        }

        static b a(Object obj, int i7, int i8) {
            b bVar;
            Queue queue = f10692d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i7, i8);
            return bVar;
        }

        private void b(Object obj, int i7, int i8) {
            this.f10695c = obj;
            this.f10694b = i7;
            this.f10693a = i8;
        }

        public void c() {
            Queue queue = f10692d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f10694b == bVar.f10694b && this.f10693a == bVar.f10693a && this.f10695c.equals(bVar.f10695c);
        }

        public int hashCode() {
            return (((this.f10693a * 31) + this.f10694b) * 31) + this.f10695c.hashCode();
        }
    }

    public l(int i7) {
        this.f10690a = new a(i7);
    }

    public Object a(Object obj, int i7, int i8) {
        b bVarA = b.a(obj, i7, i8);
        Object objG = this.f10690a.g(bVarA);
        bVarA.c();
        return objG;
    }

    public void b(Object obj, int i7, int i8, Object obj2) {
        this.f10690a.k(b.a(obj, i7, i8), obj2);
    }
}
