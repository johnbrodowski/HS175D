package zendesk.support.request;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import e5.a;
import e5.f;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import zendesk.support.SupportUiStorage;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;

/* JADX INFO: loaded from: classes2.dex */
class ComponentPersistence implements Listener<RequestPersistenceModel> {
    private static final String LOG_TAG = "ComponentPersistence";
    private final Executor executor;
    private final AtomicBoolean isMappingComplete = new AtomicBoolean(false);
    private final PersistenceSelector persistenceSelector = new PersistenceSelector();
    private final PersistenceQueue queue;
    private final SupportUiStorage supportUiStorage;

    interface Item {
        void persist();
    }

    @VisibleForTesting
    static class PersistenceItem implements Item {
        private final RequestPersistenceModel model;
        private final SupportUiStorage supportUiStorage;

        PersistenceItem(SupportUiStorage supportUiStorage, RequestPersistenceModel requestPersistenceModel) {
            this.supportUiStorage = supportUiStorage;
            this.model = requestPersistenceModel;
        }

        @Override // zendesk.support.request.ComponentPersistence.Item
        public void persist() {
            this.supportUiStorage.write(this.model.getLocalRequestId(), this.model);
        }
    }

    static class PersistenceQueue {
        private final Executor executor;
        private final List<Item> actions = new ArrayList(2);
        private final AtomicBoolean workerRunning = new AtomicBoolean(false);

        private class Worker implements Runnable {
            private Worker() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Item item;
                while (true) {
                    synchronized (PersistenceQueue.this.actions) {
                        if (PersistenceQueue.this.actions.size() <= 0) {
                            PersistenceQueue.this.workerRunning.set(false);
                            return;
                        }
                        item = (Item) PersistenceQueue.this.actions.get(0);
                    }
                    if (item != null) {
                        try {
                            item.persist();
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            PersistenceQueue.this.actions.remove(item);
                            throw th;
                        }
                        PersistenceQueue.this.actions.remove(item);
                    }
                }
            }
        }

        public PersistenceQueue(Executor executor) {
            this.executor = executor;
        }

        private void startWorker() {
            if (this.workerRunning.compareAndSet(false, true)) {
                this.executor.execute(new Worker());
            }
        }

