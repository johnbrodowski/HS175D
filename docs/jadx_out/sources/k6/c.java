package k6;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Continuation a(Continuation continuation) {
        j.e(continuation, "<this>");
        kotlin.coroutines.jvm.internal.c cVar = continuation instanceof kotlin.coroutines.jvm.internal.c ? (kotlin.coroutines.jvm.internal.c) continuation : null;
        return cVar == null ? continuation : cVar.intercepted();
    }
}
