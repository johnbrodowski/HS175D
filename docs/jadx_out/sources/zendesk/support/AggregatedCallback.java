package zendesk.support;

import androidx.annotation.RestrictTo;
import d5.a;
import d5.e;
import d5.f;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class AggregatedCallback<T> extends f {
    private final Set<e> callbackSet = Collections.synchronizedSet(new HashSet());

    public boolean add(f fVar) {
        boolean zIsEmpty = this.callbackSet.isEmpty();
        this.callbackSet.add(e.a(fVar));
        return zIsEmpty;
    }

    public void cancel() {
        Iterator<e> it = this.callbackSet.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.callbackSet.clear();
    }

    @Override // d5.f
    public void onError(a aVar) {
        Iterator<e> it = this.callbackSet.iterator();
        while (it.hasNext()) {
            it.next().onError(aVar);
        }
        this.callbackSet.clear();
    }

    @Override // d5.f
    public void onSuccess(T t7) {
        Iterator<e> it = this.callbackSet.iterator();
        while (it.hasNext()) {
            it.next().onSuccess(t7);
        }
        this.callbackSet.clear();
    }
}
