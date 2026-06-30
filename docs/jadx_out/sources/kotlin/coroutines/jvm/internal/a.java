package kotlin.coroutines.jvm.internal;

import g6.k;
import g6.l;
import java.io.Serializable;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Continuation, d, Serializable {
    private final Continuation completion;

    public a(Continuation continuation) {
        this.completion = continuation;
    }

    public Continuation create(Continuation completion) {
        j.e(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public d getCallerFrame() {
        Continuation continuation = this.completion;
        if (continuation instanceof d) {
            return (d) continuation;
        }
        return null;
    }

    public final Continuation getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return f.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected abstract void releaseIntercepted();

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object objInvokeSuspend;
        Continuation continuation = this;
        while (true) {
            g.a(continuation);
            a aVar = (a) continuation;
            Continuation completion = aVar.getCompletion();
            j.c(completion);
            try {
                objInvokeSuspend = aVar.invokeSuspend(obj);
            } catch (Throwable th) {
                k.a aVar2 = k.f8271a;
                obj = k.a(l.a(th));
            }
            if (objInvokeSuspend == k6.d.b()) {
                return;
            }
            obj = k.a(objInvokeSuspend);
            aVar.releaseIntercepted();
            if (!(completion instanceof a)) {
                completion.resumeWith(obj);
                return;
            }
            continuation = completion;
        }
    }

    public String toString() {
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        return j.l("Continuation at ", stackTraceElement);
    }

    public Continuation create(Object obj, Continuation completion) {
        j.e(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
