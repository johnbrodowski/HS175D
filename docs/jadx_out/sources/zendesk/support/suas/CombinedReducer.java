package zendesk.support.suas;

import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class CombinedReducer {
    private final Collection<String> keys;
    private final Collection<Reducer> reducers;

    static class ReduceResult {
        private final State newState;
        private final Collection<String> updatedKeys;

        ReduceResult(Collection<String> collection, State state) {
            this.updatedKeys = collection;
            this.newState = state;
        }

        State getNewState() {
            return this.newState;
        }

        Collection<String> getUpdatedKeys() {
            return this.updatedKeys;
        }
    }

    CombinedReducer(Collection<Reducer> collection) {
        assertReducers(collection);
        this.reducers = collection;
        this.keys = getKeys(collection);
    }

    private void assertReducers(Collection<Reducer> collection) {
        if (collection == null || collection.size() == 0) {
            throw new IllegalArgumentException("No reducers provided");
        }
        HashSet hashSet = new HashSet();
        Iterator<Reducer> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getStateKey());
        }
        if (hashSet.size() != collection.size()) {
            throw new IllegalArgumentException("Two or more reducers are tied to the same key");
        }
    }

    private Collection<String> getKeys(Collection<Reducer> collection) {
        HashSet hashSet = new HashSet();
        Iterator<Reducer> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getStateKey());
        }
        return hashSet;
    }

    Collection<String> getAllKeys() {
        return this.keys;
    }

    public State getEmptyState() {
        HashMap map = new HashMap(this.reducers.size());
        for (Reducer reducer : this.reducers) {
            map.put(reducer.getStateKey(), reducer.getInitialState());
        }
        return new State(map);
    }

    @NonNull
    public ReduceResult reduce(@NonNull State state, @NonNull Action<?> action) {
        State state2 = new State();
        HashSet hashSet = new HashSet();
        for (Reducer reducer : this.reducers) {
            Object state3 = state.getState(reducer.getStateKey());
            Object objReduce = reducer.reduce(state3, action);
            if (objReduce != null) {
                state2.updateKey(reducer.getStateKey(), objReduce);
                if (objReduce != state3) {
                    hashSet.add(reducer.getStateKey());
                }
            } else {
                state2.updateKey(reducer.getStateKey(), state3);
            }
        }
        return new ReduceResult(hashSet, state2);
    }
}
