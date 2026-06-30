package rx.observables;

import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Observer;
import rx.Producer;
import rx.Subscriber;
import rx.Subscription;
import rx.annotations.Experimental;
import rx.exceptions.OnErrorNotImplementedException;
import rx.functions.Action0;
import rx.functions.Action1;
import rx.functions.Actions;
import rx.functions.Func1;
import rx.internal.operators.BlockingOperatorLatest;
import rx.internal.operators.BlockingOperatorMostRecent;
import rx.internal.operators.BlockingOperatorNext;
import rx.internal.operators.BlockingOperatorToFuture;
import rx.internal.operators.BlockingOperatorToIterator;
import rx.internal.operators.NotificationLite;
import rx.internal.util.BlockingUtils;
import rx.internal.util.UtilityFunctions;
import rx.subscriptions.Subscriptions;

/* JADX INFO: loaded from: classes2.dex */
public final class BlockingObservable<T> {
    static final Object ON_START = new Object();
    static final Object SET_PRODUCER = new Object();
    static final Object UNSUBSCRIBE = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Observable<? extends T> f10462o;

    private BlockingObservable(Observable<? extends T> observable) {
        this.f10462o = observable;
    }

    private T blockForSingle(Observable<? extends T> observable) {
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicReference atomicReference2 = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        BlockingUtils.awaitForComplete(countDownLatch, observable.subscribe((Subscriber<? super Object>) new Subscriber<T>() { // from class: rx.observables.BlockingObservable.3
            @Override // rx.Observer
            public void onCompleted() {
                countDownLatch.countDown();
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                atomicReference2.set(th);
                countDownLatch.countDown();
            }

            @Override // rx.Observer
            public void onNext(T t7) {
                atomicReference.set(t7);
            }
        }));
        if (atomicReference2.get() == null) {
            return (T) atomicReference.get();
        }
        if (atomicReference2.get() instanceof RuntimeException) {
            throw ((RuntimeException) atomicReference2.get());
        }
        throw new RuntimeException((Throwable) atomicReference2.get());
    }

    public static <T> BlockingObservable<T> from(Observable<? extends T> observable) {
        return new BlockingObservable<>(observable);
    }

    public T first() {
        return blockForSingle(this.f10462o.first());
    }

    public T firstOrDefault(T t7) {
        return blockForSingle(this.f10462o.map(UtilityFunctions.identity()).firstOrDefault(t7));
    }

