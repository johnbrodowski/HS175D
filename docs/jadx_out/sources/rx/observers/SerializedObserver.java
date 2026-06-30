package rx.observers;

import rx.Observer;
import rx.exceptions.Exceptions;
import rx.internal.operators.NotificationLite;

/* JADX INFO: loaded from: classes2.dex */
public class SerializedObserver<T> implements Observer<T> {
    private static final int MAX_DRAIN_ITERATION = 1024;
    private final Observer<? super T> actual;
    private boolean emitting;
    private final NotificationLite<T> nl = NotificationLite.instance();
    private FastList queue;
    private volatile boolean terminated;

    static final class FastList {
        Object[] array;
        int size;

        FastList() {
        }

        public void add(Object obj) {
            int i7 = this.size;
            Object[] objArr = this.array;
            if (objArr == null) {
                objArr = new Object[16];
                this.array = objArr;
            } else if (i7 == objArr.length) {
                Object[] objArr2 = new Object[(i7 >> 2) + i7];
                System.arraycopy(objArr, 0, objArr2, 0, i7);
                this.array = objArr2;
                objArr = objArr2;
            }
            objArr[i7] = obj;
            this.size = i7 + 1;
        }
    }

    public SerializedObserver(Observer<? super T> observer) {
        this.actual = observer;
    }

    @Override // rx.Observer
    public void onCompleted() {
        if (this.terminated) {
            return;
        }
        synchronized (this) {
            try {
                if (this.terminated) {
                    return;
                }
                this.terminated = true;
                if (!this.emitting) {
                    this.emitting = true;
                    this.actual.onCompleted();
                    return;
                }
                FastList fastList = this.queue;
                if (fastList == null) {
                    fastList = new FastList();
                    this.queue = fastList;
                }
                fastList.add(this.nl.completed());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        Exceptions.throwIfFatal(th);
        if (this.terminated) {
            return;
        }
        synchronized (this) {
            try {
                if (this.terminated) {
                    return;
                }
                this.terminated = true;
                if (!this.emitting) {
                    this.emitting = true;
                    this.actual.onError(th);
                    return;
                }
                FastList fastList = this.queue;
                if (fastList == null) {
                    fastList = new FastList();
                    this.queue = fastList;
                }
                fastList.add(this.nl.error(th));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0073, code lost:
    
        continue;
     */
    @Override // rx.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onNext(T r10) {
        /*
            r9 = this;
            boolean r0 = r9.terminated
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r9)
            boolean r0 = r9.terminated     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Lf
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r10 = move-exception
            goto L81
        Lf:
            boolean r0 = r9.emitting     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto L29
            rx.observers.SerializedObserver$FastList r0 = r9.queue     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto L1e
            rx.observers.SerializedObserver$FastList r0 = new rx.observers.SerializedObserver$FastList     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            r9.queue = r0     // Catch: java.lang.Throwable -> Lc
        L1e:
            rx.internal.operators.NotificationLite<T> r1 = r9.nl     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r10 = r1.next(r10)     // Catch: java.lang.Throwable -> Lc
            r0.add(r10)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lc
            return
        L29:
            r0 = 1
            r9.emitting = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lc
            rx.Observer<? super T> r1 = r9.actual     // Catch: java.lang.Throwable -> L78
            r1.onNext(r10)     // Catch: java.lang.Throwable -> L78
        L32:
            r1 = 0
            r2 = r1
        L34:
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 >= r3) goto L32
            monitor-enter(r9)
            rx.observers.SerializedObserver$FastList r3 = r9.queue     // Catch: java.lang.Throwable -> L41
            if (r3 != 0) goto L43
            r9.emitting = r1     // Catch: java.lang.Throwable -> L41
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L41
            return
        L41:
            r10 = move-exception
            goto L76
        L43:
            r4 = 0
            r9.queue = r4     // Catch: java.lang.Throwable -> L41
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L41
            java.lang.Object[] r3 = r3.array
            int r4 = r3.length
            r5 = r1
        L4b:
            if (r5 >= r4) goto L73
            r6 = r3[r5]
            if (r6 != 0) goto L52
            goto L73
        L52:
            rx.internal.operators.NotificationLite<T> r7 = r9.nl     // Catch: java.lang.Throwable -> L5f
            rx.Observer<? super T> r8 = r9.actual     // Catch: java.lang.Throwable -> L5f
            boolean r6 = r7.accept(r8, r6)     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L61
            r9.terminated = r0     // Catch: java.lang.Throwable -> L5f
            return
        L5f:
            r1 = move-exception
            goto L64
        L61:
            int r5 = r5 + 1
            goto L4b
        L64:
            r9.terminated = r0
            rx.exceptions.Exceptions.throwIfFatal(r1)
            rx.Observer<? super T> r0 = r9.actual
            java.lang.Throwable r10 = rx.exceptions.OnErrorThrowable.addValueAsLastCause(r1, r10)
            r0.onError(r10)
            return
        L73:
            int r2 = r2 + 1
            goto L34
        L76:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L41
            throw r10
        L78:
            r1 = move-exception
            r9.terminated = r0
            rx.Observer<? super T> r0 = r9.actual
            rx.exceptions.Exceptions.throwOrReport(r1, r0, r10)
            return
        L81:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lc
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: rx.observers.SerializedObserver.onNext(java.lang.Object):void");
    }
}
