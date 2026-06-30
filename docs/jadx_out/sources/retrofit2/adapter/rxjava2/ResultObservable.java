package retrofit2.adapter.rxjava2;

import c6.a;
import i5.l;
import i5.r;
import m5.b;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
final class ResultObservable<T> extends l {
    private final l upstream;

    private static class ResultObserver<R> implements r {
        private final r observer;

        ResultObserver(r rVar) {
            this.observer = rVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.observer.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            try {
                this.observer.onNext(Result.error(th));
                this.observer.onComplete();
            } catch (Throwable th2) {
                try {
                    this.observer.onError(th2);
                } catch (Throwable th3) {
                    b.b(th3);
                    a.s(new m5.a(th2, th3));
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.observer.onSubscribe(bVar);
        }

        @Override // i5.r
        public void onNext(Response<R> response) {
            this.observer.onNext(Result.response(response));
        }
    }

    ResultObservable(l lVar) {
        this.upstream = lVar;
    }

    @Override // i5.l
    protected void subscribeActual(r rVar) {
        this.upstream.subscribe(new ResultObserver(rVar));
    }
}