    public void forEach(final Action1<? super T> action1) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicReference atomicReference = new AtomicReference();
        BlockingUtils.awaitForComplete(countDownLatch, this.f10462o.subscribe((Subscriber<? super Object>) new Subscriber<T>() { // from class: rx.observables.BlockingObservable.1
            @Override // rx.Observer
            public void onCompleted() {
                countDownLatch.countDown();
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                atomicReference.set(th);
                countDownLatch.countDown();
            }

            @Override // rx.Observer
            public void onNext(T t7) {
                action1.call(t7);
            }
        }));
        if (atomicReference.get() != null) {
            if (!(atomicReference.get() instanceof RuntimeException)) {
                throw new RuntimeException((Throwable) atomicReference.get());
            }
            throw ((RuntimeException) atomicReference.get());
        }
    }

    public Iterator<T> getIterator() {
        return BlockingOperatorToIterator.toIterator(this.f10462o);
    }

    public T last() {
        return blockForSingle(this.f10462o.last());
    }

    public T lastOrDefault(T t7) {
        return blockForSingle(this.f10462o.map(UtilityFunctions.identity()).lastOrDefault(t7));
    }

    public Iterable<T> latest() {
        return BlockingOperatorLatest.latest(this.f10462o);
    }

    public Iterable<T> mostRecent(T t7) {
        return BlockingOperatorMostRecent.mostRecent(this.f10462o, t7);
    }

    public Iterable<T> next() {
        return BlockingOperatorNext.next(this.f10462o);
    }

    public T single() {
        return blockForSingle(this.f10462o.single());
    }

    public T singleOrDefault(T t7) {
        return blockForSingle(this.f10462o.map(UtilityFunctions.identity()).singleOrDefault(t7));
    }

    @Experimental
    public void subscribe() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Throwable[] thArr = {null};
        BlockingUtils.awaitForComplete(countDownLatch, this.f10462o.subscribe((Subscriber<? super Object>) new Subscriber<T>() { // from class: rx.observables.BlockingObservable.4
            @Override // rx.Observer
            public void onCompleted() {
                countDownLatch.countDown();
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                thArr[0] = th;
                countDownLatch.countDown();
            }

            @Override // rx.Observer
            public void onNext(T t7) {
            }
        }));
        Throwable th = thArr[0];
        if (th != null) {
            if (!(th instanceof RuntimeException)) {
                throw new RuntimeException(th);
            }
            throw ((RuntimeException) th);
        }
    }

    public Future<T> toFuture() {
        return BlockingOperatorToFuture.toFuture(this.f10462o);
    }

    public Iterable<T> toIterable() {
        return new Iterable<T>() { // from class: rx.observables.BlockingObservable.2
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                return BlockingObservable.this.getIterator();
            }
        };
    }

    public T first(Func1<? super T, Boolean> func1) {
        return blockForSingle(this.f10462o.first(func1));
    }

    public T firstOrDefault(T t7, Func1<? super T, Boolean> func1) {
        return blockForSingle(this.f10462o.filter(func1).map(UtilityFunctions.identity()).firstOrDefault(t7));
    }

    public T last(Func1<? super T, Boolean> func1) {
        return blockForSingle(this.f10462o.last(func1));
    }

    public T lastOrDefault(T t7, Func1<? super T, Boolean> func1) {
        return blockForSingle(this.f10462o.filter(func1).map(UtilityFunctions.identity()).lastOrDefault(t7));
    }

    public T single(Func1<? super T, Boolean> func1) {
        return blockForSingle(this.f10462o.single(func1));
    }

    public T singleOrDefault(T t7, Func1<? super T, Boolean> func1) {
        return blockForSingle(this.f10462o.filter(func1).map(UtilityFunctions.identity()).singleOrDefault(t7));
    }

    @Experimental
    public void subscribe(Observer<? super T> observer) {
        Object objPoll;
        final NotificationLite notificationLiteInstance = NotificationLite.instance();
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        Subscription subscriptionSubscribe = this.f10462o.subscribe((Subscriber<? super Object>) new Subscriber<T>() { // from class: rx.observables.BlockingObservable.5
            @Override // rx.Observer
            public void onCompleted() {
                linkedBlockingQueue.offer(notificationLiteInstance.completed());
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                linkedBlockingQueue.offer(notificationLiteInstance.error(th));
            }

            @Override // rx.Observer
            public void onNext(T t7) {
                linkedBlockingQueue.offer(notificationLiteInstance.next(t7));
            }
        });
        do {
            try {
                try {
                    objPoll = linkedBlockingQueue.poll();
                    if (objPoll == null) {
                        objPoll = linkedBlockingQueue.take();
                    }
                } catch (InterruptedException e8) {
                    Thread.currentThread().interrupt();
                    observer.onError(e8);
                    subscriptionSubscribe.unsubscribe();
                    return;
                }
            } catch (Throwable th) {
                subscriptionSubscribe.unsubscribe();
                throw th;
            }
        } while (!notificationLiteInstance.accept(observer, objPoll));
        subscriptionSubscribe.unsubscribe();
    }

    @Experimental
    public void subscribe(Subscriber<? super T> subscriber) {
        final NotificationLite notificationLiteInstance = NotificationLite.instance();
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        final Producer[] producerArr = {null};
        Subscriber<T> subscriber2 = new Subscriber<T>() { // from class: rx.observables.BlockingObservable.6
            @Override // rx.Observer
            public void onCompleted() {
                linkedBlockingQueue.offer(notificationLiteInstance.completed());
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                linkedBlockingQueue.offer(notificationLiteInstance.error(th));
            }

            @Override // rx.Observer
            public void onNext(T t7) {
                linkedBlockingQueue.offer(notificationLiteInstance.next(t7));
            }

            @Override // rx.Subscriber
            public void onStart() {
                linkedBlockingQueue.offer(BlockingObservable.ON_START);
            }

            @Override // rx.Subscriber
            public void setProducer(Producer producer) {
                producerArr[0] = producer;
                linkedBlockingQueue.offer(BlockingObservable.SET_PRODUCER);
            }
        };
        subscriber.add(subscriber2);
        subscriber.add(Subscriptions.create(new Action0() { // from class: rx.observables.BlockingObservable.7
            @Override // rx.functions.Action0
            public void call() {
                linkedBlockingQueue.offer(BlockingObservable.UNSUBSCRIBE);
            }
        }));
        this.f10462o.subscribe((Subscriber<? super Object>) subscriber2);
        while (!subscriber.isUnsubscribed()) {
            try {
                try {
                    Object objPoll = linkedBlockingQueue.poll();
                    if (objPoll == null) {
                        objPoll = linkedBlockingQueue.take();
                    }
                    if (subscriber.isUnsubscribed() || objPoll == UNSUBSCRIBE) {
                        break;
                    }
                    if (objPoll == ON_START) {
                        subscriber.onStart();
                    } else if (objPoll == SET_PRODUCER) {
                        subscriber.setProducer(producerArr[0]);
                    } else if (notificationLiteInstance.accept(subscriber, objPoll)) {
                        subscriber2.unsubscribe();
                        return;
                    }
                } catch (InterruptedException e8) {
                    Thread.currentThread().interrupt();
                    subscriber.onError(e8);
                }
            } finally {
                subscriber2.unsubscribe();
            }
        }
    }

    @Experimental
    public void subscribe(Action1<? super T> action1) {
        subscribe(action1, new Action1<Throwable>() { // from class: rx.observables.BlockingObservable.8
            @Override // rx.functions.Action1
            public void call(Throwable th) {
                throw new OnErrorNotImplementedException(th);
            }
        }, Actions.empty());
    }

    @Experimental
    public void subscribe(Action1<? super T> action1, Action1<? super Throwable> action12) {
        subscribe(action1, action12, Actions.empty());
    }

    @Experimental
    public void subscribe(final Action1<? super T> action1, final Action1<? super Throwable> action12, final Action0 action0) {
        subscribe(new Observer<T>() { // from class: rx.observables.BlockingObservable.9
            @Override // rx.Observer
            public void onCompleted() {
                action0.call();
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                action12.call(th);
            }

            @Override // rx.Observer
            public void onNext(T t7) {
                action1.call(t7);
            }
        });
    }
}
