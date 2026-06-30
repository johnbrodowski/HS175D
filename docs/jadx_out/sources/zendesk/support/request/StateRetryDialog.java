package zendesk.support.request;

import java.io.Serializable;
import java.util.List;
import zendesk.support.request.StateUi;

/* JADX INFO: loaded from: classes2.dex */
class StateRetryDialog implements StateUi.DialogState, Serializable {
    private final List<StateMessage> message;
    private final boolean visible;

    StateRetryDialog(List<StateMessage> list) {
        this(list, false);
    }

    List<StateMessage> getMessage() {
        return this.message;
    }

    @Override // zendesk.support.request.StateUi.DialogState
    public boolean isVisible() {
        return this.visible;
    }

    @Override // zendesk.support.request.StateUi.DialogState
    public StateUi.DialogState setVisible(boolean z7) {
        return new StateRetryDialog(this.message, z7);
    }

    private StateRetryDialog(List<StateMessage> list, boolean z7) {
        this.message = list;
        this.visible = z7;
    }
}
