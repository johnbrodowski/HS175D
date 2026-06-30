package rx.observables;

import rx.Observable;
import rx.Subscriber;

/* JADX INFO: loaded from: classes2.dex */
public class GroupedObservable<K, T> extends Observable<T> {
    private final K key;

    protected GroupedObservable(K k7, Observable.OnSubscribe<T> onSubscribe) {
        super(onSubscribe);
        this.key = k7;
    }

    public static <K, T> GroupedObservable<K, T> create(K k7, Observable.OnSubscribe<T> onSubscribe) {
        return new GroupedObservable<>(k7, onSubscribe);
    }

    public static <K, T> GroupedObservable<K, T> from(K k7, final Observable<T> observable) {
        return new GroupedObservable<>(k7, new Observable.OnSubscribe<T>() { // from class: rx.observables.GroupedObservable.1
            @Override // rx.functions.Action1
            public void call(Subscriber<? super T> subscriber) {
                observable.unsafeSubscribe(subscriber);
            }
        });
    }

    public K getKey() {
        return this.key;
    }
}
