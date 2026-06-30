package zendesk.support.request;

import f6.a;
import h5.b;
import h5.d;
import java.util.concurrent.ExecutorService;
import zendesk.support.request.ComponentPersistence;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestModule_ProvidesDiskQueueFactory implements b {
    private final a executorServiceProvider;

    public RequestModule_ProvidesDiskQueueFactory(a aVar) {
        this.executorServiceProvider = aVar;
    }

    public static RequestModule_ProvidesDiskQueueFactory create(a aVar) {
        return new RequestModule_ProvidesDiskQueueFactory(aVar);
    }

    public static ComponentPersistence.PersistenceQueue providesDiskQueue(ExecutorService executorService) {
        return (ComponentPersistence.PersistenceQueue) d.f(RequestModule.providesDiskQueue(executorService));
    }

    @Override // f6.a
    public ComponentPersistence.PersistenceQueue get() {
        return providesDiskQueue((ExecutorService) this.executorServiceProvider.get());
    }
}
