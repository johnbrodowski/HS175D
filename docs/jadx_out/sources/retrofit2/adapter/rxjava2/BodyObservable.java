package retrofit2.adapter.rxjava2;

import c6.a;
import i5.l;
import i5.r;
import l5.b;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
final class BodyObservable<T> extends l {
    private final l upstream;

    private static class BodyObserver<R> implements r {
        private final r observer;
        private boolean terminated;

        BodyObserver(r rVar) {
            this.observer = rVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            a.s(assertionError);
        }

        @Override // i5.r
        public void onSubscribe(b bVar) {
            this.observer.onSubscribe(bVar);
        }

        @Override // i5.r
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.observer.onNext(response.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                m5.b.b(th);
                a.s(new m5.a(httpException, th));
            }
        }
    }

    BodyObservable(l lVar) {
        this.upstream = lVar;
    }

    @Override // i5.l
    protected void subscribeActual(r rVar) {
        this.upstream.subscribe(new BodyObserver(rVar));
    }
}
