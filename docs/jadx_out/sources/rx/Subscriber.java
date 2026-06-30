package rx;

import rx.internal.util.SubscriptionList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Subscriber<T> implements Observer<T>, Subscription {
    private static final Long NOT_SET = Long.MIN_VALUE;
    private Producer producer;
    private long requested;
    private final Subscriber<?> subscriber;
    private final SubscriptionList subscriptions;

    protected Subscriber() {
        this(null, false);
    }

    private void addToRequested(long j7) {
        if (this.requested == NOT_SET.longValue()) {
            this.requested = j7;
            return;
        }
        long j8 = this.requested + j7;
        if (j8 < 0) {
            this.requested = Long.MAX_VALUE;
        } else {
            this.requested = j8;
        }
    }

    public final void add(Subscription subscription) {
        this.subscriptions.add(subscription);
    }

    @Override // rx.Subscription
    public final boolean isUnsubscribed() {
        return this.subscriptions.isUnsubscribed();
    }

    public void onStart() {
    }

    protected final void request(long j7) {
        if (j7 < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j7);
        }
        synchronized (this) {
            Producer producer = this.producer;
            if (producer != null) {
                producer.request(j7);
            } else {
                addToRequested(j7);
            }
        }
    }

    public void setProducer(Producer producer) {
        long j7;
        boolean z7;
        synchronized (this) {
            try {
                j7 = this.requested;
                this.producer = producer;
                z7 = this.subscriber != null && j7 == NOT_SET.longValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            this.subscriber.setProducer(this.producer);
        } else if (j7 == NOT_SET.longValue()) {
            this.producer.request(Long.MAX_VALUE);
        } else {
            this.producer.request(j7);
        }
    }

    @Override // rx.Subscription
    public final void unsubscribe() {
        this.subscriptions.unsubscribe();
    }

    protected Subscriber(Subscriber<?> subscriber) {
        this(subscriber, true);
    }

    protected Subscriber(Subscriber<?> subscriber, boolean z7) {
        this.requested = NOT_SET.longValue();
        this.subscriber = subscriber;
        this.subscriptions = (!z7 || subscriber == null) ? new SubscriptionList() : subscriber.subscriptions;
    }
}
