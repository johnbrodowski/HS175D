package z5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public enum b implements Callable, n5.n {
    INSTANCE;

    public static Callable b() {
        return INSTANCE;
    }

    public static n5.n c() {
        return INSTANCE;
    }

    @Override // n5.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List apply(Object obj) {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public List call() {
        return new ArrayList();
    }
}
