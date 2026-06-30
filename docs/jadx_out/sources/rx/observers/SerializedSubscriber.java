package rx.observers;

import rx.Observer;
import rx.Subscriber;

/* JADX INFO: loaded from: classes2.dex */
public class SerializedSubscriber<T> extends Subscriber<T> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Observer<T> f10463s;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, true);
    }

    @Override // rx.Observer
    public void onCompleted() {
        this.f10463s.onCompleted();
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        this.f10463s.onError(th);
    }

    @Override // rx.Observer
    public void onNext(T t7) {
        this.f10463s.onNext(t7);
    }

    public SerializedSubscriber(Subscriber<? super T> subscriber, boolean z7) {
        super(subscriber, z7);
        this.f10463s = new SerializedObserver(subscriber);
    }
}
