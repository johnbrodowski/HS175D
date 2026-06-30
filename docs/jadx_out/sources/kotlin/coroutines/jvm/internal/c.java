package kotlin.coroutines.jvm.internal;

import j6.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    private final CoroutineContext _context;
    private transient Continuation intercepted;

    public c(Continuation continuation, CoroutineContext coroutineContext) {
        super(continuation);
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        j.c(null);
        return null;
    }

    public final Continuation intercepted() {
        Continuation continuation = this.intercepted;
        if (continuation != null) {
            return continuation;
        }
        getContext();
        a.C0078a c0078a = j6.a.f8628a;
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        Continuation continuation = this.intercepted;
        if (continuation == null || continuation == this) {
            this.intercepted = b.f8821a;
        } else {
            getContext();
            a.C0078a c0078a = j6.a.f8628a;
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Continuation continuation) {
        this(continuation, null);
        if (continuation != null) {
            continuation.getContext();
        }
    }
}
