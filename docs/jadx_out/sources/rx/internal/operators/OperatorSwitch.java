package rx.internal.operators;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Producer;
import rx.Subscriber;
import rx.Subscription;
import rx.exceptions.CompositeException;
import rx.functions.Action0;
import rx.internal.util.RxRingBuffer;
import rx.internal.util.atomic.SpscLinkedArrayQueue;
import rx.plugins.RxJavaPlugins;
import rx.subscriptions.SerialSubscription;
import rx.subscriptions.Subscriptions;

/* JADX INFO: loaded from: classes2.dex */
public final class OperatorSwitch<T> implements Observable.Operator<T, Observable<? extends T>> {
    final boolean delayError;

    private static final class Holder {
        static final OperatorSwitch<Object> INSTANCE = new OperatorSwitch<>(false);

        private Holder() {
        }
    }

    private static final class HolderDelayError {
        static final OperatorSwitch<Object> INSTANCE = new OperatorSwitch<>(true);

        private HolderDelayError() {
        }
    }

    static final class InnerSubscriber<T> extends Subscriber<T> {
        private final long id;
        private final SwitchSubscriber<T> parent;

        InnerSubscriber(long j7, SwitchSubscriber<T> switchSubscriber) {
            this.id = j7;
            this.parent = switchSubscriber;
        }

        @Override // rx.Observer
        public void onCompleted() {
            this.parent.complete(this.id);
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            this.parent.error(th, this.id);
        }

        @Override // rx.Observer
        public void onNext(T t7) {
            this.parent.emit(t7, this);
        }

        @Override // rx.Subscriber
        public void setProducer(Producer producer) {
            this.parent.innerProducer(producer, this.id);
        }
    }

    private static final class SwitchSubscriber<T> extends Subscriber<Observable<? extends T>> {
        static final Throwable TERMINAL_ERROR = new Throwable("Terminal error");
        final Subscriber<? super T> child;
        final boolean delayError;
        boolean emitting;
        Throwable error;
        boolean innerActive;
        volatile boolean mainDone;
        boolean missed;
        Producer producer;
        long requested;
        final SerialSubscription ssub = new SerialSubscription();
        final AtomicLong index = new AtomicLong();
        final SpscLinkedArrayQueue<Object> queue = new SpscLinkedArrayQueue<>(RxRingBuffer.SIZE);
        final NotificationLite<T> nl = NotificationLite.instance();

        SwitchSubscriber(Subscriber<? super T> subscriber, boolean z7) {
            this.child = subscriber;
            this.delayError = z7;
        }

