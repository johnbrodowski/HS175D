package o5;

import i5.r;
import i5.u;

/* JADX INFO: loaded from: classes.dex */
public enum e implements q5.b {
    INSTANCE,
    NEVER;

    public static void b(r rVar) {
        rVar.onSubscribe(INSTANCE);
        rVar.onComplete();
    }

    public static void c(Throwable th, r rVar) {
        rVar.onSubscribe(INSTANCE);
        rVar.onError(th);
    }

    public static void d(Throwable th, u uVar) {
        uVar.onSubscribe(INSTANCE);
        uVar.onError(th);
    }

    @Override // q5.c
    public int a(int i7) {
        return i7 & 2;
    }

    @Override // q5.f
    public boolean isEmpty() {
        return true;
    }

    @Override // q5.f
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // q5.f
    public Object poll() {
        return null;
    }

    @Override // q5.f
    public void clear() {
    }

    @Override // l5.b
    public void dispose() {
    }
}
