package zendesk.support.suas;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class State implements Serializable {
    private final Map<String, Object> state;

    State(@NonNull Map<String, Object> map) {
        this.state = new HashMap(map);
    }

    private Collection<String> getStateKeys() {
        return this.state.keySet();
    }

    static String keyForClass(Class cls) {
        return cls.getSimpleName();
    }

    static State mergeStates(State state, State state2) {
        if (state2 == null) {
            return state;
        }
        State stateCopy = state2.copy();
        for (String str : state.getStateKeys()) {
            if (stateCopy.getState(str) == null) {
                stateCopy.updateKey(str, state.getState(str));
            }
        }
        return stateCopy;
    }

    @NonNull
    State copy() {
        return new State(new HashMap(this.state));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.state.equals(((State) obj).state);
    }

    @Nullable
    public Object getState(@NonNull String str) {
        return this.state.get(str);
    }

    public int hashCode() {
        return this.state.hashCode();
    }

    public String toString() {
        return this.state.toString();
    }

    @VisibleForTesting
    public void updateKey(String str, Object obj) {
        this.state.put(str, obj);
    }

    @Nullable
    public <E> E getState(@NonNull Class<E> cls) {
        E e8 = (E) this.state.get(keyForClass(cls));
        if (cls.isInstance(e8)) {
            return e8;
        }
        return null;
    }

    @VisibleForTesting
    public <E> void updateKey(Class<E> cls, E e8) {
        this.state.put(keyForClass(cls), e8);
    }

    public State() {
        this.state = new HashMap();
    }

    @Nullable
    public <E> E getState(@NonNull String str, @NonNull Class<E> cls) {
        E e8 = (E) this.state.get(str);
        if (cls.isInstance(e8)) {
            return e8;
        }
        return null;
    }

    Map<String, Object> getState() {
        return this.state;
    }
}
