package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.suas.State;

/* JADX INFO: loaded from: classes2.dex */
class StateProgress implements Serializable {
    private final int runningRequests;

    StateProgress() {
        this.runningRequests = 0;
    }

    static StateProgress fomState(State state) {
        StateProgress stateProgress = (StateProgress) state.getState(StateProgress.class);
        return stateProgress != null ? stateProgress : new StateProgress();
    }

    StateProgress decrement() {
        int i7 = this.runningRequests;
        return i7 > 0 ? new StateProgress(i7 - 1) : new StateProgress(0);
    }

    int getRunningRequests() {
        return this.runningRequests;
    }

    StateProgress increment() {
        return new StateProgress(this.runningRequests + 1);
    }

    public String toString() {
        return "Progress{runningRequests=" + this.runningRequests + '}';
    }

    StateProgress(int i7) {
        this.runningRequests = i7;
    }
}
