package zendesk.core;

import d5.a;
import d5.f;

/* JADX INFO: loaded from: classes2.dex */
abstract class PassThroughErrorZendeskCallback<E> extends f {
    private final f callback;

    PassThroughErrorZendeskCallback(f fVar) {
        this.callback = fVar;
    }

    @Override // d5.f
    public void onError(a aVar) {
        f fVar = this.callback;
        if (fVar != null) {
            fVar.onError(aVar);
        }
    }

    @Override // d5.f
    public abstract void onSuccess(E e8);
}
