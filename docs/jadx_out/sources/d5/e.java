package d5;

/* JADX INFO: loaded from: classes.dex */
public class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7664a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f7665b;

    public e(f fVar) {
        this.f7665b = fVar;
    }

    public static e a(f fVar) {
        return new e(fVar);
    }

    public void cancel() {
        this.f7664a = true;
    }

    @Override // d5.f
    public void onError(a aVar) {
        f fVar;
        if (this.f7664a || (fVar = this.f7665b) == null) {
            c5.a.c("SafeZendeskCallback", aVar);
        } else {
            fVar.onError(aVar);
        }
    }

    @Override // d5.f
    public void onSuccess(Object obj) {
        f fVar;
        if (this.f7664a || (fVar = this.f7665b) == null) {
            c5.a.k("SafeZendeskCallback", "Operation was a success but callback is null or was cancelled", new Object[0]);
        } else {
            fVar.onSuccess(obj);
        }
    }
}
