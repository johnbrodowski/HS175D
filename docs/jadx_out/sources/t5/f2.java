package t5;

import java.util.concurrent.Callable;
import t5.e2;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends i5.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable f11267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.c f11268c;

    public f2(i5.p pVar, Callable callable, n5.c cVar) {
        this.f11266a = pVar;
        this.f11267b = callable;
        this.f11268c = cVar;
    }

    @Override // i5.t
    protected void e(i5.u uVar) {
        try {
            this.f11266a.subscribe(new e2.a(uVar, this.f11268c, p5.b.e(this.f11267b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.d(th, uVar);
        }
    }
}
