package rx.schedulers;

import rx.Scheduler;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class TrampolineScheduler extends Scheduler {
    private TrampolineScheduler() {
        throw new AssertionError();
    }

    @Override // rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }
}
