package rx.schedulers;

import rx.Scheduler;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class NewThreadScheduler extends Scheduler {
    private NewThreadScheduler() {
        throw new AssertionError();
    }

    @Override // rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }
}
