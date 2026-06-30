package zendesk.support.suas;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
class Listeners {
    private static final String KEY_NOT_FOUND = "Requested stateKey not found in store";
    private static final Logger L = Logger.getLogger("Suas");
    private static final String WRONG_TYPE = "Either new value or old value cannot be converted to type expected type.";

    private static class ClassKeyedListener<E> implements StateListener {
        private final Class<E> clazz;
        private final Filter<E> filter;
        private final Listener<E> listener;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return State.keyForClass(this.clazz);
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z7) {
            Listeners.update(state2 != null ? state2.getState(this.clazz) : null, state != null ? state.getState(this.clazz) : null, this.filter, this.listener, z7);
        }

        private ClassKeyedListener(Class<E> cls, Listener<E> listener, Filter<E> filter) {
            this.clazz = cls;
            this.listener = listener;
            this.filter = filter;
        }
    }

    private static class ClassStringKeyedListener<E> implements StateListener {
        private final Class<E> clazz;
        private final Filter<E> filter;
        private final Listener<E> listener;
        private final String stateKey;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return this.stateKey;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z7) {
            Listeners.update(state2 != null ? state2.getState(this.stateKey, this.clazz) : null, state != null ? state.getState(this.stateKey, this.clazz) : null, this.filter, this.listener, z7);
        }

        private ClassStringKeyedListener(String str, Class<E> cls, Listener<E> listener, Filter<E> filter) {
            this.clazz = cls;
            this.listener = listener;
            this.stateKey = str;
            this.filter = filter;
        }
    }

    private static class Default implements StateListener {
        private final Filter<State> filter;
        private final Listener<State> listener;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return null;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z7) {
            if ((!z7 || state2 == null) && (state == null || state2 == null || !this.filter.filter(state, state2))) {
                return;
            }
            this.listener.update(state2);
        }

        private Default(Listener<State> listener, Filter<State> filter) {
            this.listener = listener;
            this.filter = filter;
        }
    }

    interface StateListener {
        String getStateKey();

        void update(State state, State state2, boolean z7);
    }

    private static class StateSelectorListener<E> implements StateListener {
        private final Filter<State> filter;
        private final Listener<E> listener;
        private final StateSelector<E> stateSelector;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return null;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z7) {
            E eSelectData;
            if (((!z7 || state2 == null) && (state == null || state2 == null || !this.filter.filter(state, state2))) || (eSelectData = this.stateSelector.selectData(state2)) == null) {
                return;
            }
            this.listener.update(eSelectData);
        }

        private StateSelectorListener(Listener<E> listener, StateSelector<E> stateSelector, Filter<State> filter) {
            this.listener = listener;
            this.stateSelector = stateSelector;
            this.filter = filter;
        }
    }

    private static class StringKeyedListener<E> implements StateListener {
        private final Filter<E> filter;
        private final Listener<E> listener;
        private final String stateKey;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return this.stateKey;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z7) {
            Object state3;
            if (state != null) {
                try {
                    state3 = state.getState(this.stateKey);
                } catch (ClassCastException unused) {
                    Listeners.L.log(Level.WARNING, Listeners.WRONG_TYPE);
                    return;
                }
            } else {
                state3 = null;
            }
            Listeners.update(state2 != null ? state2.getState(this.stateKey) : null, state3, this.filter, this.listener, z7);
        }

        private StringKeyedListener(String str, Listener<E> listener, Filter<E> filter) {
            this.stateKey = str;
            this.listener = listener;
            this.filter = filter;
        }
    }

    private Listeners() {
    }

    static <E> StateListener create(String str, Filter<E> filter, Listener<E> listener) {
        return new StringKeyedListener(str, listener, filter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> void update(E e8, E e9, Filter<E> filter, Listener<E> listener, boolean z7) {
        if (e8 != null && z7) {
            listener.update(e8);
            return;
        }
        if (e8 == null || e9 == null) {
            L.log(Level.WARNING, KEY_NOT_FOUND);
        } else if (filter.filter(e9, e8)) {
            listener.update(e8);
        }
    }

    static <E> StateListener create(Class<E> cls, Filter<E> filter, Listener<E> listener) {
        return new ClassKeyedListener(cls, listener, filter);
    }

    static <E> StateListener create(String str, Class<E> cls, Filter<E> filter, Listener<E> listener) {
        return new ClassStringKeyedListener(str, cls, listener, filter);
    }

    static StateListener create(Filter<State> filter, Listener<State> listener) {
        return new Default(listener, filter);
    }

    static <E> StateListener create(StateSelector<E> stateSelector, Filter<State> filter, Listener<E> listener) {
        return new StateSelectorListener(listener, stateSelector, filter);
    }
}
