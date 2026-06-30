package rx.internal.util;

import rx.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public class SynchronizedSubscription implements Subscription {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Subscription f10454s;

    public SynchronizedSubscription(Subscription subscription) {
        this.f10454s = subscription;
    }

    @Override // rx.Subscription
    public synchronized boolean isUnsubscribed() {
        return this.f10454s.isUnsubscribed();
    }

    @Override // rx.Subscription
    public synchronized void unsubscribe() {
        this.f10454s.unsubscribe();
    }
}
