package r5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends AtomicInteger implements q5.b {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // q5.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
