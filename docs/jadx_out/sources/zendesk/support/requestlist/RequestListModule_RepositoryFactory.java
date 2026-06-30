package zendesk.support.requestlist;

import f6.a;
import h5.b;
import h5.d;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import zendesk.support.RequestProvider;
import zendesk.support.SupportUiStorage;
import zendesk.support.requestlist.RequestInfoDataSource;

/* JADX INFO: loaded from: classes2.dex */
public final class RequestListModule_RepositoryFactory implements b {
    private final a backgroundThreadExecutorProvider;
    private final a localDataSourceProvider;
    private final a mainThreadExecutorProvider;
    private final a requestProvider;
    private final a supportUiStorageProvider;

    public RequestListModule_RepositoryFactory(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.localDataSourceProvider = aVar;
        this.supportUiStorageProvider = aVar2;
        this.requestProvider = aVar3;
        this.mainThreadExecutorProvider = aVar4;
        this.backgroundThreadExecutorProvider = aVar5;
    }

    public static RequestListModule_RepositoryFactory create(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new RequestListModule_RepositoryFactory(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static RequestInfoDataSource.Repository repository(RequestInfoDataSource.LocalDataSource localDataSource, SupportUiStorage supportUiStorage, RequestProvider requestProvider, Executor executor, ExecutorService executorService) {
        return (RequestInfoDataSource.Repository) d.f(RequestListModule.repository(localDataSource, supportUiStorage, requestProvider, executor, executorService));
    }

    @Override // f6.a
    public RequestInfoDataSource.Repository get() {
        return repository((RequestInfoDataSource.LocalDataSource) this.localDataSourceProvider.get(), (SupportUiStorage) this.supportUiStorageProvider.get(), (RequestProvider) this.requestProvider.get(), (Executor) this.mainThreadExecutorProvider.get(), (ExecutorService) this.backgroundThreadExecutorProvider.get());
    }
}
