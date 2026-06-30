package zendesk.support.request;

import android.content.Context;
import com.squareup.picasso.q;
import f6.a;
import h5.b;
import h5.d;
import zendesk.core.ActionHandlerRegistry;
import zendesk.support.suas.Dispatcher;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesMessageFactoryFactory implements b {
    private final a actionFactoryProvider;
    private final a configHelperProvider;
    private final a contextProvider;
    private final a dispatcherProvider;
    private final RequestModule module;
    private final a picassoProvider;
    private final a registryProvider;

    public RequestModule_ProvidesMessageFactoryFactory(RequestModule requestModule, a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6) {
        this.module = requestModule;
        this.contextProvider = aVar;
        this.picassoProvider = aVar2;
        this.actionFactoryProvider = aVar3;
        this.dispatcherProvider = aVar4;
        this.registryProvider = aVar5;
        this.configHelperProvider = aVar6;
    }

    public static RequestModule_ProvidesMessageFactoryFactory create(RequestModule requestModule, a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6) {
        return new RequestModule_ProvidesMessageFactoryFactory(requestModule, aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static CellFactory providesMessageFactory(RequestModule requestModule, Context context, q qVar, Object obj, Dispatcher dispatcher, ActionHandlerRegistry actionHandlerRegistry, e7.b bVar) {
        return (CellFactory) d.f(requestModule.providesMessageFactory(context, qVar, (ActionFactory) obj, dispatcher, actionHandlerRegistry, bVar));
    }

    @Override // f6.a
    public CellFactory get() {
        return providesMessageFactory(this.module, (Context) this.contextProvider.get(), (q) this.picassoProvider.get(), this.actionFactoryProvider.get(), (Dispatcher) this.dispatcherProvider.get(), (ActionHandlerRegistry) this.registryProvider.get(), (e7.b) this.configHelperProvider.get());
    }
}
