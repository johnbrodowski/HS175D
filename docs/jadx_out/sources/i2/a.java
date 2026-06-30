package i2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends IllegalStateException {
    private a(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(g gVar) {
        if (!gVar.h()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excE = gVar.e();
        return new a("Complete with: ".concat(excE != null ? "failure" : gVar.i() ? "result ".concat(String.valueOf(gVar.f())) : gVar.g() ? "cancellation" : "unknown issue"), excE);
    }
}
