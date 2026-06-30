package rx.schedulers;

import rx.Scheduler;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class ImmediateScheduler extends Scheduler {
    private ImmediateScheduler() {
        throw new AssertionError();
    }

    @Override // rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }
}
