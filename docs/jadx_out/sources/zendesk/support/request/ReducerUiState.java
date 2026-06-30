package zendesk.support.request;

import androidx.annotation.NonNull;
import java.util.List;
import zendesk.support.suas.Action;
import zendesk.support.suas.Reducer;

/* JADX INFO: loaded from: classes2.dex */
class ReducerUiState extends Reducer<StateUi> {
    ReducerUiState() {
    }

    @Override // zendesk.support.suas.Reducer
    public /* bridge */ /* synthetic */ StateUi reduce(@NonNull StateUi stateUi, @NonNull Action action) {
        return reduce2(stateUi, (Action<?>) action);
    }

    @Override // zendesk.support.suas.Reducer
    @NonNull
    public StateUi getInitialState() {
        return new StateUi();
    }

    /* JADX INFO: renamed from: reduce, reason: avoid collision after fix types in other method */
    public StateUi reduce2(@NonNull StateUi stateUi, @NonNull Action<?> action) {
        String actionType = action.getActionType();
        actionType.hashCode();
        if (actionType.equals("DIALOG_DISMISSED")) {
            return stateUi.setDialogState(null);
        }
        if (actionType.equals("SHOW_RETRY_DIALOG")) {
            return stateUi.setDialogState(new StateRetryDialog((List) action.getData()));
        }
        return null;
    }
}
