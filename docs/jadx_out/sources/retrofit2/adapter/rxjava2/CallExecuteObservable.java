package retrofit2.adapter.rxjava2;

import c6.a;
import i5.l;
import i5.r;
import l5.b;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
final class CallExecuteObservable<T> extends l {
    private final Call<T> originalCall;

    private static final class CallDisposable implements b {
        private final Call<?> call;

        CallDisposable(Call<?> call) {
            this.call = call;
        }

        @Override // l5.b
        public void dispose() {
            this.call.cancel();
        }

        public boolean isDisposed() {
            return this.call.isCanceled();
        }
    }

    CallExecuteObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // i5.l
    protected void subscribeActual(r rVar) {
        Call<T> callClone = this.originalCall.clone();
        rVar.onSubscribe(new CallDisposable(callClone));
        boolean z7 = false;
        try {
            Response<T> responseExecute = callClone.execute();
            if (!callClone.isCanceled()) {
                rVar.onNext(responseExecute);
            }
            if (callClone.isCanceled()) {
                return;
            }
            try {
                rVar.onComplete();
            } catch (Throwable th) {
                th = th;
                z7 = true;
                m5.b.b(th);
                if (z7) {
                    a.s(th);
                    return;
                }
                if (callClone.isCanceled()) {
                    return;
                }
                try {
                    rVar.onError(th);
                } catch (Throwable th2) {
                    m5.b.b(th2);
                    a.s(new m5.a(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
