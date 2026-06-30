package u5;

import i5.t;
import i5.u;
import i5.v;
import n5.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f12320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f12321b;

    /* JADX INFO: renamed from: u5.a$a, reason: collision with other inner class name */
    static final class C0157a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u f12322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n f12323b;

        C0157a(u uVar, n nVar) {
            this.f12322a = uVar;
            this.f12323b = nVar;
        }

        @Override // i5.u
        public void a(Object obj) {
            try {
                this.f12322a.a(this.f12323b.apply(obj));
            } catch (Throwable th) {
                m5.b.b(th);
                onError(th);
            }
        }

        @Override // i5.u, i5.c, i5.i
        public void onError(Throwable th) {
            this.f12322a.onError(th);
        }

        @Override // i5.u, i5.c, i5.i
        public void onSubscribe(l5.b bVar) {
            this.f12322a.onSubscribe(bVar);
        }
    }

    public a(v vVar, n nVar) {
        this.f12320a = vVar;
        this.f12321b = nVar;
    }

    @Override // i5.t
    protected void e(u uVar) {
        this.f12320a.a(new C0157a(uVar, this.f12321b));
    }
}
