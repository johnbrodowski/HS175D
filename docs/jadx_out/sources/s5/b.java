package s5;

import i5.l;
import i5.r;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i5.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f10569b;

    public b(l lVar) {
        this.f10569b = lVar;
    }

    @Override // i5.f
    protected void h(b7.b bVar) {
        this.f10569b.subscribe(new a(bVar));
    }

    static class a implements r, b7.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b7.b f10570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l5.b f10571b;

        a(b7.b bVar) {
            this.f10570a = bVar;
        }

        @Override // b7.c
        public void cancel() {
            this.f10571b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f10570a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f10570a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f10570a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f10571b = bVar;
            this.f10570a.b(this);
        }

        @Override // b7.c
        public void request(long j7) {
        }
    }
}
