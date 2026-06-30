package zendesk.support.requestlist;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b5.b;
import com.google.gson.reflect.TypeToken;
import d5.f;
import e5.a;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import zendesk.support.Attachment;
import zendesk.support.Comment;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.RequestUpdates;
import zendesk.support.SupportUiStorage;
import zendesk.support.User;
import zendesk.support.requestlist.RequestInfo;

/* JADX INFO: loaded from: classes2.dex */
public interface RequestInfoDataSource {
    public static final String LOCAL = "local_request_infos";
    public static final String REMOTE = "remote_request_infos";

    public static class Disk implements RequestInfoDataSource {
        private final Executor backgroundThreadExecutor;
        private final String cacheKey;
        private final Executor mainThreadExecutor;
        private final SupportUiStorage supportUiStorage;

        public Disk(@NonNull Executor executor, @NonNull Executor executor2, @NonNull SupportUiStorage supportUiStorage, @NonNull String str) {
            this.mainThreadExecutor = executor;
            this.backgroundThreadExecutor = executor2;
            this.supportUiStorage = supportUiStorage;
            this.cacheKey = str;
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        @MainThread
        public void load(@NonNull final f fVar) {
            this.backgroundThreadExecutor.execute(new Runnable() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Disk.1
                @Override // java.lang.Runnable
                public void run() {
                    final List list = (List) Disk.this.supportUiStorage.read(Disk.this.cacheKey, new TypeToken<List<RequestInfo>>() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Disk.1.1
                    }.getType());
                    Disk.this.mainThreadExecutor.execute(new Runnable() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Disk.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            fVar.onSuccess(a.e(list));
                        }
                    });
                }
            });
        }

        void save(@NonNull final List<RequestInfo> list, @Nullable final f fVar) {
            this.backgroundThreadExecutor.execute(new Runnable() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Disk.2
                @Override // java.lang.Runnable
                public void run() {
                    Disk.this.supportUiStorage.write(Disk.this.cacheKey, list);
                    if (fVar != null) {
                        Disk.this.mainThreadExecutor.execute(new Runnable() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Disk.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                fVar.onSuccess(list);
                            }
                        });
                    }
                }
            });
        }
    }

    public static class LocalDataSource implements RequestInfoDataSource {
        private static final Comparator<RequestInfo> REQUEST_INFO_COMPARATOR = new RequestInfo.LastUpdatedComparator();
        private final Disk disk;

        public LocalDataSource(Disk disk) {
            this.disk = disk;
        }

        public void insert(@NonNull final RequestInfo requestInfo, @Nullable final f fVar) {
            this.disk.load(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.LocalDataSource.1
                @Override // d5.f
                public void onError(d5.a aVar) {
                    f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.onError(aVar);
                    }
                }

                @Override // d5.f
                public void onSuccess(List<RequestInfo> list) {
                    List<RequestInfo> listA = a.a(list, requestInfo, new b() { // from class: zendesk.support.requestlist.RequestInfoDataSource.LocalDataSource.1.1
                        @Override // b5.b
                        public Boolean apply(RequestInfo requestInfo2, RequestInfo requestInfo3) {
                            return Boolean.valueOf(requestInfo3.getLocalId().equals(requestInfo2.getLocalId()) || (e5.f.b(requestInfo3.getRemoteId()) && requestInfo3.getRemoteId().equals(requestInfo2.getRemoteId())));
                        }
                    });
                    Collections.sort(listA, LocalDataSource.REQUEST_INFO_COMPARATOR);
                    LocalDataSource.this.disk.save(listA, fVar);
                }
            });
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        @MainThread
        public void load(@NonNull f fVar) {
            this.disk.load(fVar);
        }

        public void remove(@NonNull final String str, @Nullable final f fVar) {
            this.disk.load(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.LocalDataSource.2
                @Override // d5.f
                public void onError(d5.a aVar) {
                    f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.onError(aVar);
                    }
                }

                @Override // d5.f
                public void onSuccess(List<RequestInfo> list) {
                    LocalDataSource.this.disk.save(a.f(list, new b5.a() { // from class: zendesk.support.requestlist.RequestInfoDataSource.LocalDataSource.2.1
                        @Override // b5.a
                        public Boolean apply(RequestInfo requestInfo) {
                            return Boolean.valueOf(!str.equals(requestInfo.getLocalId()));
                        }
                    }), fVar);
                }
            });
        }
    }

    public static class Network implements RequestInfoDataSource {
        private final RequestProvider requestProvider;

        /* JADX INFO: renamed from: zendesk.support.requestlist.RequestInfoDataSource$Network$1, reason: invalid class name */
        class AnonymousClass1 extends f {
            final /* synthetic */ f val$callback;

            AnonymousClass1(f fVar) {
                this.val$callback = fVar;
            }

            @Override // d5.f
            public void onError(d5.a aVar) {
                this.val$callback.onError(aVar);
            }

            @Override // d5.f
            public void onSuccess(final List<Request> list) {
                Network.this.requestProvider.getUpdatesForDevice(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Network.1.1
                    @Override // d5.f
                    public void onError(d5.a aVar) {
                        AnonymousClass1.this.val$callback.onError(aVar);
                    }

                    @Override // d5.f
                    public void onSuccess(final RequestUpdates requestUpdates) {
                        AnonymousClass1.this.val$callback.onSuccess(a.k(list, new b5.a() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Network.1.1.1
                            @Override // b5.a
                            public RequestInfo apply(Request request) {
                                return Network.this.map(request, requestUpdates.isRequestUnread(request.getId()));
                            }
                        }));
                    }
                });
            }
        }

        Network(@NonNull RequestProvider requestProvider) {
            this.requestProvider = requestProvider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RequestInfo map(Request request, boolean z7) {
            Comment firstComment = request.getFirstComment();
            Comment lastComment = request.getLastComment();
            return new RequestInfo("", request.getId(), request.getStatus(), z7, request.getPublicUpdatedAt(), a.k(a.f(request.getLastCommentingAgents(), new b5.a() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Network.2
                @Override // b5.a
                public Boolean apply(User user) {
                    return Boolean.valueOf(user != null);
                }
            }), new b5.a() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Network.3
                @Override // b5.a
                public RequestInfo.AgentInfo apply(User user) {
                    Attachment photo = user.getPhoto();
                    return new RequestInfo.AgentInfo(String.valueOf(user.getId()), user.getName(), photo != null ? photo.getContentUrl() : "");
                }
            }), new RequestInfo.MessageInfo(String.valueOf(firstComment.getId()), firstComment.getCreatedAt(), firstComment.getBody()), new RequestInfo.MessageInfo(String.valueOf(lastComment.getId()), lastComment.getCreatedAt(), lastComment.getBody()), new HashSet());
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        @MainThread
        public void load(@NonNull f fVar) {
            this.requestProvider.getAllRequests(new AnonymousClass1(fVar));
        }
    }

    public static class RemoteDataSource implements RequestInfoDataSource {
        private final Disk disk;
        private final Network network;

        RemoteDataSource(@NonNull Network network, @NonNull Disk disk) {
            this.network = network;
            this.disk = disk;
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        public void load(@NonNull final f fVar) {
            this.network.load(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.RemoteDataSource.1
                @Override // d5.f
                public void onError(final d5.a aVar) {
                    RemoteDataSource.this.disk.load(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.RemoteDataSource.1.1
                        @Override // d5.f
                        public void onError(d5.a aVar2) {
                            fVar.onError(aVar2);
                        }

                        @Override // d5.f
                        public void onSuccess(List<RequestInfo> list) {
                            fVar.onSuccess(list);
                            fVar.onError(aVar);
                        }
                    });
                }

                @Override // d5.f
                public void onSuccess(List<RequestInfo> list) {
                    RemoteDataSource.this.disk.save(list, fVar);
                }
            });
        }
    }

    public static class Repository implements RequestInfoDataSource {
        private final RequestInfoDataSource localDataSource;
        private final RequestInfoMerger merger;
        private final RequestInfoDataSource remoteDataSource;

        Repository(@NonNull RequestInfoDataSource requestInfoDataSource, @NonNull RequestInfoDataSource requestInfoDataSource2, @NonNull RequestInfoMerger requestInfoMerger) {
            this.localDataSource = requestInfoDataSource;
            this.remoteDataSource = requestInfoDataSource2;
            this.merger = requestInfoMerger;
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        @MainThread
        public void load(@NonNull final f fVar) {
            this.localDataSource.load(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Repository.1
                @Override // d5.f
                public void onSuccess(final List<RequestInfo> list) {
                    Repository.this.remoteDataSource.load(new f() { // from class: zendesk.support.requestlist.RequestInfoDataSource.Repository.1.1
                        @Override // d5.f
                        public void onError(d5.a aVar) {
                            fVar.onError(aVar);
                        }

                        @Override // d5.f
                        public void onSuccess(List<RequestInfo> list2) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            fVar.onSuccess(Repository.this.merger.merge(list, list2));
                        }
                    });
                }

                @Override // d5.f
                public void onError(d5.a aVar) {
                }
            });
        }
    }

    void load(@NonNull f fVar);
}
