package zendesk.support.request;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import zendesk.support.UiUtils;
import zendesk.support.request.RetryDialog;
import zendesk.support.request.StateUi;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;

/* JADX INFO: loaded from: classes2.dex */
class ComponentDialog implements Listener<StateUi> {
    private final Activity activity;
    private final ActionFactory af;
    private Dialog dialog;
    private final Dispatcher dispatcher;

    static class OnDismissedListener implements DialogInterface.OnDismissListener {
        private final ActionFactory af;
        private final Dispatcher dispatcher;

        OnDismissedListener(ActionFactory actionFactory, Dispatcher dispatcher) {
            this.af = actionFactory;
            this.dispatcher = dispatcher;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            this.dispatcher.dispatch(this.af.onDialogDismissed());
        }
    }

    static class RetryDialogListener implements RetryDialog.Listener {
        private final ActionFactory af;
        private final Dispatcher dispatcher;

        RetryDialogListener(ActionFactory actionFactory, Dispatcher dispatcher) {
            this.af = actionFactory;
            this.dispatcher = dispatcher;
        }

        @Override // zendesk.support.request.RetryDialog.Listener
        public void onDeleteMessage(List<StateMessage> list) {
            Iterator<StateMessage> it = list.iterator();
            while (it.hasNext()) {
                this.dispatcher.dispatch(this.af.deleteMessage(it.next()));
            }
        }

        @Override // zendesk.support.request.RetryDialog.Listener
        public void onRetryMessage(List<StateMessage> list) {
            onDeleteMessage(list);
            Iterator<StateMessage> it = list.iterator();
            while (it.hasNext()) {
                this.dispatcher.dispatch(this.af.resendCommentAsync(it.next()));
                this.dispatcher.dispatch(this.af.updateCommentsAsync());
            }
        }
    }

    ComponentDialog(Activity activity, ActionFactory actionFactory, Dispatcher dispatcher) {
        this.activity = activity;
        this.af = actionFactory;
        this.dispatcher = dispatcher;
    }

    private Dialog getDialogForState(StateUi.DialogState dialogState) {
        if (!(dialogState instanceof StateRetryDialog)) {
            return null;
        }
        RetryDialog retryDialog = new RetryDialog(this.activity, ((StateRetryDialog) dialogState).getMessage());
        retryDialog.setListener(new RetryDialogListener(this.af, this.dispatcher));
        return retryDialog;
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull StateUi stateUi) {
        StateUi.DialogState dialogState = stateUi.getDialogState();
        if (dialogState != null) {
            Dialog dialog = this.dialog;
            if (dialog == null || !dialog.isShowing()) {
                UiUtils.dismissKeyboard(this.activity);
                Dialog dialogForState = getDialogForState(dialogState);
                this.dialog = dialogForState;
                dialogForState.setOnDismissListener(new OnDismissedListener(this.af, this.dispatcher));
                this.dialog.show();
            }
        }
    }
}
