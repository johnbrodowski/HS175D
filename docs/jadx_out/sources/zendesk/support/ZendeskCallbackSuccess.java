package zendesk.support;

import androidx.annotation.Nullable;
import d5.a;
import d5.f;

/* JADX INFO: loaded from: classes2.dex */
abstract class ZendeskCallbackSuccess<E> extends f {
    private final f callback;

    ZendeskCallbackSuccess(@Nullable f fVar) {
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
