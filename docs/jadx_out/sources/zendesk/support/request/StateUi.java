package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.suas.State;

/* JADX INFO: loaded from: classes2.dex */
class StateUi implements Serializable {
    private final DialogState dialogState;

    interface DialogState {
        boolean isVisible();

        DialogState setVisible(boolean z7);
    }

    StateUi(DialogState dialogState) {
        this.dialogState = dialogState;
    }

    static StateUi fromState(State state) {
        StateUi stateUi = (StateUi) state.getState(StateUi.class);
        return stateUi != null ? stateUi : new StateUi();
    }

    DialogState getDialogState() {
        return this.dialogState;
    }

    StateUi setDialogState(DialogState dialogState) {
        return new StateUi(dialogState);
    }

    public String toString() {
        return "UiState{dialogState=" + this.dialogState + '}';
    }

    StateUi() {
        this.dialogState = null;
    }
}
