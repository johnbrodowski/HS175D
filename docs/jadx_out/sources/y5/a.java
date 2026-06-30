package y5;

import java.util.concurrent.atomic.AtomicInteger;
import q5.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AtomicInteger implements c, b7.c {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // q5.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