        protected boolean checkTerminated(boolean z7, boolean z8, Throwable th, SpscLinkedArrayQueue<Object> spscLinkedArrayQueue, Subscriber<? super T> subscriber, boolean z9) {
            if (this.delayError) {
                if (!z7 || z8 || !z9) {
                    return false;
                }
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onCompleted();
                }
                return true;
            }
            if (th != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th);
                return true;
            }
            if (!z7 || z8 || !z9) {
                return false;
            }
            subscriber.onCompleted();
            return true;
        }

        void childRequested(long j7) {
            Producer producer;
            synchronized (this) {
                producer = this.producer;
                this.requested = BackpressureUtils.addCap(this.requested, j7);
            }
            if (producer != null) {
                producer.request(j7);
            }
            drain();
        }

        void clearProducer() {
            synchronized (this) {
                this.producer = null;
            }
        }

        void complete(long j7) {
            synchronized (this) {
                try {
                    if (this.index.get() != j7) {
                        return;
                    }
                    this.innerActive = false;
                    this.producer = null;
                    drain();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void drain() {
            Throwable th;
            Throwable th2;
            boolean z7 = this.mainDone;
            synchronized (this) {
                try {
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    boolean z8 = this.innerActive;
                    long j7 = this.requested;
                    Throwable th3 = this.error;
                    if (th3 != null && th3 != (th2 = TERMINAL_ERROR) && !this.delayError) {
                        this.error = th2;
                    }
                    SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.queue;
                    AtomicLong atomicLong = this.index;
                    Subscriber<? super T> subscriber = this.child;
                    boolean z9 = z8;
                    long j8 = j7;
                    Throwable th4 = th3;
                    while (true) {
                        long j9 = 0;
                        while (j9 != j8) {
                            if (subscriber.isUnsubscribed()) {
                                return;
                            }
                            boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                            if (checkTerminated(z7, z9, th4, spscLinkedArrayQueue, subscriber, zIsEmpty)) {
                                return;
                            }
                            if (zIsEmpty) {
                                break;
                            }
                            InnerSubscriber innerSubscriber = (InnerSubscriber) spscLinkedArrayQueue.poll();
                            T value = this.nl.getValue(spscLinkedArrayQueue.poll());
                            if (atomicLong.get() == innerSubscriber.id) {
                                subscriber.onNext(value);
                                j9++;
                            }
                        }
                        if (j9 == j8) {
                            if (subscriber.isUnsubscribed()) {
                                return;
                            }
                            if (checkTerminated(this.mainDone, z9, th4, spscLinkedArrayQueue, subscriber, spscLinkedArrayQueue.isEmpty())) {
                                return;
                            }
                        }
                        synchronized (this) {
                            try {
                                long j10 = this.requested;
                                if (j10 != Long.MAX_VALUE) {
                                    j10 -= j9;
                                    this.requested = j10;
                                }
                                j8 = j10;
                                if (!this.missed) {
                                    this.emitting = false;
                                    return;
                                }
                                this.missed = false;
                                z7 = this.mainDone;
                                z9 = this.innerActive;
                                th4 = this.error;
                                if (th4 != null && th4 != (th = TERMINAL_ERROR) && !this.delayError) {
                                    this.error = th;
                                }
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void emit(T t7, InnerSubscriber<T> innerSubscriber) {
            synchronized (this) {
                try {
                    if (this.index.get() != ((InnerSubscriber) innerSubscriber).id) {
                        return;
                    }
                    this.queue.offer(innerSubscriber, this.nl.next(t7));
                    drain();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void error(Throwable th, long j7) {
            boolean zUpdateError;
            synchronized (this) {
                try {
                    if (this.index.get() == j7) {
                        zUpdateError = updateError(th);
                        this.innerActive = false;
                        this.producer = null;
                    } else {
                        zUpdateError = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (zUpdateError) {
                drain();
            } else {
                pluginError(th);
            }
        }

        void init() {
            this.child.add(this.ssub);
            this.child.add(Subscriptions.create(new Action0() { // from class: rx.internal.operators.OperatorSwitch.SwitchSubscriber.1
                @Override // rx.functions.Action0
                public void call() {
                    SwitchSubscriber.this.clearProducer();
                }
            }));
            this.child.setProducer(new Producer() { // from class: rx.internal.operators.OperatorSwitch.SwitchSubscriber.2
                @Override // rx.Producer
                public void request(long j7) {
                    if (j7 > 0) {
                        SwitchSubscriber.this.childRequested(j7);
                    } else {
                        if (j7 >= 0) {
                            return;
                        }
                        throw new IllegalArgumentException("n >= 0 expected but it was " + j7);
                    }
                }
            });
        }

        void innerProducer(Producer producer, long j7) {
            synchronized (this) {
                try {
                    if (this.index.get() != j7) {
                        return;
                    }
                    long j8 = this.requested;
                    this.producer = producer;
                    producer.request(j8);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // rx.Observer
        public void onCompleted() {
            this.mainDone = true;
            drain();
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            boolean zUpdateError;
            synchronized (this) {
                zUpdateError = updateError(th);
            }
            if (!zUpdateError) {
                pluginError(th);
            } else {
                this.mainDone = true;
                drain();
            }
        }

        void pluginError(Throwable th) {
            RxJavaPlugins.getInstance().getErrorHandler().handleError(th);
        }

        boolean updateError(Throwable th) {
            Throwable th2 = this.error;
            if (th2 == TERMINAL_ERROR) {
                return false;
            }
            if (th2 == null) {
                this.error = th;
                return true;
            }
            if (!(th2 instanceof CompositeException)) {
                this.error = new CompositeException(th2, th);
                return true;
            }
            ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
            arrayList.add(th);
            this.error = new CompositeException(arrayList);
            return true;
        }

        @Override // rx.Observer
        public void onNext(Observable<? extends T> observable) {
            InnerSubscriber innerSubscriber;
            long jIncrementAndGet = this.index.incrementAndGet();
            Subscription subscription = this.ssub.get();
            if (subscription != null) {
                subscription.unsubscribe();
            }
            synchronized (this) {
                innerSubscriber = new InnerSubscriber(jIncrementAndGet, this);
                this.innerActive = true;
                this.producer = null;
            }
            this.ssub.set(innerSubscriber);
            observable.unsafeSubscribe(innerSubscriber);
        }
    }

    OperatorSwitch(boolean z7) {
        this.delayError = z7;
    }

    public static <T> OperatorSwitch<T> instance(boolean z7) {
        return z7 ? (OperatorSwitch<T>) HolderDelayError.INSTANCE : (OperatorSwitch<T>) Holder.INSTANCE;
    }

    @Override // rx.functions.Func1
    public Subscriber<? super Observable<? extends T>> call(Subscriber<? super T> subscriber) {
        SwitchSubscriber switchSubscriber = new SwitchSubscriber(subscriber, this.delayError);
        subscriber.add(switchSubscriber);
        switchSubscriber.init();
        return switchSubscriber;
    }
}
