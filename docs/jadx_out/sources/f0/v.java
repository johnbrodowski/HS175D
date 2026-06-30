package f0;

import f0.t;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class v extends t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final f0.a f8044s;

    public static class a extends t.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private f0.a f8045g;

        public a(v vVar) {
            super(vVar);
            this.f8045g = vVar.f8044s;
        }

        @Override // f0.t.a, f0.t.d
        public void b() {
            this.f8024c = 0;
            this.f8022a = this.f8023b.f8002a > 0;
        }

        @Override // f0.t.a, java.util.Iterator
        /* JADX INFO: renamed from: d */
        public t.b next() {
            if (!this.f8022a) {
                throw new NoSuchElementException();
            }
            if (!this.f8026e) {
                throw new j("#iterator() cannot be used nested.");
            }
            this.f8019f.f8020a = this.f8045g.get(this.f8024c);
            t.b bVar = this.f8019f;
            bVar.f8021b = this.f8023b.d(bVar.f8020a);
            int i7 = this.f8024c + 1;
            this.f8024c = i7;
            this.f8022a = i7 < this.f8023b.f8002a;
            return this.f8019f;
        }

        @Override // f0.t.a, f0.t.d, java.util.Iterator
        public void remove() {
            if (this.f8025d < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            this.f8023b.o(this.f8019f.f8020a);
            this.f8024c--;
        }
    }

    public static class b extends t.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f0.a f8046f;

        public b(v vVar) {
            super(vVar);
            this.f8046f = vVar.f8044s;
        }

        @Override // f0.t.c, f0.t.d
        public void b() {
            this.f8024c = 0;
            this.f8022a = this.f8023b.f8002a > 0;
        }

        @Override // f0.t.c, java.util.Iterator
        public Object next() {
            if (!this.f8022a) {
                throw new NoSuchElementException();
            }
            if (!this.f8026e) {
                throw new j("#iterator() cannot be used nested.");
            }
            Object obj = this.f8046f.get(this.f8024c);
            int i7 = this.f8024c;
            this.f8025d = i7;
            int i8 = i7 + 1;
            this.f8024c = i8;
            this.f8022a = i8 < this.f8023b.f8002a;
            return obj;
        }

        @Override // f0.t.c, f0.t.d, java.util.Iterator
        public void remove() {
            if (this.f8025d < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            ((v) this.f8023b).u(this.f8024c - 1);
            this.f8024c = this.f8025d;
            this.f8025d = -1;
        }
    }

    public static class c extends t.e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f0.a f8047f;

        public c(v vVar) {
            super(vVar);
            this.f8047f = vVar.f8044s;
        }

        @Override // f0.t.e, f0.t.d
        public void b() {
            this.f8024c = 0;
            this.f8022a = this.f8023b.f8002a > 0;
        }

        @Override // f0.t.e, java.util.Iterator
        public Object next() {
            if (!this.f8022a) {
                throw new NoSuchElementException();
            }
            if (!this.f8026e) {
                throw new j("#iterator() cannot be used nested.");
            }
            Object objD = this.f8023b.d(this.f8047f.get(this.f8024c));
            int i7 = this.f8024c;
            this.f8025d = i7;
            int i8 = i7 + 1;
            this.f8024c = i8;
            this.f8022a = i8 < this.f8023b.f8002a;
            return objD;
        }

        @Override // f0.t.e, f0.t.d, java.util.Iterator
        public void remove() {
            int i7 = this.f8025d;
            if (i7 < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            ((v) this.f8023b).u(i7);
            this.f8024c = this.f8025d;
            this.f8025d = -1;
        }
    }

    public v(int i7) {
        super(i7);
        this.f8044s = new f0.a(this.f8005d);
    }

    @Override // f0.t
    public t.a c() {
        if (d.f7871a) {
            return new t.a(this);
        }
        if (this.f8013l == null) {
            this.f8013l = new a(this);
            this.f8014m = new a(this);
        }
        t.a aVar = this.f8013l;
        if (aVar.f8026e) {
            this.f8014m.b();
            t.a aVar2 = this.f8014m;
            aVar2.f8026e = true;
            this.f8013l.f8026e = false;
            return aVar2;
        }
        aVar.b();
        t.a aVar3 = this.f8013l;
        aVar3.f8026e = true;
        this.f8014m.f8026e = false;
        return aVar3;
    }

    @Override // f0.t
    public void clear() {
        this.f8044s.clear();
        super.clear();
    }

    @Override // f0.t, java.lang.Iterable
    /* JADX INFO: renamed from: i */
    public t.a iterator() {
        return c();
    }

    @Override // f0.t
    public t.c j() {
        if (d.f7871a) {
            return new t.c(this);
        }
        if (this.f8017p == null) {
            this.f8017p = new b(this);
            this.f8018q = new b(this);
        }
        t.c cVar = this.f8017p;
        if (cVar.f8026e) {
            this.f8018q.b();
            t.c cVar2 = this.f8018q;
            cVar2.f8026e = true;
            this.f8017p.f8026e = false;
            return cVar2;
        }
        cVar.b();
        t.c cVar3 = this.f8017p;
        cVar3.f8026e = true;
        this.f8018q.f8026e = false;
        return cVar3;
    }

    @Override // f0.t
    public Object l(Object obj, Object obj2) {
        if (!a(obj)) {
            this.f8044s.a(obj);
        }
        return super.l(obj, obj2);
    }

    @Override // f0.t
    public Object o(Object obj) {
        this.f8044s.h(obj, false);
        return super.o(obj);
    }

    @Override // f0.t
    public t.e t() {
        if (d.f7871a) {
            return new t.e(this);
        }
        if (this.f8015n == null) {
            this.f8015n = new c(this);
            this.f8016o = new c(this);
        }
        t.e eVar = this.f8015n;
        if (eVar.f8026e) {
            this.f8016o.b();
            t.e eVar2 = this.f8016o;
            eVar2.f8026e = true;
            this.f8015n.f8026e = false;
            return eVar2;
        }
        eVar.b();
        t.e eVar3 = this.f8015n;
        eVar3.f8026e = true;
        this.f8016o.f8026e = false;
        return eVar3;
    }

    @Override // f0.t
    public String toString() {
        if (this.f8002a == 0) {
            return "{}";
        }
        f0 f0Var = new f0(32);
        f0Var.append('{');
        f0.a aVar = this.f8044s;
        int i7 = aVar.f7834b;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj = aVar.get(i8);
            if (i8 > 0) {
                f0Var.n(", ");
            }
            f0Var.m(obj);
            f0Var.append('=');
            f0Var.m(d(obj));
        }
        f0Var.append('}');
        return f0Var.toString();
    }

    public Object u(int i7) {
        return super.o(this.f8044s.g(i7));
    }
}
