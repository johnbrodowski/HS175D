package zendesk.support.suas;

import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import zendesk.support.suas.CombinedReducer;
import zendesk.support.suas.Listeners;

/* JADX INFO: loaded from: classes2.dex */
class SuasStore implements Store {
    private final Filter defaultFilter;
    private final Executor executor;
    private final CombinedMiddleware middleware;
    private final CombinedReducer reducer;
    private State state;
    private final AtomicBoolean isReducing = new AtomicBoolean(false);
    private final Set<Listener<Action<?>>> actionListener = Collections.synchronizedSet(new HashSet());
    private final Map<Listener, Listeners.StateListener> listenerStateListenerMap = new ConcurrentHashMap();

    private class ActionListenerSubscription implements Subscription {
        private final Listener<Action<?>> listener;

        @Override // zendesk.support.suas.Subscription
        public void addListener() {
            SuasStore.this.actionListener.add(this.listener);
        }

        @Override // zendesk.support.suas.Subscription
        public void informWithCurrentState() {
        }

        @Override // zendesk.support.suas.Subscription
        public void removeListener() {
            SuasStore.this.removeListener(this.listener);
        }

        private ActionListenerSubscription(Listener<Action<?>> listener) {
            this.listener = listener;
        }
    }

    private class DefaultSubscription implements Subscription {
        private final Listener listener;
        private final Listeners.StateListener stateListener;

        DefaultSubscription(Listeners.StateListener stateListener, Listener listener) {
            this.stateListener = stateListener;
            this.listener = listener;
        }

        @Override // zendesk.support.suas.Subscription
        public void addListener() {
            SuasStore.this.listenerStateListenerMap.put(this.listener, this.stateListener);
        }

        @Override // zendesk.support.suas.Subscription
        public void informWithCurrentState() {
            this.stateListener.update(null, SuasStore.this.getState(), true);
        }

        @Override // zendesk.support.suas.Subscription
        public void removeListener() {
            SuasStore.this.removeListener(this.listener);
        }
    }

    SuasStore(State state, CombinedReducer combinedReducer, CombinedMiddleware combinedMiddleware, Filter<Object> filter, Executor executor) {
        this.state = state;
        this.reducer = combinedReducer;
        this.middleware = combinedMiddleware;
        this.defaultFilter = filter;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyActionListener(Action<?> action) {
        Iterator<Listener<Action<?>>> it = this.actionListener.iterator();
        while (it.hasNext()) {
            it.next().update(action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyListener(State state, State state2, Collection<String> collection) {
        for (Listeners.StateListener stateListener : this.listenerStateListenerMap.values()) {
            if (stateListener.getStateKey() == null || collection.contains(stateListener.getStateKey())) {
                stateListener.update(state, state2, false);
            }
        }
    }

    private Subscription registerListener(Listener listener, Listeners.StateListener stateListener) {
        DefaultSubscription defaultSubscription = new DefaultSubscription(stateListener, listener);
        defaultSubscription.addListener();
        return defaultSubscription;
    }

    @Override // zendesk.support.suas.Store
    public Subscription addActionListener(Listener<Action<?>> listener) {
        ActionListenerSubscription actionListenerSubscription = new ActionListenerSubscription(listener);
        actionListenerSubscription.addListener();
        return actionListenerSubscription;
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull String str, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store, zendesk.support.suas.Dispatcher
    public synchronized void dispatch(@NonNull final Action action) {
        this.executor.execute(new Runnable() { // from class: zendesk.support.suas.SuasStore.1
            @Override // java.lang.Runnable
            public void run() {
                SuasStore.this.notifyActionListener(action);
                CombinedMiddleware combinedMiddleware = SuasStore.this.middleware;
                Action<?> action2 = action;
                SuasStore suasStore = SuasStore.this;
                combinedMiddleware.onAction(action2, suasStore, suasStore, new Continuation() { // from class: zendesk.support.suas.SuasStore.1.1
                    @Override // zendesk.support.suas.Continuation
                    public void next(@NonNull Action<?> action3) {
                        if (!SuasStore.this.isReducing.compareAndSet(false, true)) {
                            throw new RuntimeException("You must not dispatch actions in your reducer. Seriously. (╯°□°）╯︵ ┻━┻");
                        }
                        State state = SuasStore.this.getState();
                        CombinedReducer.ReduceResult reduceResultReduce = SuasStore.this.reducer.reduce(SuasStore.this.getState(), action3);
                        SuasStore.this.state = reduceResultReduce.getNewState();
                        SuasStore.this.isReducing.set(false);
                        SuasStore suasStore2 = SuasStore.this;
                        suasStore2.notifyListener(state, suasStore2.getState(), reduceResultReduce.getUpdatedKeys());
                    }
                });
            }
        });
    }

    @Override // zendesk.support.suas.Store, zendesk.support.suas.GetState
    @NonNull
    public State getState() {
        return this.state.copy();
    }

    @Override // zendesk.support.suas.Store
    public void removeListener(@NonNull Listener listener) {
        this.listenerStateListenerMap.remove(listener);
        this.actionListener.remove(listener);
    }

    @Override // zendesk.support.suas.Store
    public void reset(@NonNull State state) {
        State state2 = getState();
        State stateMergeStates = State.mergeStates(this.reducer.getEmptyState(), state);
        this.state = stateMergeStates;
        notifyListener(state2, stateMergeStates, this.reducer.getAllKeys());
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull String str, @NonNull Filter<E> filter, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull StateSelector<E> stateSelector, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(stateSelector, (Filter<State>) this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull Filter<State> filter, @NonNull StateSelector<E> stateSelector, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(stateSelector, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull Class<E> cls, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(cls, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull Class<E> cls, @NonNull Filter<E> filter, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(cls, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull String str, @NonNull Class<E> cls, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, cls, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(@NonNull String str, @NonNull Class<E> cls, @NonNull Filter<E> filter, @NonNull Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, cls, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public Subscription addListener(@NonNull Listener<State> listener) {
        return registerListener(listener, Listeners.create(this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public Subscription addListener(@NonNull Filter<State> filter, @NonNull Listener<State> listener) {
        return registerListener(listener, Listeners.create(filter, listener));
    }
}
