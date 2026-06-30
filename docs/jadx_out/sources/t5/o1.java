package t5;

import t5.q2;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends i5.l implements q5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11662a;

    public o1(Object obj) {
        this.f11662a = obj;
    }

    @Override // q5.d, java.util.concurrent.Callable
    public Object call() {
        return this.f11662a;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        q2.a aVar = new q2.a(rVar, this.f11662a);
        rVar.onSubscribe(aVar);
        aVar.run();
    }
}
