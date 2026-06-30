package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
final class d extends ScheduledThreadPoolExecutor {

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f10184a = new d();
    }

    static d a() {
        return b.f10184a;
    }

    private d() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
