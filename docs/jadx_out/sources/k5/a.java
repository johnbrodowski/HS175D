package k5;

import android.os.Handler;
import android.os.Looper;
import i5.s;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f8809a = j5.a.d(new CallableC0083a());

    /* JADX INFO: renamed from: k5.a$a, reason: collision with other inner class name */
    static class CallableC0083a implements Callable {
        CallableC0083a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s call() {
            return b.f8810a;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f8810a = new k5.b(new Handler(Looper.getMainLooper()));
    }

    public static s a() {
        return j5.a.e(f8809a);
    }
}
