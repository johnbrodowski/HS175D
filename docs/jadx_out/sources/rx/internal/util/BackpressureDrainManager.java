package rx.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import rx.Producer;
import rx.annotations.Experimental;

/* JADX INFO: loaded from: classes2.dex */
@Experimental
public final class BackpressureDrainManager extends AtomicLong implements Producer {
    protected final BackpressureQueueCallback actual;
    protected boolean emitting;
    protected Throwable exception;
    protected volatile boolean terminated;

    public interface BackpressureQueueCallback {
        boolean accept(Object obj);

        void complete(Throwable th);

        Object peek();

        Object poll();
    }

    public BackpressureDrainManager(BackpressureQueueCallback backpressureQueueCallback) {
        this.actual = backpressureQueueCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x003d, code lost:
    
        monitor-enter(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003e, code lost:
    
        r1 = r13.terminated;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0044, code lost:
    
        if (r5.peek() == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0054, code lost:
    
        if (get() != Long.MAX_VALUE) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0056, code lost:
    
        if (r2 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0058, code lost:
    
        if (r1 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005a, code lost:
    
        r13.emitting = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005c, code lost:
    
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0060, code lost:
    
        r2 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0064, code lost:
    
        r9 = addAndGet(-r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x006a, code lost:
    
        if (r9 == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x006c, code lost:
    
        if (r2 != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x006e, code lost:
    
        if (r1 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0070, code lost:
    
        if (r2 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0073, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0076, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x007d, code lost:
    
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007e, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0037 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drain() throws java.lang.Throwable {
        /*
            r13 = this;
            monitor-enter(r13)
            boolean r0 = r13.emitting     // Catch: java.lang.Throwable -> L7
            if (r0 == 0) goto La
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            goto L97
        La:
            r0 = 1
            r13.emitting = r0     // Catch: java.lang.Throwable -> L7
            boolean r1 = r13.terminated     // Catch: java.lang.Throwable -> L7
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L7
            long r2 = r13.get()
            r4 = 0
            rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback r5 = r13.actual     // Catch: java.lang.Throwable -> L34
        L17:
            r6 = r4
        L18:
            r7 = 0
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 > 0) goto L20
            if (r1 == 0) goto L3d
        L20:
            if (r1 == 0) goto L37
            java.lang.Object r10 = r5.peek()     // Catch: java.lang.Throwable -> L34
            if (r10 != 0) goto L31
            java.lang.Throwable r1 = r13.exception     // Catch: java.lang.Throwable -> L2e
            r5.complete(r1)     // Catch: java.lang.Throwable -> L2e
            return
        L2e:
            r1 = move-exception
            goto L8c
        L31:
            if (r9 != 0) goto L37
            goto L3d
        L34:
            r1 = move-exception
            r0 = r4
            goto L8c
        L37:
            java.lang.Object r9 = r5.poll()     // Catch: java.lang.Throwable -> L34
            if (r9 != 0) goto L7f
        L3d:
            monitor-enter(r13)     // Catch: java.lang.Throwable -> L34
            boolean r1 = r13.terminated     // Catch: java.lang.Throwable -> L76
            java.lang.Object r2 = r5.peek()     // Catch: java.lang.Throwable -> L76
            if (r2 == 0) goto L48
            r2 = r0
            goto L49
        L48:
            r2 = r4
        L49:
            long r9 = r13.get()     // Catch: java.lang.Throwable -> L76
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 != 0) goto L62
            if (r2 != 0) goto L60
            if (r1 != 0) goto L60
            r13.emitting = r4     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5e
            return
        L5e:
            r1 = move-exception
            goto L7d
        L60:
            r2 = r11
            goto L74
        L62:
            int r3 = -r6
            long r9 = (long) r3
            long r9 = r13.addAndGet(r9)     // Catch: java.lang.Throwable -> L76
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 == 0) goto L6e
            if (r2 != 0) goto L73
        L6e:
            if (r1 == 0) goto L79
            if (r2 == 0) goto L73
            goto L79
        L73:
            r2 = r9
        L74:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L76
            goto L17
        L76:
            r1 = move-exception
            r0 = r4
            goto L7d
        L79:
            r13.emitting = r4     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5e
            return
        L7d:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L5e
            throw r1     // Catch: java.lang.Throwable -> L2e
        L7f:
            boolean r7 = r5.accept(r9)     // Catch: java.lang.Throwable -> L34
            if (r7 == 0) goto L86
            return
        L86:
            r7 = 1
            long r2 = r2 - r7
            int r6 = r6 + 1
            goto L18
        L8c:
            if (r0 != 0) goto L96
            monitor-enter(r13)
            r13.emitting = r4     // Catch: java.lang.Throwable -> L93
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L93
            goto L96
        L93:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L93
            throw r0
        L96:
            throw r1
        L97:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rx.internal.util.BackpressureDrainManager.drain():void");
    }

    public final boolean isTerminated() {
        return this.terminated;
    }

    @Override // rx.Producer
    public final void request(long j7) throws Throwable {
        boolean z7;
        long j8;
        if (j7 == 0) {
            return;
        }
        while (true) {
            long j9 = get();
            boolean z8 = true;
            z7 = j9 == 0;
            if (j9 == Long.MAX_VALUE) {
                break;
            }
            if (j7 == Long.MAX_VALUE) {
                j8 = j7;
            } else {
                j8 = j9 <= Long.MAX_VALUE - j7 ? j9 + j7 : Long.MAX_VALUE;
                z8 = z7;
            }
            if (compareAndSet(j9, j8)) {
                z7 = z8;
                break;
            }
        }
        if (z7) {
            drain();
        }
    }

    public final void terminate() {
        this.terminated = true;
    }

    public final void terminateAndDrain() throws Throwable {
        this.terminated = true;
        drain();
    }

    public final void terminate(Throwable th) {
        if (this.terminated) {
            return;
        }
        this.exception = th;
        this.terminated = true;
    }

    public final void terminateAndDrain(Throwable th) throws Throwable {
        if (this.terminated) {
            return;
        }
        this.exception = th;
        this.terminated = true;
        drain();
    }
}
