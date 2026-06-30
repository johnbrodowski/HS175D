package zendesk.support.request;

import android.content.Context;
import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesBelvedereFactory implements b {
    private final a contextProvider;

    public RequestModule_ProvidesBelvedereFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static RequestModule_ProvidesBelvedereFactory create(a aVar) {
        return new RequestModule_ProvidesBelvedereFactory(aVar);
    }

    public static zendesk.belvedere.a providesBelvedere(Context context) {
        return (zendesk.belvedere.a) d.f(RequestModule.providesBelvedere(context));
    }

    @Override // f6.a
    public zendesk.belvedere.a get() {
        return providesBelvedere((Context) this.contextProvider.get());
    }
}
