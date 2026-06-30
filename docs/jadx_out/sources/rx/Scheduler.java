package rx;

import java.util.concurrent.TimeUnit;
import rx.functions.Action0;
import rx.subscriptions.MultipleAssignmentSubscription;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Scheduler {
    static final long CLOCK_DRIFT_TOLERANCE_NANOS = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    public static abstract class Worker implements Subscription {
        public long now() {
            return System.currentTimeMillis();
        }

        public abstract Subscription schedule(Action0 action0);

        public abstract Subscription schedule(Action0 action0, long j7, TimeUnit timeUnit);

        public Subscription schedulePeriodically(Action0 action0, long j7, long j8, TimeUnit timeUnit) {
            long nanos = timeUnit.toNanos(j8);
            long nanos2 = TimeUnit.MILLISECONDS.toNanos(now());
            long nanos3 = nanos2 + timeUnit.toNanos(j7);
            MultipleAssignmentSubscription multipleAssignmentSubscription = new MultipleAssignmentSubscription();
            Action0 action02 = new Action0(nanos2, nanos3, multipleAssignmentSubscription, action0, nanos) { // from class: rx.Scheduler.Worker.1
                long count;
                long lastNowNanos;
                long startInNanos;
                final /* synthetic */ Action0 val$action;
                final /* synthetic */ long val$firstNowNanos;
                final /* synthetic */ long val$firstStartInNanos;
                final /* synthetic */ MultipleAssignmentSubscription val$mas;
                final /* synthetic */ long val$periodInNanos;

                {
                    this.val$firstNowNanos = nanos2;
                    this.val$firstStartInNanos = nanos3;
                    this.val$mas = multipleAssignmentSubscription;
                    this.val$action = action0;
                    this.val$periodInNanos = nanos;
                    this.lastNowNanos = nanos2;
                    this.startInNanos = nanos3;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
                @Override // rx.functions.Action0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void call() {
                    /*
                        r10 = this;
                        rx.subscriptions.MultipleAssignmentSubscription r0 = r10.val$mas
                        boolean r0 = r0.isUnsubscribed()
                        if (r0 != 0) goto L57
                        rx.functions.Action0 r0 = r10.val$action
                        r0.call()
                        java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                        rx.Scheduler$Worker r1 = rx.Scheduler.Worker.this
                        long r1 = r1.now()
                        long r0 = r0.toNanos(r1)
                        long r2 = rx.Scheduler.CLOCK_DRIFT_TOLERANCE_NANOS
                        long r4 = r0 + r2
                        long r6 = r10.lastNowNanos
                        int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                        r8 = 1
                        if (r4 < 0) goto L38
                        long r4 = r10.val$periodInNanos
                        long r6 = r6 + r4
                        long r6 = r6 + r2
                        int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
                        if (r2 < 0) goto L2e
                        goto L38
                    L2e:
                        long r2 = r10.startInNanos
                        long r6 = r10.count
                        long r6 = r6 + r8
                        r10.count = r6
                        long r6 = r6 * r4
                        long r2 = r2 + r6
                        goto L47
                    L38:
                        long r2 = r10.val$periodInNanos
                        long r4 = r0 + r2
                        long r6 = r10.count
                        long r6 = r6 + r8
                        r10.count = r6
                        long r2 = r2 * r6
                        long r2 = r4 - r2
                        r10.startInNanos = r2
                        r2 = r4
                    L47:
                        r10.lastNowNanos = r0
                        long r2 = r2 - r0
                        rx.subscriptions.MultipleAssignmentSubscription r0 = r10.val$mas
                        rx.Scheduler$Worker r1 = rx.Scheduler.Worker.this
                        java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS
                        rx.Subscription r1 = r1.schedule(r10, r2, r4)
                        r0.set(r1)
                    L57:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: rx.Scheduler.Worker.AnonymousClass1.call():void");
                }
            };
            MultipleAssignmentSubscription multipleAssignmentSubscription2 = new MultipleAssignmentSubscription();
            multipleAssignmentSubscription.set(multipleAssignmentSubscription2);
            multipleAssignmentSubscription2.set(schedule(action02, j7, timeUnit));
            return multipleAssignmentSubscription;
        }
    }

    public abstract Worker createWorker();

    public long now() {
        return System.currentTimeMillis();
    }
}
