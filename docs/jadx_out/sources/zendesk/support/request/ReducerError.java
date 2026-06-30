package zendesk.support.request;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d5.a;
import zendesk.support.request.ActionFactory;
import zendesk.support.request.StateError;
import zendesk.support.suas.Action;
import zendesk.support.suas.Reducer;

/* JADX INFO: loaded from: classes2.dex */
class ReducerError extends Reducer<StateError> {
    ReducerError() {
    }

    @Override // zendesk.support.suas.Reducer
    @Nullable
    public /* bridge */ /* synthetic */ StateError reduce(@NonNull StateError stateError, @NonNull Action action) {
        return reduce2(stateError, (Action<?>) action);
    }

    @Override // zendesk.support.suas.Reducer
    @NonNull
    public StateError getInitialState() {
        return new StateError();
    }

    @Nullable
    /* JADX INFO: renamed from: reduce, reason: avoid collision after fix types in other method */
    public StateError reduce2(@NonNull StateError stateError, @NonNull Action<?> action) {
        if (action instanceof ActionFactory.ErrorAction) {
            a errorResponse = ((ActionFactory.ErrorAction) action).getErrorResponse();
            if (errorResponse.f() && errorResponse.getStatus() == 401) {
                return new StateError(StateError.ErrorType.NoAccess, errorResponse.d());
            }
        }
        String actionType = action.getActionType();
        actionType.hashCode();
        switch (actionType) {
            case "LOAD_COMMENTS_INITIAL_ERROR":
                if (action instanceof ActionFactory.ErrorAction) {
                    return new StateError(StateError.ErrorType.InitialGetComments, ((ActionFactory.ErrorAction) action).getErrorResponse().d());
                }
            case "LOAD_COMMENTS_UPDATE_SUCCESS":
            case "LOAD_COMMENT_INITIAL":
            case "LOAD_COMMENTS_INITIAL_SUCCESS":
                if (stateError.getState() == StateError.ErrorType.InitialGetComments) {
                    return new StateError();
                }
            case "CREATE_REQUEST_ERROR":
                if (action instanceof ActionFactory.ErrorAction) {
                    return new StateError(StateError.ErrorType.InputFormSubmission, ((ActionFactory.ErrorAction) action).getErrorResponse().d());
                }
            case "CREATE_COMMENT":
                if (stateError.getState() == StateError.ErrorType.InputFormSubmission) {
                    return new StateError();
                }
                return null;
            default:
                return null;
        }
    }
}