        void dispatch(Item item) {
            if (item != null) {
                synchronized (this.actions) {
                    try {
                        if (this.actions.size() >= 2) {
                            this.actions.set(1, item);
                        } else {
                            this.actions.add(item);
                        }
                        startWorker();
                    } finally {
                    }
                }
            }
        }
    }

    static class PersistenceSelector implements StateSelector<RequestPersistenceModel> {
        PersistenceSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        public RequestPersistenceModel selectData(@NonNull State state) {
            StateConversation stateConversationFromState = StateConversation.fromState(state);
            return new RequestPersistenceModel(stateConversationFromState.getLocalId(), new Date(), "5.1.1", stateConversationFromState, StateAndroidLifecycle.fromState(state).getState() == 2);
        }
    }

    static class RequestIdMapper {
        private final Map<String, String> localToRemote = new HashMap();
        private final Map<String, String> remoteToLocal = new HashMap();

        RequestIdMapper addIdMapping(String str, String str2) {
            this.localToRemote.put(str2, str);
            this.remoteToLocal.put(str, str2);
            return this;
        }

        RequestIdMapper addLocalId(String str) {
            this.localToRemote.put(str, "");
            return this;
        }

        String getLocalId(String str) {
            return this.remoteToLocal.get(str);
        }

        Set<String> getLocalIds() {
            return this.localToRemote.keySet();
        }

        String getRemoteId(String str) {
            return this.localToRemote.get(str);
        }

        boolean hasLocalId(@NonNull String str) {
            return this.remoteToLocal.containsKey(str) && f.b(this.remoteToLocal.get(str));
        }

        boolean hasRemoteId(@NonNull String str) {
            return this.localToRemote.containsKey(str) && f.b(this.localToRemote.get(str));
        }

        RequestIdMapper removeLocalIdMapping(String str) {
            this.localToRemote.remove(str);
            return this;
        }
    }

    static class RequestPersistenceModel {
        private final transient boolean activityStopped;
        private final StateConversation conversation;
        private final Date date;
        private final transient String requestId;
        private final String version;

        RequestPersistenceModel(String str, Date date, String str2, StateConversation stateConversation, boolean z7) {
            this.requestId = str;
            this.date = date;
            this.version = str2;
            this.conversation = stateConversation;
            this.activityStopped = z7;
        }

        StateConversation getConversation() {
            return this.conversation;
        }

        Date getDate() {
            return this.date;
        }

        String getLocalRequestId() {
            return this.requestId;
        }

        String getVersion() {
            return this.version;
        }

        boolean isActivityStopped() {
            return this.activityStopped;
        }
    }

    ComponentPersistence(SupportUiStorage supportUiStorage, PersistenceQueue persistenceQueue, Executor executor) {
        this.supportUiStorage = supportUiStorage;
        this.queue = persistenceQueue;
        this.executor = executor;
    }

    private void persistConversation(RequestPersistenceModel requestPersistenceModel) {
        boolean zIsActivityStopped = requestPersistenceModel.isActivityStopped();
        boolean zB = f.b(requestPersistenceModel.getLocalRequestId());
        boolean z7 = requestPersistenceModel.getConversation().getMessages().size() > 0;
        if (zIsActivityStopped && zB && z7) {
            this.queue.dispatch(new PersistenceItem(this.supportUiStorage, requestPersistenceModel));
        }
    }

    private void persistRequestId(final RequestPersistenceModel requestPersistenceModel) {
        if (this.isMappingComplete.get()) {
            if (a.g(requestPersistenceModel.getConversation().getMessages())) {
                this.executor.execute(new Runnable() { // from class: zendesk.support.request.ComponentPersistence.2
                    @Override // java.lang.Runnable
                    public void run() {
                        RequestIdMapper requestIdMapper = (RequestIdMapper) ComponentPersistence.this.supportUiStorage.read(SupportUiStorage.REQUEST_MAPPER, RequestIdMapper.class);
                        String localRequestId = requestPersistenceModel.getLocalRequestId();
                        if (requestIdMapper != null) {
                            ComponentPersistence.this.supportUiStorage.write(SupportUiStorage.REQUEST_MAPPER, requestIdMapper.removeLocalIdMapping(localRequestId));
                            ComponentPersistence.this.isMappingComplete.set(false);
                        }
                    }
                });
                return;
            }
            return;
        }
        final String remoteId = requestPersistenceModel.getConversation().getRemoteId();
        final String localId = requestPersistenceModel.getConversation().getLocalId();
        final boolean z7 = false;
        boolean z8 = requestPersistenceModel.getConversation().getMessages().size() > 0;
        if (f.b(remoteId) && f.b(localId)) {
            z7 = true;
        }
        if (z7 || z8) {
            if (z7) {
                this.isMappingComplete.set(true);
            }
            this.executor.execute(new Runnable() { // from class: zendesk.support.request.ComponentPersistence.1
                @Override // java.lang.Runnable
                public void run() {
                    RequestIdMapper requestIdMapper = (RequestIdMapper) ComponentPersistence.this.supportUiStorage.read(SupportUiStorage.REQUEST_MAPPER, RequestIdMapper.class);
                    if (requestIdMapper == null) {
                        requestIdMapper = new RequestIdMapper();
                    }
                    if (!z7) {
                        if (requestIdMapper.hasRemoteId(localId)) {
                            return;
                        }
                        ComponentPersistence.this.supportUiStorage.write(SupportUiStorage.REQUEST_MAPPER, requestIdMapper.addLocalId(localId));
                        return;
                    }
                    if (requestIdMapper.hasLocalId(remoteId) && requestIdMapper.hasRemoteId(localId)) {
                        return;
                    }
                    ComponentPersistence.this.supportUiStorage.write(SupportUiStorage.REQUEST_MAPPER, requestIdMapper.addIdMapping(remoteId, localId));
                }
            });
        }
    }

    StateSelector<RequestPersistenceModel> getSelector() {
        return this.persistenceSelector;
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull RequestPersistenceModel requestPersistenceModel) {
        persistConversation(requestPersistenceModel);
        persistRequestId(requestPersistenceModel);
    }
}
