package rx.internal.util;

import rx.Notification;
import rx.Observer;
import rx.functions.Action1;

/* JADX INFO: loaded from: classes2.dex */
public final class ActionNotificationObserver<T> implements Observer<T> {
    final Action1<Notification<? super T>> onNotification;

    public ActionNotificationObserver(Action1<Notification<? super T>> action1) {
        this.onNotification = action1;
    }

    @Override // rx.Observer
    public void onCompleted() {
        this.onNotification.call(Notification.createOnCompleted());
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        this.onNotification.call(Notification.createOnError(th));
    }

    @Override // rx.Observer
    public void onNext(T t7) {
        this.onNotification.call(Notification.createOnNext(t7));
    }
}
