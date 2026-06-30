package zendesk.support.request;

import h5.b;
import h5.d;
import java.util.List;
import zendesk.support.suas.Reducer;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesReducerFactory implements b {

    private static final class InstanceHolder {
        private static final RequestModule_ProvidesReducerFactory INSTANCE = new RequestModule_ProvidesReducerFactory();

        private InstanceHolder() {
        }
    }

    public static RequestModule_ProvidesReducerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static List<Reducer> providesReducer() {
        return (List) d.f(RequestModule.providesReducer());
    }

    @Override // f6.a
    public List<Reducer> get() {
        return providesReducer();
    }
}
