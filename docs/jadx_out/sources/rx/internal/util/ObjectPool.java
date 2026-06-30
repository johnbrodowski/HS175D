package rx.internal.util;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import o5.c;
import rx.Scheduler;
import rx.functions.Action0;
import rx.internal.schedulers.SchedulerLifecycle;
import rx.internal.util.unsafe.MpmcArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ObjectPool<T> implements SchedulerLifecycle {
    final int maxSize;
    final int minSize;
    Queue<T> pool;
    private final AtomicReference<Scheduler.Worker> schedulerWorker;
    private final long validationInterval;

    public ObjectPool() {
        this(0, 0, 67L);
    }

    private void initialize(int i7) {
        if (UnsafeAccess.isUnsafeAvailable()) {
            this.pool = new MpmcArrayQueue(Math.max(this.maxSize, 1024));
        } else {
            this.pool = new ConcurrentLinkedQueue();
        }
        for (int i8 = 0; i8 < i7; i8++) {
            this.pool.add(createObject());
        }
    }

    public T borrowObject() {
        T tPoll = this.pool.poll();
        return tPoll == null ? createObject() : tPoll;
    }

    protected abstract T createObject();

    public void returnObject(T t7) {
        if (t7 == null) {
            return;
        }
        this.pool.offer(t7);
    }

    @Override // rx.internal.schedulers.SchedulerLifecycle
    public void shutdown() {
        Scheduler.Worker andSet = this.schedulerWorker.getAndSet(null);
        if (andSet != null) {
            andSet.unsubscribe();
        }
    }

    @Override // rx.internal.schedulers.SchedulerLifecycle
    public void start() {
        Scheduler.Worker workerCreateWorker = Schedulers.computation().createWorker();
        if (!c.a(this.schedulerWorker, null, workerCreateWorker)) {
            workerCreateWorker.unsubscribe();
            return;
        }
        Action0 action0 = new Action0() { // from class: rx.internal.util.ObjectPool.1
            @Override // rx.functions.Action0
            public void call() {
                int size = ObjectPool.this.pool.size();
                ObjectPool objectPool = ObjectPool.this;
                int i7 = 0;
                if (size < objectPool.minSize) {
                    int i8 = objectPool.maxSize - size;
                    while (i7 < i8) {
                        ObjectPool objectPool2 = ObjectPool.this;
                        objectPool2.pool.add((T) objectPool2.createObject());
                        i7++;
                    }
                    return;
                }
                int i9 = objectPool.maxSize;
                if (size > i9) {
                    int i10 = size - i9;
                    while (i7 < i10) {
                        ObjectPool.this.pool.poll();
                        i7++;
                    }
                }
            }
        };
        long j7 = this.validationInterval;
        workerCreateWorker.schedulePeriodically(action0, j7, j7, TimeUnit.SECONDS);
    }

    private ObjectPool(int i7, int i8, long j7) {
        this.minSize = i7;
        this.maxSize = i8;
        this.validationInterval = j7;
        this.schedulerWorker = new AtomicReference<>();
        initialize(i7);
        start();
    }
}
