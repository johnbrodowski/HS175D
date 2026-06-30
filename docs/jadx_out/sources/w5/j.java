package w5;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AtomicReferenceArray implements Runnable, Callable, l5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object f12713b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f12714c = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f12715a;

    public j(Runnable runnable, o5.b bVar) {
        super(3);
        this.f12715a = runnable;
        lazySet(0, bVar);
    }

    public void a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f12714c) {
                return;
            }
            if (obj == f12713b) {
                future.cancel(get(2) != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // l5.b
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        while (true) {
            Object obj4 = get(1);
            if (obj4 == f12714c || obj4 == (obj3 = f12713b)) {
                break;
            } else if (compareAndSet(1, obj4, obj3)) {
                if (obj4 != null) {
                    ((Future) obj4).cancel(get(2) != Thread.currentThread());
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f12714c || obj == (obj2 = f12713b) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((o5.b) obj).b(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        boolean zCompareAndSet;
        Object obj3;
        lazySet(2, Thread.currentThread());
        try {
            this.f12715a.run();
        } finally {
            try {
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        Object obj4 = get(0);
        if (obj4 != f12713b && obj4 != null && compareAndSet(0, obj4, f12714c)) {
            ((o5.b) obj4).b(this);
        }
        do {
            obj3 = get(1);
            if (obj3 == f12713b) {
                return;
            }
        } while (!compareAndSet(1, obj3, f12714c));
    }
}
