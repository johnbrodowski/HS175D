package m6;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class a extends l6.a {
    @Override // l6.a
    public void a(Throwable cause, Throwable exception) {
        j.e(cause, "cause");
        j.e(exception, "exception");
        cause.addSuppressed(exception);
    }
}
