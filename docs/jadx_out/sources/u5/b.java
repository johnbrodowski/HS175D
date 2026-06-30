package u5;

import i5.l;
import i5.r;
import i5.u;
import i5.v;
import o5.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f12324a;

    static final class a implements u, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r f12325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f12326b;

        a(r rVar) {
            this.f12325a = rVar;
        }

        @Override // i5.u
        public void a(Object obj) {
            this.f12325a.onNext(obj);
            this.f12325a.onComplete();
        }

        @Override // l5.b
        public void dispose() {
            this.f12326b.dispose();
        }

        @Override // i5.u, i5.c, i5.i
        public void onError(Throwable th) {
            this.f12325a.onError(th);
        }

        @Override // i5.u, i5.c, i5.i
        public void onSubscribe(l5.b bVar) {
            if (d.h(this.f12326b, bVar)) {
                this.f12326b = bVar;
                this.f12325a.onSubscribe(this);
            }
        }
    }

    public b(v vVar) {
        this.f12324a = vVar;
    }

    @Override // i5.l
    public void subscribeActual(r rVar) {
        this.f12324a.a(new a(rVar));
    }
}
