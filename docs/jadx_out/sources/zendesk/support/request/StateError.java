package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.suas.State;

/* JADX INFO: loaded from: classes2.dex */
class StateError implements Serializable {
    private final String message;
    private final ErrorType state;

    enum ErrorType {
        InitialGetComments,
        InputFormSubmission,
        NoAccess,
        NoError
    }

    StateError() {
        this(ErrorType.NoError, "=)");
    }

    static StateError fromState(State state) {
        StateError stateError = (StateError) state.getState(StateError.class);
        return stateError != null ? stateError : new StateError();
    }

    String getMessage() {
        return this.message;
    }

    ErrorType getState() {
        return this.state;
    }

    StateError(ErrorType errorType, String str) {
        this.state = errorType;
        this.message = str;
    }
}
